<template>
  <nav
    class="fixed bottom-0 left-0 right-0 z-50 grid grid-cols-4 bg-white border-t border-gray-200 text-xs text-gray-500 ml-[320px]"
  >
    <router-link
      to="/home"
      class="p-3 text-center hover:bg-gray-100 transition-colors duration-200 flex flex-col items-center"
      :class="{ 'text-blue-500 bg-blue-50': $route.path === '/' }"
    >
      <span class="block mb-1 text-lg">🏠</span>
      首页
    </router-link>

    <router-link
      to="/statistics"
      class="p-3 text-center hover:bg-gray-100 transition-colors duration-200 flex flex-col items-center"
      :class="{ 'text-blue-500 bg-blue-50': $route.path === '/statistics' }"
    >
      <span class="block mb-1 text-lg">📊</span>
      数据统计
    </router-link>

    <router-link
      to="/error-book"
      class="p-3 text-center hover:bg-gray-100 transition-colors duration-200 flex flex-col items-center"
      :class="{ 'text-blue-500 bg-blue-50': $route.path === '/error-book' }"
    >
      <span class="block mb-1 text-lg">📚</span>
      错题库
    </router-link>

    <router-link
      to="/review-plan"
      class="p-3 text-center hover:bg-gray-100 transition-colors duration-200 flex flex-col items-center"
      :class="{ 'text-blue-500 bg-blue-50': $route.path === '/review-plan' }"
    >
      <span class="block mb-1 text-lg">📅</span>
      复习计划
    </router-link>
  </nav>
</template>

<script lang="ts">
import { defineComponent } from "vue";

export default defineComponent({
  name: "PageTabber",
});
</script>
