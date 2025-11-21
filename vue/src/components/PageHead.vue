<template>
  <div>
    <header class="bg-blue-600 text-white px-4 py-3 flex items-center justify-between shadow">
      <!-- 左侧标题 -->
      <h1 class="text-lg font-semibold">拾错题海</h1>
      <!-- 右侧按钮 -->

      <el-button
        type="primary"
        @click="show = true"
        class="p-2 rounded hover:bg-blue-500 transition"
        >点我登录</el-button
      >

      <!-- 同步控制显隐 -->
      <LoginDialog v-model="show" />

      <button v-show="show" class="p-2 rounded hover:bg-blue-500 transition">
        <span class="block text-sm">个人中心</span>
      </button>
    </header>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import LoginDialog from "./LoginDialog.vue";

const show = ref(false);
</script>
