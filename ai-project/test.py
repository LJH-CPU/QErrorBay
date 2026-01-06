import os

# import nest_asyncio
# nest_asyncio.apply()  # 解决异步问题
from typing import List
from langchain_core.embeddings import Embeddings
import requests
from PyPDF2 import PdfReader
from langchain_core.documents import Document
from langchain_text_splitters import RecursiveCharacterTextSplitter
from langchain_core.vectorstores import InMemoryVectorStore  # ✅ 内存版，无云端依赖
from langchain.agents import create_agent
from langchain_deepseek import ChatDeepSeek
from langchain.tools import tool
from langchain_core.runnables import RunnableConfig
from langchain_community.tools import DuckDuckGoSearchRun
from langchain_core.prompts import ChatPromptTemplate
from langchain_core.messages import HumanMessage
from langgraph.checkpoint.memory import MemorySaver

# 设置环境变量
os.environ["OLLAMA_USER_AGENT"] = "LangChainApp/1.0"
os.environ["DEEPSEEK_API_KEY"] = "sk-768d606015cc4d43a7846ede3c34ba0d"

# 初始化
checkpointer = MemorySaver()
config: RunnableConfig = {"configurable": {"thread_id": "user_session_1"}}
llm = ChatDeepSeek(model="deepseek-chat", streaming=True)

# 读取提示词
prompt_file_path = "提示词.md"
try:
    with open(prompt_file_path, "r", encoding="utf-8") as f:
        system_prompt_text = f.read().strip()
    print("✅ 提示词加载成功")
except FileNotFoundError:
    print(f"⚠️ 未找到 '{prompt_file_path}'，使用默认提示词")
    system_prompt_text = "你是一个有用的学习助手，擅长解释复杂概念。"


def pdf_read(pdf_doc):
    """PDF 读取函数"""
    text = ""
    for pdf_path in pdf_doc:
        try:
            reader = PdfReader(pdf_path)
            print(f"📖 PDF 页数: {len(reader.pages)}")
            for i, page in enumerate(reader.pages):
                page_text = page.extract_text()
                if page_text and page_text.strip():
                    text += page_text + "\n"
        except Exception as e:
            print(f"PDF文件 读取错误: {e}")
    return text.strip()


#  自定义 OllamaEmbeddings（requests 版，解决 502问题）,私人langchain演我
class OllamaRequestsEmbeddings(Embeddings):
    def __init__(self, model: str = "nomic-embed-text:latest", base_url: str = "http://localhost:11434", timeout: int = 60):
        super().__init__()
        self.model = model.strip()
        self.base_url = base_url.rstrip("/")
        self.timeout = timeout

    def embed_documents(self, texts: List[str]) -> List[List[float]]:
        return [self.embed_query(text) for text in texts]

    def embed_query(self, text: str) -> List[float]:
        url = f"{self.base_url}/api/embeddings"
        payload = {"model": self.model, "prompt": text}
        headers = {"User-Agent": "LangChainApp/1.0", "Content-Type": "application/json"}
        response = requests.post(url, json=payload, headers=headers, timeout=self.timeout)
        response.raise_for_status()
        return response.json()["embedding"]


# 🔄 主流程
print(" 启动智能体 RAG 系统...")

# 1. 读取 PDF
print("\n📄 1. 读取 PDF...")
pdf_path = "./rag_test.pdf"
if not os.path.exists(pdf_path):
    print(f" 未找到 {pdf_path}，请确认文件存在")
    exit(1)

content = pdf_read([pdf_path])
print(f" PDF 读取完成: {len(content)} 字符")

# 2. 文档切分
print("\n✂️ 2. 文档切分...")
documents = [Document(page_content=content, metadata={"source": pdf_path})]
text_splitter = RecursiveCharacterTextSplitter(chunk_size=500, chunk_overlap=100, separators=["\n\n", "\n", ". ", "。", "! ", "？"])
splits = text_splitter.split_documents(documents)
print(f"✅ 切分完成: {len(splits)} 个文档块")

# 3. 创建 Embeddings + VectorStore
print("\n🔗 3. 创建向量存储...")
embeddings = OllamaRequestsEmbeddings(model="nomic-embed-text:latest")
vectorstore = InMemoryVectorStore.from_documents(splits, embeddings)
print("✅ 向量存储创建成功！")

# 4. 测试检索
print("\n🔍 4. 测试检索...")
test_docs = vectorstore.similarity_search("后端", k=3)
print("📋 检索结果预览:")
for i, doc in enumerate(test_docs):
    print(f"   {i+1}. {doc.page_content[:80]}...")
print("✅ RAG 检索正常！")


# 5. 定义工具
# @tool
# def get_weather(city: str) -> str:
#     """查询天气"""
#     url = f"https://v2.xxapi.cn/api/weather?city={city}&key=470197e122428777"
#     headers = {"User-Agent": "xiaoxiaoapi/1.0.0"}
#     response = requests.get(url, headers=headers)
#     return response.text


@tool
def online_search(query: str) -> str:
    """联网搜索实时信息"""
    search = DuckDuckGoSearchRun()
    return search.run(query)


@tool
def rag_search(query: str) -> str:
    """搜索PDF文档内容，回答文档相关问题"""
    print(f"\n🔍 RAG检索查询: {query}")  # 显示查询

    docs = vectorstore.similarity_search(query, k=5)
    if not docs:
        return "文档中未找到相关内容"

    # 显示每个检索片段的详细信息
    print(f"\n📋 检索到 {len(docs)} 个片段:")
    context = []
    for i, doc in enumerate(docs):
        snippet = doc.page_content.strip()[:200] + "..." if len(doc.page_content) > 200 else doc.page_content
        print(f"   [{i+1}] 片段 ({len(doc.page_content)}字符): {snippet}")
        context.append(f"[文档{i+1}]: {doc.page_content.strip()}")

    result = "\n\n".join(context)
    print(f"✅ 检索完成，返回给LLM的内容长度: {len(result)}字符")
    return result


# ===== 新增：验证工具（复制到rag_search后）=====
@tool
def validate_summary(summary: str, docs: str) -> str:
    """评分总结准确度(只返回0-1数字，如0.85)。输入=总结+文档"""
    prompt = f"""评估总结对文档准确度(只回复数字0-1):

总结：{summary[:500]}  # 截断避免token超限
文档：{docs[:1500]}...

准确度:"""
    try:
        # ✅ 修复：传消息列表，不是字符串！
        response = llm.invoke([HumanMessage(content=prompt)])
        score_text = response.content.strip()  # type: ignore[union-attr]
        return str(float(score_text))  # "0.75"
    except:
        return "0.5"


# 6. 创建代理
print("\n🤖 5. 创建智能代理...")
prompt = ChatPromptTemplate.from_messages([("system", system_prompt_text), ("user", "{input}"), ("placeholder", "{agent_scratchpad}")])

agent = create_agent(
    model=llm,
    tools=[get_weather, online_search, rag_search, validate_summary],
    system_prompt=system_prompt_text,
    # checkpointer=checkpointer,
)
print("✅ 智能代理创建成功！")

print("\n" + "=" * 60)
print("🚀 RAG 智能代理启动成功！")
print("💡 可用工具: 天气查询 | 联网搜索 | PDF文档检索")
print("📝 输入问题（直接回车退出）:")
print("=" * 60)

# 7. 用户交互
# while query := input("\n🧑 您: "):
#     print("🤖 AI: ", end="", flush=True)
#     try:
#         # ✅ 改为 "messages" 模式：逐 token 输出
#         for message_chunk, metadata in agent.stream({"messages": [HumanMessage(content=query)]}, config, stream_mode="messages"):  # 关键变化！
#             if message_chunk.content:  # type: ignore
#                 print(message_chunk.content, end="", flush=True)  # type: ignore
#         print("\n")  # 换行
#     except Exception as e:
#         print(f"\n❌ 错误: {e}")

# print("👋 系统已关闭")

# 终极封装langgraph：零改动，直接导出
app = agent  # create_agent 已返回编译图，直接用！

print("\n🎉 LangGraph 封装完成！app = agent 已导出")
