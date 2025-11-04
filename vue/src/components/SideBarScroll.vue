<!-- SideBarScroll.vue -->
<template>
  <div class="flex h-screen bg-gray-50 rounded-2xl">
    <!-- 1. 左侧目录 -->
    <aside class="w-56 bg-white shadow flex flex-col">
      <!-- 标题（可选） -->
      <header class="px-4 py-3 border-b border-gray-200 text-sm font-semibold">目录列表</header>

      <!-- 2. 滚动区域：超屏高就自动出滚轮 -->
      <nav class="flex-1 overflow-y-auto px-4 py-2 space-y-1 text-sm">
        <div
          v-for="(item, idx) in list"
          :key="idx"
          class="px-3 py-2 rounded cursor-pointer hover:bg-gray-100"
          :class="{ 'bg-blue-50 text-blue-600': active === idx }"
          @click="active = idx"
        >
          {{ item.title }}
        </div>
      </nav>
    </aside>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";

const active = ref(0);
const list = ref(Array.from({ length: 50 }, (_, i) => ({ title: `第 ${i + 1} 个问题` })));
</script>
