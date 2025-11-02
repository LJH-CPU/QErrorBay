<template>
  <div class="h-screen flex flex-col bg-gray-50">
    <!-- 顶部标题 -->
    <header class="bg-blue-600 text-white px-4 py-3 flex items-center justify-between shadow">
      <!-- 左侧标题 -->
      <h1 class="text-lg font-semibold">拾错题海</h1>

      <!-- 右侧按钮 -->
      <button class="p-2 rounded hover:bg-blue-500 transition">
        <span class="block text-sm">个人中心</span>
      </button>
    </header>

    <!-- 中间占位 -->
    <main class="flex-1 p-4">
      <!-- 以后想放啥就放啥 -->

      <div class="flex h-screen bg-gray-50">
        <!-- 1. 左侧目录条 -->
        <aside class="w-60 bg-gray-100 flex flex-col items-center py-4 space-y-4 shadow">
          <!-- 单个图标按钮 -->
          <button
            v-for="(item, idx) in menuList"
            :key="idx"
            class="w-12 h-12 rounded-lg hover:bg-white hover:shadow flex flex-col items-center justify-center text-gray-600 hover:text-blue-600 transition"
            :class="{ 'bg-white shadow text-blue-600': active === idx }"
            @click="active = idx"
          >
            <span class="text-xl mb-1">{{ item.icon }}</span>
            <span class="text-xs">{{ item.label }}</span>
          </button>
        </aside>

        <!-- 2. 右侧主内容区（先空着） -->
        <main class="flex-1 p-6">
        <kimiinput/>

        </main>
      </div>
    </main>

    <!-- 底部导航 -->
    <nav class="grid grid-cols-4 bg-white border-t border-gray-200 text-xs text-gray-500">
      <button class="p-3 text-center hover:bg-gray-100">
        <span class="block mb-1 text-lg">🏠</span>首页
      </button>
      <button class="p-3 text-center hover:bg-gray-100">
        <span class="block mb-1 text-lg">📊</span>数据统计
      </button>
      <button class="p-3 text-center hover:bg-gray-100">
        <span class="block mb-1 text-lg">📚</span>错题库
      </button>
      <button class="p-3 text-center hover:bg-gray-100">
        <span class="block mb-1 text-lg">📅</span>复习计划
      </button>
    </nav>
  </div>
</template>

<script setup lang="ts">
// 空脚本，后面再写逻辑
import { ref } from "vue";
import kimiinput from "./kimiinput.vue";


const active = ref(0); // 默认高亮第一项

const menuList = ref([
  { icon: "💬", label: "会话" },
  { icon: "📄", label: "PPT" },
  { icon: "🔍", label: "学术" },
  { icon: "📚", label: "历史" },
  { icon: "🎯", label: "推荐" },
  { icon: "📱", label: "应用" },
  { icon: "📊", label: "数据" },
  { icon: "💡", label: "灵感" },
]);
</script>
