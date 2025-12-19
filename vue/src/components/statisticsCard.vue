<template>
  <div class="grid grid-cols-3 gap-6 mb-6">
    <!-- 错题总数 -->
    <div class="flex bg-white p-4 rounded shadow">
      <div class="flex flex-col items-start">
        <h2 class="text-lg font-semibold text-gray-700">错题总数</h2>
        <p class="text-2xl font-bold text-gray-900">{{ statistics.errorNumber }}</p>
      </div>
      <div class="flex flex-row-reverse flex-auto justify-center">
        <RingCircle :percent="72" color-class="stroke-emerald-500" />
      </div>
    </div>

    <!-- 错题完成数 -->
    <div class="flex bg-white p-4 rounded shadow">
      <div class="flex flex-col items-start">
        <h2 class="text-lg font-semibold text-gray-700">错题完成数</h2>
        <p class="text-2xl font-bold text-gray-900">{{ statistics.errorCompletion }}</p>
      </div>
      <div class="flex flex-row-reverse flex-auto justify-center">
        <RingCircle :percent="45" color-class="stroke-amber-500" />
      </div>
    </div>

    <!-- 今日完成错题 -->
    <div class="flex bg-white p-4 rounded shadow">
      <div class="flex flex-col items-start">
        <h2 class="text-lg font-semibold text-gray-700">今日完成错题</h2>
        <p class="text-2xl font-bold text-gray-900">{{ statistics.todayError }}</p>
      </div>
      <div class="flex flex-row-reverse flex-auto justify-center">
        <RingCircle :percent="90" color-class="stroke-rose-500" />
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import RingCircle from "@/components/RingCircle.vue";
import type { Statistics } from '@/types/statistics'

const props = defineProps<{
  statistics: Statistics
}>()


</script>
