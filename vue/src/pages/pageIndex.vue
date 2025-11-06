<template>
  <div class="h-screen flex flex-col bg-gray-50">
  <PageHead/>

    <!-- 中间占位 -->
    <main class="flex-1 p-4">
      <!-- 以后想放啥就放啥 -->

      <div class="flex h-screen bg-gray-50">
        <!-- 1. 左侧目录条 -->
        <!-- <DirectoryEntry /> -->
        <SideBarScroll/>


        <!-- 2. 右侧主内容区（先空着） -->
        <main class="flex-1 p-6">
          <div class="h-screen flex justify-center items-center">
            <SearchBox />
          </div>
        </main>
      </div>
    </main>

    <!-- 底部导航 -->
    <PageTabber/>
  </div>
</template>

<script setup lang="ts">
// 空脚本，后面再写逻辑
// import ErrorCard from "@/components/errorCard.vue";
import PageHead from "@/components/PageHead.vue";
import PageTabber from "@/components/pageTabber.vue";
import SearchBox from "@/components/SearchBox.vue";
import SideBarScroll from "@/components/SideBarScroll.vue";

</script>
