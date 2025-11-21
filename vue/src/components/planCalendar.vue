<template>
  <el-calendar>
    <!-- 1. 把 data 传进来 -->
    <template #date-cell="{ data }">
      <div class="cell">
        <!-- 2. 用 data.day 当 key，去 customText 里取文字 -->
        <div class="day">{{ data.day.split("-")[2] }}</div>
        <div class="text">{{ customText[data.day] || "" }}</div>
      </div>
    </template>
  </el-calendar>
</template>

<script setup lang="ts">
// 3. 提前把“每一天要显示的文字”算好（限制一下字数）
type CalendarTextMap = Record<string, string>;
const customText: CalendarTextMap = {
  "2025-11-20": "完成xxx",
  "2025-11-21": "完成xxxx",
  "2025-11-22": "完成xxxxxxxxxx",
  "2025-11-25": "爆款",
  // 没有写的日期就什么都不显示
};
</script>

<style scoped>
.cell {
  text-align: center;
  font-size: 12px;
}
.text {
  color: #2563eb;
  margin-top: 4px;
}
</style>
