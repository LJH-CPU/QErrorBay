<template>
  <div ref="box" class="w-full h-80"></div>
</template>

<script setup lang="ts">
import { onMounted, ref } from "vue";
import * as echarts from "echarts/core";
import { BarChart } from "echarts/charts";
import { GridComponent, TooltipComponent, TitleComponent } from "echarts/components";
import { CanvasRenderer } from "echarts/renderers";

echarts.use([BarChart, GridComponent, TooltipComponent, TitleComponent, CanvasRenderer]);

const box = ref<HTMLDivElement>();
let chart: echarts.ECharts;

// 1. 静态假数据 —— 后面你替换成接口即可
const fakeData = [
  { tag: "Vue3", count: 120 },
  { tag: "React", count: 95 },
  { tag: "TypeScript", count: 88 },
  { tag: "Vite", count: 76 },
  { tag: "Tailwind", count: 72 },
  { tag: "Pinia", count: 65 },
  { tag: "ESLint", count: 58 },
  { tag: "Prettier", count: 45 },
  { tag: "Vitest", count: 38 },
  { tag: "Docker", count: 30 },
].sort((a, b) => b.count - a.count); // 降序

const option: echarts.EChartsCoreOption = {
  title: { text: "标签数量（静态示例）", left: "center" },
  tooltip: { trigger: "axis", axisPointer: { type: "shadow" } },
  grid: { left: "3%", right: "4%", bottom: "3%", containLabel: true },
  xAxis: {
    type: "category",
    data: fakeData.map((i) => i.tag),
    axisLabel: { interval: 0, rotate: 25 },
  },
  yAxis: { type: "value", name: "数量" },
  series: [
    {
      name: "数量",
      type: "bar",
      data: fakeData.map((i) => i.count),
      itemStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: "#409eff" },
          { offset: 1, color: "#67c23a" },
        ]),
      },
      label: { show: true, position: "top" },
    },
  ],
};

onMounted(() => {
  chart = echarts.init(box.value!);
  chart.setOption(option);
  window.addEventListener("resize", () => chart.resize());
});
</script>
