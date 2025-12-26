import os
from typing import List
from langchain_core.embeddings import Embeddings

os.environ["OLLAMA_USER_AGENT"] = "LangChainApp/1.0"

from langchain.agents import create_agent
from langchain_deepseek import ChatDeepSeek
import requests
from langchain.tools import tool
from langchain_core.runnables import RunnableConfig
from langchain_community.tools import DuckDuckGoSearchRun
from langchain_core.prompts import ChatPromptTemplate
from langchain_core.messages import HumanMessage
from langgraph.checkpoint.memory import MemorySaver
from PyPDF2 import PdfReader
from langchain_text_splitters import RecursiveCharacterTextSplitter
from langchain_core.documents import Document
from langchain_milvus import Milvus

os.environ["DEEPSEEK_API_KEY"] = "sk-768d606015cc4d43a7846ede3c34ba0d"
HE_KEY = "db500f3933c945298e1503a182fbc1be"

checkpointer = MemorySaver()
config: RunnableConfig = {"configurable": {"thread_id": "user_session_1"}}

llm = ChatDeepSeek(model="deepseek-chat", streaming=True)

# 读取提示词
prompt_file_path = "提示词.md"
try:
    with open(prompt_file_path, "r", encoding="utf-8") as f:
        system_prompt_text = f.read().strip()
except FileNotFoundError:
    system_prompt_text = "你是一个有用的学习助手。"


def pdf_read(pdf_doc):
    text = ""
    for pdf in pdf_doc:
        pdf_reader = PdfReader(pdf)
        for page in pdf_reader.pages:
            text += page.extract_text()
    return text


# ✅ 1. 先创建 embeddings 和 vectorstore
class OllamaRequestsEmbeddings(Embeddings):
    def __init__(self, model: str, base_url: str = "http://172.17.0.2:11434", timeout: int = 120):  # ✅ 修正 IP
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


print("🧪 创建 embeddings...")
embeddings = OllamaRequestsEmbeddings(model="nomic-embed-text:latest", base_url="http://localhost:11434")

# 处理文档
content = pdf_read(["./文本.pdf"])
documents = [Document(page_content=content)]
text_splitter = RecursiveCharacterTextSplitter(chunk_size=1000, chunk_overlap=300)
splits = text_splitter.split_documents(documents)

print("🧪 创建 Milvus vectorstore...")
vectorstore = Milvus.from_documents(
    documents=splits,
    collection_name="test",
    embedding=embeddings,
    connection_args={
        "uri": "https://in03-f8578d67383d269.serverless.aws-eu-central-1.cloud.zilliz.com",
        "user": "db_f8578d67383d269",
        "password": "Fl2/6l-DTTXQ(K;F",
        "secure": True,
        "timeout": 50000,
        "enable_dynamic_coordinate": True,
    },
    drop_old=True,
    consistency_level="Strong",
)

print("✅ Vectorstore 创建成功！")


# ✅ 2. 现在定义工具（vectorstore 已存在）
@tool
def get_weather(city: str) -> str:
    """查询天气的工具"""
    url = f"https://v2.xxapi.cn/api/weather?city={city}&key=470197e122428777"
    payload = {}
    headers = {"User-Agent": "xiaoxiaoapi/1.0.0"}
    response = requests.request("GET", url, headers=headers, data=payload)
    return response.text


@tool
def online_search(query: str) -> str:
    """联网搜索最新信息。使用这个工具回答需要实时数据的查询。"""
    search = DuckDuckGoSearchRun()
    return search.run(query)


@tool
def rag_search(query: str) -> str:
    """搜索PDF文档内容。用于回答关于文档的问题。"""
    docs = vectorstore.similarity_search(query, k=3)  # ✅ 现在可以访问了
    return "\n\n".join([doc.page_content for doc in docs])


# ✅ 3. 创建代理
prompt = ChatPromptTemplate.from_messages([("system", system_prompt_text), ("user", "{input}"), ("placeholder", "{agent_scratchpad}")])

agent = create_agent(
    model=llm,
    tools=[get_weather, online_search, rag_search],
    system_prompt=system_prompt_text,
    checkpointer=checkpointer,
)

print("\n🚀 代理启动成功！输入问题（直接回车退出）：")

# 用户交互
while query := input("\n您: "):
    print("AI: ", end="", flush=True)
    for chunk in agent.stream({"messages": [HumanMessage(content=query)]}, config, stream_mode="values"):
        last_message = chunk["messages"][-1]
        if hasattr(last_message, "content") and last_message.content:
            print(last_message.content, end="", flush=True)
    print("\n")  # 换行
