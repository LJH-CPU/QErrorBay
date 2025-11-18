<template>
  <!-- 美化后的统计卡片 -->
  <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6 mb-6">
    <!-- 收入卡片 -->
    <div class="group relative bg-gradient-to-br from-emerald-50 to-emerald-100 p-6 rounded-2xl shadow-lg hover:shadow-xl transition-all duration-300 hover:-translate-y-1 border border-emerald-200/50">
      <!-- 装饰性背景元素 -->
      <div class="absolute top-0 right-0 w-20 h-20 bg-emerald-200/20 rounded-full -translate-y-4 translate-x-4"></div>
      
      <div class="flex items-start justify-between relative z-10">
        <div class="flex flex-col">
          <div class="flex items-center mb-2">
            <div class="w-10 h-10 bg-emerald-500/20 rounded-lg flex items-center justify-center mr-3">
              <svg class="w-5 h-5 text-emerald-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1"></path>
              </svg>
            </div>
            <h2 class="text-lg font-semibold text-emerald-800">活动收入</h2>
          </div>
          <p class="text-3xl font-bold text-emerald-900 mb-1">¥3,265.63</p>
          <p class="text-sm text-emerald-600 flex items-center">
            <span class="inline-flex items-center px-2 py-1 bg-emerald-500/20 rounded-full text-xs font-medium text-emerald-700 mr-2">
              <svg class="w-3 h-3 mr-1" fill="currentColor" viewBox="0 0 20 20">
                <path fill-rule="evenodd" d="M12 7a1 1 0 110-2h5a1 1 0 011 1v5a1 1 0 11-2 0V8.414l-4.293 4.293a1 1 0 01-1.414 0L8 10.414l-4.293 4.293a1 1 0 01-1.414-1.414l5-5a1 1 0 011.414 0L11 10.586 14.586 7H12z" clip-rule="evenodd"></path>
              </svg>
              +12.5%
            </span>
            较上月增长
          </p>
        </div>
        <div class="flex flex-col items-end">
          <RingCircle :percent="72" color-class="stroke-emerald-500" size="w-16 h-16" />
          <span class="text-xs text-emerald-600 mt-1 font-medium">72%</span>
        </div>
      </div>
    </div>

    <!-- 支出卡片 -->
    <div class="group relative bg-gradient-to-br from-amber-50 to-amber-100 p-6 rounded-2xl shadow-lg hover:shadow-xl transition-all duration-300 hover:-translate-y-1 border border-amber-200/50">
      <!-- 装饰性背景元素 -->
      <div class="absolute top-0 right-0 w-20 h-20 bg-amber-200/20 rounded-full -translate-y-4 translate-x-4"></div>
      
      <div class="flex items-start justify-between relative z-10">
        <div class="flex flex-col">
          <div class="flex items-center mb-2">
            <div class="w-10 h-10 bg-amber-500/20 rounded-lg flex items-center justify-center mr-3">
              <svg class="w-5 h-5 text-amber-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 14l-7 7m0 0l-7-7m7 7V3"></path>
              </svg>
            </div>
            <h2 class="text-lg font-semibold text-amber-800">活动支出</h2>
          </div>
          <p class="text-3xl font-bold text-amber-900 mb-1">¥1,845.20</p>
          <p class="text-sm text-amber-600 flex items-center">
            <span class="inline-flex items-center px-2 py-1 bg-amber-500/20 rounded-full text-xs font-medium text-amber-700 mr-2">
              <svg class="w-3 h-3 mr-1" fill="currentColor" viewBox="0 0 20 20">
                <path fill-rule="evenodd" d="M12 13a1 1 0 100 2h5a1 1 0 001-1V9a1 1 0 10-2 0v2.586l-4.293-4.293a1 1 0 00-1.414 0L8 9.586 3.707 5.293a1 1 0 00-1.414 1.414l5 5a1 1 0 001.414 0L11 9.414 14.586 13H12z" clip-rule="evenodd"></path>
              </svg>
              -8.2%
            </span>
            较上月减少
          </p>
        </div>
        <div class="flex flex-col items-end">
          <RingCircle :percent="45" color-class="stroke-amber-500" size="w-16 h-16" />
          <span class="text-xs text-amber-600 mt-1 font-medium">45%</span>
        </div>
      </div>
    </div>

    <!-- 利润卡片 -->
    <div class="group relative bg-gradient-to-br from-rose-50 to-rose-100 p-6 rounded-2xl shadow-lg hover:shadow-xl transition-all duration-300 hover:-translate-y-1 border border-rose-200/50">
      <!-- 装饰性背景元素 -->
      <div class="absolute top-0 right-0 w-20 h-20 bg-rose-200/20 rounded-full -translate-y-4 translate-x-4"></div>
      
      <div class="flex items-start justify-between relative z-10">
        <div class="flex flex-col">
          <div class="flex items-center mb-2">
            <div class="w-10 h-10 bg-rose-500/20 rounded-lg flex items-center justify-center mr-3">
              <svg class="w-5 h-5 text-rose-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z"></path>
              </svg>
            </div>
            <h2 class="text-lg font-semibold text-rose-800">活动利润</h2>
          </div>
          <p class="text-3xl font-bold text-rose-900 mb-1">¥1,420.43</p>
          <p class="text-sm text-rose-600 flex items-center">
            <span class="inline-flex items-center px-2 py-1 bg-rose-500/20 rounded-full text-xs font-medium text-rose-700 mr-2">
              <svg class="w-3 h-3 mr-1" fill="currentColor" viewBox="0 0 20 20">
                <path fill-rule="evenodd" d="M12 7a1 1 0 110-2h5a1 1 0 011 1v5a1 1 0 11-2 0V8.414l-4.293 4.293a1 1 0 01-1.414 0L8 10.414l-4.293 4.293a1 1 0 01-1.414-1.414l5-5a1 1 0 011.414 0L11 10.586 14.586 7H12z" clip-rule="evenodd"></path>
              </svg>
              +24.7%
            </span>
            较上月增长
          </p>
        </div>
        <div class="flex flex-col items-end">
          <RingCircle :percent="90" color-class="stroke-rose-500" size="w-16 h-16" />
          <span class="text-xs text-rose-600 mt-1 font-medium">90%</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import RingCircle from "@/components/RingCircle.vue";
</script>
