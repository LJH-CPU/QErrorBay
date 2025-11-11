<template>
  <!-- 整页横向 flex 布局 -->
  <div class="h-screen flex bg-gray-50">
    <!-- 功能区：固定宽 40 * 0.25 rem -->
    <DirectoryEntry class="w-40 flex-none" />

    <!-- 错题展示区：自动占满剩余宽度 -->
    <div class="flex-1 overflow-y-auto">
      <ErrorCard :list="mockList" />
    </div>
  </div>
</template>
<script setup lang="ts">
import DirectoryEntry from "@/components/DirectoryEntry.vue";
import ErrorCard from "@/components/errorCard.vue";
import type { CardItem } from "@/types";
const mockList: CardItem[] = [
  {
    id: 1,
    title: "我爱吃火鸡味锅巴",
    desc: "描述",
    img: "/images/1.jpg",
  },
  {
    id: 2,
    title: "明建超是个废物",
    desc: " Vue DevTools: Open http://localhost:5173/__devtools__123456789 ",
    tags: ["数学", "语文"],

    img: "/images/2.jpg",
  },
  {
    id: 3,
    title: "一道数学高质量题目",
    desc: "Vue DevTools: Open http://localhost:5173/__devtools__/ as a separate window, Vue DevTools: Open http://localhost:5173/__devtools__Vue DevTools: Open http://localhost:5173/__devtools__/ ",
    img: "/images/3.jpg",
  },
  {
    id: 4,
    title: "哲学",
    desc: "叽里咕噜不知道写什么？",
    img: "/images/4.jpg",
  },
  {
    id: 1,
    title: "题目一",
    desc: "描述",
    img: "/images/3.jpg",
  },
  {
    id: 1,
    title: "题目一",
    desc: "描述",
    img: "/images/2.jpg",
  },
  {
    id: 1,
    title: "题目一",
    desc: "描述",
    img: "/images/3.jpg",
  },
  {
    id: 1,
    title: "题目一",
    desc: "描述",
    img: "/images/4.jpg",
  },

  // ...
];
</script>
