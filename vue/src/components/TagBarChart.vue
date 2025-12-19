<template>
  <div ref="box" class="w-full h-80"></div>
</template>

<script setup lang="ts">
import { computed, onMounted, ref, watch } from "vue";
import * as echarts from "echarts/core";
import { BarChart } from "echarts/charts";
import { GridComponent, TooltipComponent, TitleComponent } from "echarts/components";
import { CanvasRenderer } from "echarts/renderers";
import type { Statistics } from "@/types/statistics"; // ✅ type 导入

echarts.use([BarChart, GridComponent, TooltipComponent, TitleComponent, CanvasRenderer]);

/* props */
const props = defineProps<{ statistics: Statistics }>();

/* dom ref */
const box = ref<HTMLDivElement>();
let chart: echarts.ECharts;

/* 拷贝 + 排序（不改动原 prop） */
const sortedData = computed(() => [...props.statistics.fakeData].sort((a, b) => b.count - a.count));

/* 响应式图表配置 */
const option = computed(() => ({
  title: { text: "标签数量", left: "center" },
  tooltip: { trigger: "axis", axisPointer: { type: "shadow" } },
  grid: { left: "3%", right: "4%", bottom: "3%", containLabel: true },
  xAxis: {
    type: "category",
    data: sortedData.value.map((i) => i.tag),
    axisLabel: { interval: 0, rotate: 25 },
  },
  yAxis: { type: "value", name: "数量" },
  series: [
    {
      name: "数量",
      type: "bar",
      data: sortedData.value.map((i) => i.count),
      itemStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: "#409eff" },
          { offset: 1, color: "#67c23a" },
        ]),
      },
      label: { show: true, position: "top" },
    },
  ],
}));

/* 生命周期 */
onMounted(() => {
  chart = echarts.init(box.value!);
  chart.setOption(option.value);
  window.addEventListener("resize", () => chart.resize());
});

/* 数据变化自动重绘 */
watch(option, () => chart.setOption(option.value), { deep: true });
</script>
