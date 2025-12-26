import os

os.environ["OLLAMA_USER_AGENT"] = "LangChainApp/1.0"  # 保留这行

from langchain_ollama import OllamaEmbeddings

print("🧪 测试所有模型 (修复版):")
models = ["nomic-embed-text", "mxbai-embed-large", "bge-m3"]

for model in models:
    try:
        print(f"\n测试 {model}...")
        embeddings = OllamaEmbeddings(
            model=model,
            base_url="http://localhost:11434",  # ✅ 关键：明确指定 Docker 地址
        
            num_gpu=2,  # 可选：使用 GPU 加速
        )
        emb = embeddings.embed_query("泰勒展开是什么")
        print(f"✅ {model} 成功！维度: {len(emb)}")
    except Exception as e:
        print(f"❌ {model} 失败: {str(e)}")
