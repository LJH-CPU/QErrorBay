<template>
  <!-- 整页横向 flex 布局 -->
  <div class="h-screen flex bg-gray-50">
    <!-- 功能区：固定宽 40 * 0.25 rem -->
    <DirectoryEntry class="w-40 flex-none" />

    <!-- 错题展示区：自动占满剩余宽度 -->
    <div class="flex-1 overflow-y-auto">
      <ErrorCardHead />
      <ErrorCard :list="errorlist" />
    </div>
  </div>
</template>

<script setup lang="ts">
import DirectoryEntry from "@/components/DirectoryEntry.vue";
import ErrorCard from "@/components/errorCard.vue";
import ErrorCardHead from "@/components/errorCardHead.vue";
import type { CardItem } from "@/types";
import { onMounted, ref } from "vue";
import { getErrorPage } from "@/api/errorBook";

const errorlist = ref<CardItem[]>([]);

onMounted(async () => {
  errorlist.value = await getErrorPage();
  console.log('errorlist data:', errorlist.value);
});
</script>
