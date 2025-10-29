<template>
  <router-view />
</template>

<script>
export default {
  onLaunch() { console.log('App Launch') },
  onShow()  { console.log('App Show') },
  onHide()  { console.log('App Hide') },
}
</script>

<style>
/* Tailwind 入口 */
@tailwind base;
@tailwind components;
@tailwind utilities;

/* 测试：整屏背景变绿 */
@layer base {
  page {
    @apply bg-green-400;
  }
}
</style>