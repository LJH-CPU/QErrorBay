<!-- 错题库功能区的界面 -->
<template>
  <div >
    <aside class=" w-40 h-screen bg-gray-100 flex flex-col items-center py-4 space-y-4 shadow">
      <!-- 单个图标按钮 -->
      <h1 class="text-lg font-semibold">功能区域</h1>
      <button
        v-for="(item, idx) in menuList"
        :key="idx"
        class="w-full h-12 rounded-lg hover:bg-white hover:shadow flex items-center px-4 text-gray-600 hover:text-blue-600 transition"
        :class="{ 'bg-white shadow text-blue-600': active === idx }"
        @click="active = idx"
      >
        <span class="text-xl mb-1">{{ item.icon }}</span>
        <span class="text-sm">{{ item.label }}</span>
      </button>
    </aside>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
const active = ref(0); // 默认高亮第一

const menuList = ref([
  { icon: "💬", label: "拍照上传" },
  { icon: "📄", label: "文档上传" },
  { icon: "🔍", label: "搜索上传" },
  { icon: "📚", label: "导出pdf" },
]);
</script>
