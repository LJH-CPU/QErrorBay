import os
from langchain.agents import create_agent
from langchain_deepseek import ChatDeepSeek
import requests
from langchain.tools import tool
from langchain_core.runnables import RunnableConfig

# from langchain_community.utilities import SQLDatabase
from langchain_community.tools import DuckDuckGoSearchRun
from langchain_core.prompts import ChatPromptTemplate
from langchain_core.messages import HumanMessage  # 只需这一行新增导入
from langgraph.checkpoint.memory import MemorySaver  # 内存checkpointer

# 设置环境变量（推荐方式）
os.environ["DEEPSEEK_API_KEY"] = "sk-768d606015cc4d43a7846ede3c34ba0d"

# db = SQLDatabase.from_uri(
#     "mysql+pymysql://username:password@localhost/learning_db"
#     # 替换为你的MySQL连接字符串
# )

HE_KEY = "db500f3933c945298e1503a182fbc1be"

checkpointer = MemorySaver()  # 持久化对话状态(短期记忆)

config :RunnableConfig= {"configurable": {"thread_id": "user_session_1"} }

# 创建大模型 - 方式1：使用环境变量
llm = ChatDeepSeek(model="deepseek-chat", streaming=True)  # 必须设置为 True

# 导入提示词
prompt_file_path = "提示词.md"
try:
    with open(prompt_file_path, "r", encoding="utf-8") as f:
        system_prompt_text = f.read().strip()  # 读取并去除首尾空格/换行
except FileNotFoundError:
    print(f"错误：未找到提示词文件 '{prompt_file_path}'，将使用默认提示词。")
    system_prompt_text = "你是一个有用的学习助手。"  # 设置一个默认值


# 定义工具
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
    return search.run(query)  # 传入query参数


# 定义消息列表
prompt = ChatPromptTemplate.from_messages([("system", system_prompt_text), ("user", "{input}"), ("placeholder", "{agent_scratchpad}")])  # 关键：{input}不是{messages}


# 构建智能体
agent = create_agent(
    model=llm,
    tools=[get_weather, online_search],
    system_prompt=system_prompt_text,
    checkpointer=checkpointer,
)

# 流式输出
# for chunk in agent.stream({"messages": [{"role": "user", "content": "你好，我无法理解泰勒展示.你可以给我解释一下吗?"}]}, stream_mode="values"):
#     #    print(chunk["messages"][-1])
#     last_message = chunk["messages"][-1]
#     if hasattr(last_message, "content") and last_message.content:
#         print(last_message.content, end="", flush=True)


# 消息列表对话
# query = "泰勒公式是什么，请联网搜索"

# 用户输入问题

while query := input():
    # 流式输出答案
    for chunk in agent.stream({"messages": [HumanMessage(content=query)]}, config,stream_mode="values"):
        last_message = chunk["messages"][-1]
        if hasattr(last_message, "content") and last_message.content:
            print(last_message.content, end="", flush=True)
