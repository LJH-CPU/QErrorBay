<template>
  <div
    class="relative inline-flex items-center justify-center"
    :style="{ width: size + 'px', height: size + 'px' }"
  >
    <!-- 背景圆环 -->
    <svg class="absolute inset-0" :viewBox="`0 0 ${viewBox} ${viewBox}`">
      <circle
        :cx="half"
        :cy="half"
        :r="radius"
        class="stroke-gray-200"
        stroke-width="12"
        fill="none"
      />
    </svg>

    <!-- 进度圆环 -->
    <svg class="absolute inset-0 transform -rotate-90" :viewBox="`0 0 ${viewBox} ${viewBox}`">
      <circle
        :cx="half"
        :cy="half"
        :r="radius"
        :stroke-dasharray="circumference"
        :stroke-dashoffset="offset"
        :class="colorClass"
        stroke-width="12"
        stroke-linecap="round"
        fill="none"
        class="transition-all duration-700 ease-out"
      />
    </svg>

    <!-- 中间文字 -->
    <span class="relative text-lg font-semibold text-gray-700">
      {{ Math.round(percent) }}<span class="text-sm">%</span>
    </span>
  </div>
</template>

<script setup lang="ts">
import { computed } from "vue";

interface Props {
  percent: number; // 0-100
  size?: number; // 画布像素
  colorClass?: string; // tailwind 颜色类，如 'stroke-blue-500'
}

const props = withDefaults(defineProps<Props>(), {
  size: 140,
  colorClass: "stroke-blue-500",
});

const viewBox = 100;
const half = 50;
const radius = 44;
const circumference = 2 * Math.PI * radius;

const offset = computed(() => circumference * (1 - props.percent / 100));
</script>
