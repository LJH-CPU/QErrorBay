<template>
  <div class="h-screen flex flex-row bg-gray-50">
    <!-- 功能区 -->
    <DirectoryEntry />
    <!-- 错题展示区 -->
    <ErrorCard :list="mockList" />
  </div>
</template>

<script setup lang="ts">
import DirectoryEntry from "@/components/DirectoryEntry.vue";
import ErrorCard from "@/components/errorCard.vue";
import type { CardItem } from "@/types";
const mockList: CardItem[] = [
  {
    id: 1,
    title: "题目一",
    desc: "描述",
    img: "@/images/1.jpg",
  },
  // ...
];
</script>
