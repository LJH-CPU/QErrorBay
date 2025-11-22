<script setup lang="ts">
import axios from 'axios'
import { ref } from 'vue'

const msg = ref('')          // 用来显示后端返回
async function loadData() {
  const res = await axios.get('/api/hello')
  msg.value = res.data.message
}
</script>

<template>
  <button @click="loadData">点我请求后端</button>
  <p>{{ msg }}</p>
</template>