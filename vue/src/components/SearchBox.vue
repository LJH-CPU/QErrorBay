<!-- KimiInput.vue -->
<template>
  <form @submit.prevent="send" class="relative w-full max-w-3xl mx-auto">
    <!-- 输入框容器 -->
    <div
      class="flex items-end gap-2 bg-white rounded-2xl px-4 py-3 shadow-sm border border-gray-200 focus-within:border-blue-500 focus-within:shadow-md transition"
    >
      <!-- 自动增高文本域 -->
      <textarea
        ref="ta"
        v-model="text"
        rows="1"
        maxlength="4000"
        placeholder="尽管问吧…"
        class="w-full max-h-48 resize-none text-sm leading-normal outline-none scrollbar-thin scrollbar-thumb-gray-300 scrollbar-track-transparent"
        @keydown="onKeydown"
        @input="autoHeight"
      />

      <!-- 发送按钮 -->
      <button
        type="submit"
        :disabled="!text.trim()"
        class="shrink-0 w-8 h-8 rounded-full flex items-center justify-center text-white disabled:bg-gray-300 disabled:cursor-not-allowed bg-blue-600 hover:bg-blue-700 transition"
      >
        <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 20 20">
          <path
            d="M2.925 5.025l14.95-4.3a.5.5 0 01.6.6l-4.3 14.95a.5.5 0 01-.85.26l-3.6-3.6-2.3 2.3a.5.5 0 01-.7 0l-1.4-1.4a.5.5 0 010-.7l2.3-2.3-3.6-3.6a.5.5 0 01.26-.85z"
          />
        </svg>
      </button>
    </div>
  </form>
</template>

<script setup lang="ts">
import { ref, nextTick } from "vue";

const text = ref("");
const ta = ref<HTMLTextAreaElement>();

function autoHeight() {
  nextTick(() => {
    const el = ta.value!;
    el.style.height = "auto";
    el.style.height = el.scrollHeight + "px";
  });
}

function onKeydown(e: KeyboardEvent) {
  if (e.key === "Enter" && !e.shiftKey) {
    e.preventDefault();
    send();
  }
}

function send() {
  if (!text.value.trim()) return;
  // TODO：把 text.value 发出去
  console.log("发送：", text.value);
  text.value = "";
  autoHeight();
}
</script>

<!-- <style scoped>
/* 滚动条细一点（Tailwind 插件已集成时可直接用 scrollbar-thin） */
.scrollbar-thin::-webkit-scrollbar {
  width: 4px;
}
.scrollbar-thumb-gray-300::-webkit-scrollbar-thumb {
  @apply bg-gray-300 rounded-full;
}
</style> -->
