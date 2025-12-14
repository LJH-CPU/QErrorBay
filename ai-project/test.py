import os
from langchain.agents import create_agent
from langchain_deepseek import ChatDeepSeek
import requests
from langchain.tools import tool

# 设置环境变量（推荐方式）
os.environ["DEEPSEEK_API_KEY"] = "sk-768d606015cc4d43a7846ede3c34ba0d"

HE_KEY = "db500f3933c945298e1503a182fbc1be"
# 创建大模型 - 方式1：使用环境变量
llm = ChatDeepSeek(model="deepseek-chat",streaming=True ) # 必须设置为 True

prompt_file_path = "提示词.md"  # 确保该文件与你的Python脚本在同一目录，或使用完整路径
try:
    with open(prompt_file_path, "r", encoding="utf-8") as f:
        system_prompt_text = f.read().strip()  # 读取并去除首尾空格/换行
except FileNotFoundError:
    print(f"错误：未找到提示词文件 '{prompt_file_path}'，将使用默认提示词。")
    system_prompt_text = "你是一个有用的天气助手。"  # 设置一个默认值

@tool
def get_weather(city: str) -> str:
    """查询天气的工具"""
    url = f"https://v2.xxapi.cn/api/weather?city={city}&key=470197e122428777"
    payload = {}
    headers = {"User-Agent": "xiaoxiaoapi/1.0.0"}
    response = requests.request("GET", url, headers=headers, data=payload)
    return response.text


agent = create_agent(
    model=llm,
    tools=[get_weather],
    system_prompt=system_prompt_text,
)

# Run the agent
# result = agent.invoke({"messages": [{"role": "user", "content": "那我明天可以不带伞吗？"}]})
# print(result)

# 流式输出
for chunk in agent.stream({"messages": [{"role": "user", "content": "下周一，我要去宜宾旅行，有没有好的建议"}]}, stream_mode="values"):
    #    print(chunk["messages"][-1])
    last_message = chunk["messages"][-1]
    if hasattr(last_message, "content") and last_message.content:
        print(last_message.content, end="", flush=True)
