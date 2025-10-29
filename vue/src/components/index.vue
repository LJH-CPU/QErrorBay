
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
</script>
