<template>
  <div class="bg-gray-100 p-4">
    <h1 class="text-2xl font-bold mb-6">摄图网络科技有限公司</h1>
    <p class="text-lg mb-6">客服后台信息服务</p>

    <div class="flex flex-row-reverse justify-center mb-6">
      <button class="px-4 py-2 mr-2 bg-gray-200 rounded">今天</button>
      <button class="px-4 py-2 mr-2 bg-gray-200 rounded">本周</button>
      <button class="px-4 py-2 mr-2 bg-blue-600 text-white rounded">本月</button>
      <button class="px-4 py-2 mr-2 bg-gray-200 rounded">本季度</button>
      <button class="px-4 py-2 bg-gray-200 rounded">本年度</button>
    </div>

    <div class="grid grid-cols-3 gap-6 mb-6">
      <!-- 活动收入卡片 -->
      <div class="bg-white p-4 rounded shadow">
        <h2 class="text-lg font-semibold mb-2">活动收入</h2>
        <p class="text-2xl font-bold mb-2">¥3,265.63</p>
        <div class="flex items-center">
          <div class="w-16 h-16 mr-4">
            <!-- 模拟环形图 -->
            <svg class="w-16 h-16" viewBox="0 0 100 100">
              <circle
                cx="50"
                cy="50"
                r="40"
                fill="none"
                stroke="#facc15"
                stroke-width="8"
                stroke-dasharray="251.2"
                stroke-dashoffset="150.72"
              />
              <circle
                cx="50"
                cy="50"
                r="40"
                fill="none"
                stroke="#3b82f6"
                stroke-width="8"
                stroke-dasharray="251.2"
                stroke-dashoffset="200.96"
              />
              <circle
                cx="50"
                cy="50"
                r="40"
                fill="none"
                stroke="#ef4444"
                stroke-width="8"
                stroke-dasharray="251.2"
                stroke-dashoffset="226.08"
              />
              <circle
                cx="50"
                cy="50"
                r="40"
                fill="none"
                stroke="#22c55e"
                stroke-width="8"
                stroke-dasharray="251.2"
                stroke-dashoffset="243.648"
              />
            </svg>
          </div>
          <div class="text-sm">
            <p class="text-red-500"><span class="text-xs">●</span> 送花</p>
            <p class="text-blue-500"><span class="text-xs">●</span> 保险</p>
            <p class="text-red-500"><span class="text-xs">●</span> 送卡</p>
            <p class="text-blue-500"><span class="text-xs">●</span> 鱼油</p>
          </div>
        </div>
      </div>

      <!-- 运营成本卡片 -->
      <div class="bg-white p-4 rounded shadow">
        <h2 class="text-lg font-semibold mb-2">运营成本</h2>
        <p class="text-2xl font-bold mb-2">¥1,455.5</p>
        <div class="flex items-center">
          <div class="w-16 h-16 mr-4">
            <svg class="w-16 h-16" viewBox="0 0 100 100">
              <circle
                cx="50"
                cy="50"
                r="40"
                fill="none"
                stroke="#ef4444"
                stroke-width="8"
                stroke-dasharray="251.2"
                stroke-dashoffset="100.48"
              />
              <circle
                cx="50"
                cy="50"
                r="40"
                fill="none"
                stroke="#3b82f6"
                stroke-width="8"
                stroke-dasharray="251.2"
                stroke-dashoffset="150.72"
              />
              <circle
                cx="50"
                cy="50"
                r="40"
                fill="none"
                stroke="#facc15"
                stroke-width="8"
                stroke-dasharray="251.2"
                stroke-dashoffset="200.96"
              />
              <circle
                cx="50"
                cy="50"
                r="40"
                fill="none"
                stroke="#22c55e"
                stroke-width="8"
                stroke-dasharray="251.2"
                stroke-dashoffset="226.08"
              />
            </svg>
          </div>
          <div class="text-sm">
            <p class="text-red-500"><span class="text-xs">●</span> 送花</p>
            <p class="text-blue-500"><span class="text-xs">●</span> 保险</p>
            <p class="text-red-500"><span class="text-xs">●</span> 送卡</p>
            <p class="text-blue-500"><span class="text-xs">●</span> 鱼油</p>
          </div>
        </div>
      </div>

      <!-- 收入分布卡片 -->
      <div class="bg-white p-4 rounded shadow">
        <h2 class="text-lg font-semibold mb-2">收入分布</h2>
        <p class="text-2xl font-bold mb-2">¥851.26</p>
        <div class="flex items-center">
          <div class="w-16 h-16 mr-4">
            <svg class="w-16 h-16" viewBox="0 0 100 100">
              <circle
                cx="50"
                cy="50"
                r="40"
                fill="none"
                stroke="#ef4444"
                stroke-width="8"
                stroke-dasharray="251.2"
                stroke-dashoffset="50.24"
              />
              <circle
                cx="50"
                cy="50"
                r="40"
                fill="none"
                stroke="#3b82f6"
                stroke-width="8"
                stroke-dasharray="251.2"
                stroke-dashoffset="100.48"
              />
              <circle
                cx="50"
                cy="50"
                r="40"
                fill="none"
                stroke="#facc15"
                stroke-width="8"
                stroke-dasharray="251.2"
                stroke-dashoffset="150.72"
              />
              <circle
                cx="50"
                cy="50"
                r="40"
                fill="none"
                stroke="#22c55e"
                stroke-width="8"
                stroke-dasharray="251.2"
                stroke-dashoffset="200.96"
              />
            </svg>
          </div>
          <div class="text-sm">
            <p class="text-red-500"><span class="text-xs">●</span> 送花</p>
            <p class="text-blue-500"><span class="text-xs">●</span> 保险</p>
            <p class="text-red-500"><span class="text-xs">●</span> 送卡</p>
            <p class="text-blue-500"><span class="text-xs">●</span> 鱼油</p>
          </div>
        </div>
      </div>
    </div>

    <div class="grid grid-cols-4 gap-6 mb-6">
      <!-- 环比增长卡片 -->
      <div class="bg-blue-600 text-white p-4 rounded shadow col-span-1">
        <h2 class="text-lg font-semibold mb-2">环比增长</h2>
        <p class="text-3xl font-bold mb-2">28.26%</p>
        <p class="text-sm mb-2">+25.58% <i class="fas fa-caret-up"></i></p>
        <div class="w-full h-16 mb-2">
          <svg class="w-full h-full" viewBox="0 0 100 20">
            <path d="M10,10 C30,5 70,15 90,10" stroke="white" stroke-width="2" fill="none" />
          </svg>
        </div>
        <p class="text-xs mb-2">张三、李四、刘乐已送达</p>
        <button class="text-xs text-blue-200">查看更多&gt;</button>
      </div>

      <!-- 历史趋势卡片 -->
      <div class="bg-white p-4 rounded shadow col-span-3">
        <h2 class="text-lg font-semibold mb-4">历史趋势</h2>
        <div class="w-full h-64 relative">
          <svg class="w-full h-full" viewBox="0 0 100 40">
            <!-- 盈利趋势 -->
            <path
              d="M0,30 C10,20 20,25 30,20 C40,15 50,20 60,25 C70,30 80,25 90,30 C100,35 110,30 120,30"
              stroke="#3b82f6"
              stroke-width="2"
              fill="url(#profitGradient)"
            />
            <!-- 销售趋势 -->
            <path
              d="M0,10 C10,20 20,15 30,20 C40,25 50,20 60,25 C70,30 80,25 90,30 C100,35 110,30 120,30"
              stroke="#ec4899"
              stroke-width="2"
              fill="url(#salesGradient)"
            />
            <!-- 坐标轴 -->
            <line x1="0" y1="0" x2="0" y2="40" stroke="gray" stroke-width="1" />
            <line
              x1="0"
              y1="10"
              x2="120"
              y2="10"
              stroke="gray"
              stroke-width="1"
              stroke-dasharray="2,2"
            />
            <line
              x1="0"
              y1="20"
              x2="120"
              y2="20"
              stroke="gray"
              stroke-width="1"
              stroke-dasharray="2,2"
            />
            <line
              x1="0"
              y1="30"
              x2="120"
              y2="30"
              stroke="gray"
              stroke-width="1"
              stroke-dasharray="2,2"
            />
            <line x1="0" y1="40" x2="120" y2="40" stroke="gray" stroke-width="1" />
            <line
              x1="30"
              y1="0"
              x2="30"
              y2="40"
              stroke="gray"
              stroke-width="1"
              stroke-dasharray="2,2"
            />
            <line
              x1="60"
              y1="0"
              x2="60"
              y2="40"
              stroke="gray"
              stroke-width="1"
              stroke-dasharray="2,2"
            />
            <line
              x1="90"
              y1="0"
              x2="90"
              y2="40"
              stroke="gray"
              stroke-width="1"
              stroke-dasharray="2,2"
            />
            <!-- 数据点 -->
            <circle cx="30" cy="20" r="1.5" fill="#ec4899" />
            <circle cx="70" cy="30" r="1.5" fill="#3b82f6" />
          </svg>
          <defs>
            <linearGradient id="profitGradient" x1="0" y1="30" x2="0" y2="0">
              <stop offset="0%" stop-color="rgba(59, 130, 246, 0.3)" />
              <stop offset="100%" stop-color="rgba(59, 130, 246, 0)" />
            </linearGradient>
            <linearGradient id="salesGradient" x1="0" y1="30" x2="0" y2="0">
              <stop offset="0%" stop-color="rgba(236, 72, 153, 0.3)" />
              <stop offset="100%" stop-color="rgba(236, 72, 153, 0)" />
            </linearGradient>
          </defs>
          <div
            class="absolute top-1/4 left-1/4 bg-white border border-gray-200 rounded p-2 text-sm shadow"
          >
            <p>日期销售节点</p>
            <p>2019-09-29</p>
          </div>
          <div class="absolute bottom-2 left-2 text-xs">00</div>
          <div class="absolute bottom-2 left-1/4 text-xs">00</div>
          <div class="absolute bottom-2 left-1/2 text-xs">2</div>
          <div class="absolute bottom-2 left-2/3 text-xs">4</div>
          <div class="absolute bottom-2 left-3/4 text-xs">6</div>
          <div class="absolute bottom-2 left-4/5 text-xs">8</div>
          <div class="absolute bottom-2 left-5/6 text-xs">10</div>
          <div class="absolute bottom-2 left-6/7 text-xs">12</div>
          <div class="absolute bottom-2 left-7/8 text-xs">14</div>
          <div class="absolute bottom-2 left-11/12 text-xs">16</div>
          <div class="absolute top-2 left-2 text-xs">30</div>
          <div class="absolute top-1/2 left-2 text-xs">20</div>
          <div class="absolute bottom-1/2 left-2 text-xs">10</div>
        </div>
      </div>
    </div>

    <!-- 同比增长卡片 -->
    <div class="bg-blue-600 text-white p-4 rounded shadow w-1/4">
      <h2 class="text-lg font-semibold mb-2">同比增长</h2>
      <p class="text-3xl font-bold mb-2">-58.26%</p>
      <p class="text-sm mb-2">-25.58% <i class="fas fa-caret-up"></i></p>
      <div class="w-full h-16 mb-2">
        <svg class="w-full h-full" viewBox="0 0 100 20">
          <path d="M10,10 C30,15 70,5 90,10" stroke="white" stroke-width="2" fill="none" />
        </svg>
      </div>
      <p class="text-xs mb-2">张三、李四、刘乐已送达</p>
      <button class="text-xs text-blue-200">查看更多&gt;</button>
    </div>
  </div>
</template>

<script setup lang="ts">
// 可在此处添加 TypeScript 类型定义和业务逻辑
</script>

<style scoped>
/* 可根据需要添加局部样式 */
</style>
