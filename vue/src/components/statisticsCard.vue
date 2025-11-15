<template>
  <!-- 横向长方形卡片 -->
  <div
    class="w-full mx-auto bg-white rounded-xl shadow-md p-4 flex items-center justify-between gap-6"
  >
    <!-- 1. 左侧标题 -->
    <h3 class="text-lg font-semibold text-gray-800 whitespace-nowrap">过去 30 天</h3>

    <!-- 2. 中间数据区（横向三列） -->
    <div class="flex-1 grid grid-cols-3 gap-6">
      <!-- 订阅者总数 -->
      <div class="flex items-center space-x-3">
        <span class="w-1 h-6 bg-blue-500 rounded-full"></span>
        <div>
          <p class="text-sm text-gray-500">订阅者总数</p>
          <p class="text-xl font-bold text-gray-900">71,897</p>
        </div>
      </div>

      <!-- 平均打开率 -->
      <div class="flex items-center space-x-3">
        <span class="w-1 h-6 bg-green-500 rounded-full"></span>
        <div>
          <p class="text-sm text-gray-500">平均打开率</p>
          <p class="text-xl font-bold text-gray-900">58.16%</p>
        </div>
      </div>

      <!-- 平均点击率 -->
      <div class="flex items-center space-x-3">
        <span class="w-1 h-6 bg-purple-500 rounded-full"></span>
        <div>
          <p class="text-sm text-gray-500">平均点击率</p>
          <p class="text-xl font-bold text-gray-900">24.57%</p>
        </div>
      </div>
    </div>

    <!-- 3. 右侧查看全部 -->
    <a href="#" class="text-sm text-blue-600 hover:underline self-center whitespace-nowrap">
      查看全部
    </a>
  </div>
</template>
