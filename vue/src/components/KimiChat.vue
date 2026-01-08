<template>
  <div class="flex flex-col bg-gray-50">
    <!-- 消息区 -->
    <div ref="listEl" class="flex-1 h-auto overflow-y-auto p-4 space-y-4">
      <div
        v-for="msg in messages"
        :key="msg.id"
        class="flex"
        :class="msg.role === 'user' ? 'justify-end' : 'justify-start'"
      >
        <div
          class="max-w-[75%] rounded-2xl px-4 py-3 shadow-sm"
          :class="
            msg.role === 'user'
              ? 'bg-gradient-to-r from-blue-500 to-blue-600 text-white'
              : 'bg-white border'
          "
        >
          <div
            v-if="msg.role === 'assistant'"
            v-html="renderMarkdown(msg.content)"
            class="markdown-body text-sm leading-relaxed"
          ></div>
          <div v-else class="text-sm whitespace-pre-wrap">{{ msg.content }}</div>
        </div>
      </div>

      <!-- 加载指示器 -->
      <div v-if="isStreaming && !currentAiMessage" class="flex justify-start">
        <div class="bg-white border rounded-2xl px-4 py-3">
          <div class="flex items-center space-x-2 text-sm text-gray-500">
            <div class="animate-spin rounded-full h-4 w-4 border-b-2 border-blue-500"></div>
            <span>AI思考中...</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 输入区 -->
    <div class="border-t bg-slate-50 p-4" style="position: fixed; bottom: 70px; left: 0; right: 0">
      <div class="flex gap-2 max-w-4xl mx-auto">
        <input
          ref="inputRef"
          v-model="input"
          @keyup.enter="handleSend"
          :placeholder="isStreaming ? '生成中...' : '输入消息，回车发送'"
          class="flex-1 rounded-xl border px-4 py-3 focus:outline-none focus:ring-2 focus:ring-blue-500"
          :disabled="isStreaming"
        />
        <button
          @click="handleSend"
          :disabled="!input.trim() || isStreaming"
          class="px-6 py-3 rounded-xl bg-blue-500 text-white hover:bg-blue-600 disabled:bg-gray-400 shadow-lg font-medium"
        >
          {{ isStreaming ? "生成中..." : "发送" }}
        </button>
        <button
          v-if="isStreaming"
          @click="abortStream"
          class="px-4 py-3 rounded-xl bg-red-500 hover:bg-red-600 text-white shadow-lg font-medium"
        >
          停止
        </button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, nextTick, onMounted, onUnmounted } from "vue";
import { marked } from "marked";
import hljs from "highlight.js/lib/core";
import javascript from "highlight.js/lib/languages/javascript";
import { Client } from "@langchain/langgraph-sdk";

// 高亮配置（不变）
hljs.registerLanguage("javascript", javascript);

// eslint-disable-next-line @typescript-eslint/no-explicit-any
(marked.setOptions as any)({
  highlight(code: string, lang?: string) {
    try {
      return hljs.highlight(code, { language: lang || "plaintext" }).value;
    } catch {
      return hljs.highlightAuto(code).value;
    }
  },
  langPrefix: "hljs language-",
  breaks: true,
});
// 接口定义（不变）
interface Message {
  id: string;
  role: "user" | "assistant";
  content: string;
}

const messages = ref<Message[]>([
  {
    id: "welcome",
    role: "assistant",
    content: "你好！我是AI助手，有什么可以帮你的吗？",
  },
]);
const input = ref("");
const inputRef = ref<HTMLInputElement>();
const listEl = ref<HTMLDivElement>();
const isStreaming = ref(false);
const currentAiMessage = ref<Message | null>(null);
let abortController: AbortController | null = null;

// LangGraph配置（不变）
const client = new Client({
  apiUrl: "http://localhost:2024",
  // apiUrl: "https://frp-oil.com:50193",
});
const ASSISTANT_ID = "rag_agent";

const renderMarkdown = (md: string) => {
  try {
    return marked(md);
  } catch (error) {
    console.error("Markdown渲染错误:", error);
    return md;
  }
};

const scrollToBottom = async () => {
  await nextTick();
  if (listEl.value) {
    listEl.value.scrollTo({
      top: listEl.value.scrollHeight,
      behavior: "smooth",
    });
  }
};

/** 【核心修改】handleSend函数 - 支持流式传输 */
const handleSend = async () => {
  if (!input.value.trim() || isStreaming.value) return;

  const userContent = input.value.trim();
  input.value = "";

  // 添加用户消息
  const userMsg: Message = {
    id: `user-${Date.now()}`,
    role: "user" as const,
    content: userContent,
  };
  messages.value.push(userMsg);
  await scrollToBottom();

  // 创建并立即添加AI消息（显示打字机效果）
  currentAiMessage.value = {
    id: `ai-${Date.now()}`,
    role: "assistant" as const,
    content: "",
  };
  messages.value.push(currentAiMessage.value!);
  await scrollToBottom();

  isStreaming.value = true;
  abortController = new AbortController();

  try {
    console.log("🚀 开始流式请求...");

    /** 【关键修改1】使用 "messages" 模式实现token-by-token流式 */
    // !!!注意这里修改了源码，原代码没有4个参数的函数，我自己加了一个函数重载。没有第四个参数，ai无法回答到前端
    const stream = await client.runs.stream(
      null, // 线程ID，如果为null则表示创建一个新的线程 (无状态运行)
      ASSISTANT_ID,
      {
        input: {
          messages: [{ role: "human", content: userContent }],
        },
      },
      {
        streamMode: "messages", // 【修改】"values" → "messages" 逐token流式
        signal: abortController.signal,
      }
    );

    console.log("📡 开始迭代流...");

    for await (const chunk of stream) {
      if (!chunk || typeof chunk !== "object") continue;

      console.log("📦 chunk完整结构:", JSON.stringify(chunk, null, 2));

      /** 【关键修改2】正确解析不同模式的chunk结构 */
      // eslint-disable-next-line @typescript-eslint/no-explicit-any
      let data: any = null;

      // SDK解析的SSE格式：{ event: "values", data: { messages: [...] } }
      if (chunk.event && chunk.data) {
        data = chunk.data;
      }
      // 直接状态或元组模式
      else if (chunk.data) {
        data = chunk;
      }

      if (!data?.messages || !Array.isArray(data.messages)) {
        console.log("⚠️ 无messages，继续...");
        continue;
      }

      // 取最新AI消息（最后一个，通常是ai type）
      const latestMsg = data.messages[data.messages.length - 1];
      console.log("📄 最新消息:", latestMsg);

      /** 【关键修改3】使用 "type: 'ai'" 而非 "role: 'ai'" */
      if (latestMsg?.type === "ai" && latestMsg.content) {
        currentAiMessage.value!.content = latestMsg.content; // 增量更新，实现流式
        await scrollToBottom();
      }
    }

    console.log("🏁 流结束！");
    // eslint-disable-next-line @typescript-eslint/no-explicit-any
  } catch (error: any) {
    if (error.name === "AbortError") {
      console.log("⏹️ 用户停止生成");
      if (currentAiMessage.value) {
        currentAiMessage.value.content += "\n\n(生成已停止)";
      }
    } else {
      console.error("❌ 流错误:", error);
      if (currentAiMessage.value) {
        currentAiMessage.value.content = `抱歉，生成过程中出现错误: ${error.message}`;
      }
    }
  } finally {
    isStreaming.value = false;
    currentAiMessage.value = null;
    abortController = null;
    inputRef.value?.focus();
  }
};

const abortStream = () => {
  if (abortController) {
    abortController.abort();
  }
  isStreaming.value = false;
};

onMounted(() => {
  setTimeout(() => {
    inputRef.value?.focus();
  }, 100);
});

onUnmounted(() => {
  if (abortController) {
    abortController.abort();
  }
});
</script>

<style scoped>
/* 滚动条美化 */
::-webkit-scrollbar {
  width: 8px;
}
::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 4px;
}
::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 4px;
}
::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}
</style>
