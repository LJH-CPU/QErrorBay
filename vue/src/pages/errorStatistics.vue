<template>
  <div class="bg-gray-100 p-3">
    <!-- 时间栏 -->
    <StatisticsHead />

    <StatisticsCard :statistics="data" />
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

      <button class="text-xs text-blue-200">查看更多&gt;</button>
    </div>

    <!-- 历史趋势卡片 -->
    <div class="bg-white p-4 rounded shadow col-span-3">
      <TagBarChart :statistics="data" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { getErrorStatistics } from "@/api/errorStatistics";
import StatisticsCard from "@/components/statisticsCard.vue";
import StatisticsHead from "@/components/statisticsHead.vue";
import TagBarChart from "@/components/TagBarChart.vue";
import type { Statistics } from "@/types/statistics";
import { onMounted } from "vue";
import { ref } from "vue";
// 可在此处添加 TypeScript 类型定义和业务逻辑

//编写数据库请求

const data = ref<Statistics>({
  errorNumber: 0,
  errorCompletion: 0,
  todayError: 0,
  fakeData: []
});


onMounted(async () => {
  data.value = await getErrorStatistics();
});
</script>

<style scoped></style>
