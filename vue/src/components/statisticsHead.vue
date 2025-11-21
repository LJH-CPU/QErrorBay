<template>
  <!-- 按钮组 -->
  <div class="flex flex-row-reverse mb-6">
    <el-button-group>
      <el-button
        v-for="item in buttons"
        :key="item.key"
        :type="active === item.key ? 'primary' : ''"
        @click="active = item.key"
      >
        {{ item.label }}
      </el-button>
    </el-button-group>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";

/* 当前激活的按钮 key */
const active = ref("month");

/* 按钮配置 */
const buttons = [
  { key: "today", label: "今天" },
  { key: "week", label: "本周" },
  { key: "month", label: "本月" },
  { key: "quarter", label: "本季度" },
  { key: "year", label: "本年度" },
];
</script>
