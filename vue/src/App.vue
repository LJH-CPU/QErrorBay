<template>
  <div class="h-screen flex flex-col bg-gray-50">
    <!-- 顶部导航 -->
     <PageHead/>
    <!-- 主内容区域 -->
    <main class="min-h-screen pb-16">
      <router-view />
    </main>

    <!-- 底部导航 -->
    <PageTabber />
  </div>
</template>

<script lang="ts">
import { defineComponent } from "vue";
import PageTabber from "./components/pageTabber.vue";
import PageHead from "./components/pageHead.vue";

export default defineComponent({
  name: "App",
  components: {
    PageTabber,PageHead
  },
});
</script>
