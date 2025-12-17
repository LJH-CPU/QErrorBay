<template>
  <div class="h-screen flex flex-col bg-gray-50">
    <!-- 顶部导航 -->
    <PageHead />
    <!-- 主内容区域(给底部预留了16px的空间，解决了tabber挡住这个一些主体界面的bug，顺手因为加了overflow，把Pageehead的位置给固定了)-->
    <main class="flex-1 overflow-auto pb-16">
      <router-view />
    </main>

    <!-- 底部导航 -->
    <PageTabber />
  </div>
</template>

<script lang="ts">
import { defineComponent } from "vue";
import PageTabber from "./components/pageTabber.vue";
// App.vue
import PageHead from "./components/PageHead.vue";


export default defineComponent({
  name: "App",
  components: {
    PageTabber,
    PageHead,
  },
});
</script>
