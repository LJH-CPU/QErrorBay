<!-- InfoCard.vue -->
<template>
  <!-- 长方形卡片 -->
  <div
    class="w-full max-w-2xl mx-auto bg-white dark:bg-gray-800 rounded-xl shadow hover:shadow-lg transition cursor-pointer"
    @click="showDetail = true"
  >
    <div class="flex gap-4 p-4">
      <!-- 图片 -->
      <img
        :src="info.image"
        alt="cover"
        class="w-32 h-24 object-cover rounded-lg flex-shrink-0"
      />

      <div class="flex-1 flex flex-col justify-between">
        <!-- 简介 -->
        <p class="text-sm text-gray-700 dark:text-gray-200 line-clamp-2">
          {{ info.brief }}
        </p>

        <!-- 底部元信息 -->
        <div class="flex items-center justify-between mt-2 text-xs text-gray-500 dark:text-gray-400">
          <span>知识点：{{ info.knowledge }}</span>
          <span>次数：{{ info.count }}</span>
        </div>
      </div>
    </div>
  </div>

  <!-- 详情弹窗（用 ElementPlus 举例，可替换） -->
  <el-dialog
    v-model="showDetail"
    title="详细信息"
    width="600px"
    top="5vh"
    :lock-scroll="false"
  >
    <div class="space-y-4">
      <img :src="info.image" alt="cover" class="w-full h-48 object-cover rounded" />
      <div>
        <h3 class="font-semibold mb-1 text-gray-800 dark:text-gray-100">简介</h3>
        <p class="text-sm text-gray-600 dark:text-gray-300">{{ info.brief }}</p>
      </div>
      <div>
        <h3 class="font-semibold mb-1 text-gray-800 dark:text-gray-100">知识点</h3>
        <p class="text-sm text-gray-600 dark:text-gray-300">{{ info.knowledge }}</p>
      </div>
      <div>
        <h3 class="font-semibold mb-1 text-gray-800 dark:text-gray-100">次数</h3>
        <p class="text-sm text-gray-600 dark:text-gray-300">{{ info.count }}</p>
      </div>
    </div>

    <template #footer>
      <span class="dialog-footer">
        <el-button @click="showDetail = false">关闭</el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import type { PropType } from 'vue'

export interface InfoData {
  image: string
  brief: string
  knowledge: string
  count: number | string
}

defineProps({
  info: {
    type: Object as PropType<InfoData>,
    required: true
  }
})

const showDetail = ref(false)
</script>

<style scoped>
/* 控制简介两行溢出显示省略号 */
.line-clamp-2 {
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2;
  overflow: hidden;
}
</style>
