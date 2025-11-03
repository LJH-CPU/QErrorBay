<template>
  <div>
    <aside class="w-60 bg-gray-100 flex flex-col items-center py-4 space-y-4 shadow">
      <!-- 单个图标按钮 -->
      <button
        v-for="(item, idx) in menuList"
        :key="idx"
        class="w-12 h-12 rounded-lg hover:bg-white hover:shadow flex flex-col items-center justify-center text-gray-600 hover:text-blue-600 transition"
        :class="{ 'bg-white shadow text-blue-600': active === idx }"
        @click="active = idx"
      >
        <span class="text-xl mb-1">{{ item.icon }}</span>
        <span class="text-xs">{{ item.label }}</span>
      </button>
    </aside>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
const active = ref(0); // 默认高亮第一项

const menuList = ref([
  { icon: "💬", label: "会话" },
  { icon: "📄", label: "PPT" },
  { icon: "🔍", label: "学术" },
  { icon: "📚", label: "历史" },
  { icon: "🎯", label: "推荐" },
  { icon: "📱", label: "应用" },
  { icon: "📊", label: "数据" },
  { icon: "💡", label: "灵感" },
  { icon: "📄", label: "PPT" },
  { icon: "🔍", label: "学术" },
  { icon: "📚", label: "历史" },
  { icon: "🎯", label: "推荐" },
  { icon: "📱", label: "应用" },
  { icon: "📊", label: "数据" },
  { icon: "💡", label: "灵感" },
  { icon: "📊", label: "数据" },
  { icon: "💡", label: "灵感" },
  { icon: "📊", label: "数据" },
  { icon: "💡", label: "灵感" },
  { icon: "📊", label: "数据" },
  { icon: "💡", label: "灵感" }
]);
</script>
