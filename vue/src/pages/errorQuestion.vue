<template>
  <div class="min-h-screen bg-gradient-to-br from-blue-50 via-white to-blue-50 p-4">
    <div class="max-w-4xl mx-auto space-y-6">
      <!-- 主卡片 -->
      <div class="bg-white rounded-2xl shadow-xl border border-blue-100 overflow-hidden">
        <!-- 标题 -->
        <div class="bg-gradient-to-r from-blue-600 to-blue-700 text-white p-6">
          <h1 class="text-2xl font-bold">错题详情</h1>
          <p class="text-blue-100 mt-1">Question Details</p>
        </div>

        <!-- 图片展示 -->
        <div class="p-6">
          <div class="bg-blue-50 rounded-xl p-4 mb-6">
            <h3 class="text-lg font-semibold text-blue-800 mb-3 flex items-center">
              <el-icon class="mr-2"><Picture /></el-icon>
              题目图片
            </h3>
            <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div class="relative group">
                <img 
                  src="https://via.placeholder.com/400x300/3B82F6/FFFFFF?text=Question+Image" 
                  alt="题目图片"
                  class="w-full h-48 object-cover rounded-lg shadow-md transition-transform group-hover:scale-105"
                />
                <div class="absolute inset-0 bg-blue-600 bg-opacity-0 group-hover:bg-opacity-10 transition-all rounded-lg"></div>
              </div>
              <div class="relative group">
                <img 
                  src="https://via.placeholder.com/400x300/60A5FA/FFFFFF?text=Solution+Image" 
                  alt="解析图片"
                  class="w-full h-48 object-cover rounded-lg shadow-md transition-transform group-hover:scale-105"
                />
                <div class="absolute inset-0 bg-blue-600 bg-opacity-0 group-hover:bg-opacity-10 transition-all rounded-lg"></div>
              </div>
            </div>
          </div>

          <!-- 文本展示 -->
          <div class="bg-white border-2 border-blue-100 rounded-xl p-6 mb-6">
            <h3 class="text-lg font-semibold text-blue-800 mb-3 flex items-center">
              <el-icon class="mr-2"><Document /></el-icon>
              题目内容
            </h3>
            <p class="text-gray-700 leading-relaxed text-lg">
              已知函数 f(x) = x² - 4x + 3，求该函数在区间 [1, 4] 上的最大值和最小值，
              并指出取得最值时的 x 值。
            </p>
          </div>

          <!-- 答案展示框 -->
          <div class="bg-gradient-to-r from-blue-50 to-blue-100 rounded-xl p-6 mb-6">
            <h3 class="text-lg font-semibold text-blue-800 mb-4 flex items-center">
              <el-icon class="mr-2"><Edit /></el-icon>
              标准答案
            </h3>
            <div class="bg-white rounded-lg p-4 shadow-inner">
              <div class="space-y-3">
                <div class="flex items-start">
                  <span class="inline-block w-6 h-6 bg-blue-600 text-white rounded-full text-sm flex items-center justify-center mr-3 mt-0.5">1</span>
                  <div>
                    <p class="font-medium text-blue-900">最大值：f(4) = 3</p>
                    <p class="text-sm text-blue-600 mt-1">当 x = 4 时取得最大值</p>
                  </div>
                </div>
                <div class="flex items-start">
                  <span class="inline-block w-6 h-6 bg-blue-600 text-white rounded-full text-sm flex items-center justify-center mr-3 mt-0.5">2</span>
                  <div>
                    <p class="font-medium text-blue-900">最小值：f(2) = -1</p>
                    <p class="text-sm text-blue-600 mt-1">当 x = 2 时取得最小值</p>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- 草稿框 -->
          <div class="bg-white border-2 border-dashed border-blue-300 rounded-xl p-6">
            <h3 class="text-lg font-semibold text-blue-800 mb-4 flex items-center">
              <el-icon class="mr-2"><EditPen /></el-icon>
              草稿区域
            </h3>
            <div class="min-h-[200px] bg-blue-50 rounded-lg p-4">
              <textarea 
                v-model="draftContent"
                placeholder="在这里写下你的解题思路..."
                class="w-full h-48 bg-transparent border-none outline-none resize-none text-gray-700 placeholder-blue-400"
              ></textarea>
            </div>
          </div>
        </div>
      </div>

      <!-- 基础信息展示框 -->
      <div class="bg-white rounded-2xl shadow-lg border border-blue-100 p-6">
        <h3 class="text-lg font-semibold text-blue-800 mb-4 flex items-center">
          <el-icon class="mr-2"><InfoFilled /></el-icon>
          基础信息
        </h3>
        <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
          <div class="bg-blue-50 rounded-lg p-4">
            <div class="text-sm text-blue-600 mb-1">标签</div>
            <div class="flex flex-wrap gap-2">
              <el-tag type="primary" class="bg-blue-600 text-white border-blue-600">二次函数</el-tag>
              <el-tag type="primary" class="bg-blue-100 text-blue-800 border-blue-200">最值问题</el-tag>
            </div>
          </div>
          <div class="bg-blue-50 rounded-lg p-4">
            <div class="text-sm text-blue-600 mb-1">完成次数</div>
            <div class="text-2xl font-bold text-blue-800">3</div>
          </div>
          <div class="bg-blue-50 rounded-lg p-4">
            <div class="text-sm text-blue-600 mb-1">添加时间</div>
            <div class="text-sm text-blue-800 font-medium">2024-01-15</div>
          </div>
          <div class="bg-blue-50 rounded-lg p-4">
            <div class="text-sm text-blue-600 mb-1">上次完成</div>
            <div class="text-sm text-blue-800 font-medium">2024-01-20</div>
          </div>
        </div>
      </div>

      <!-- AI 提示框 -->
      <div class="bg-gradient-to-r from-blue-600 to-blue-700 rounded-2xl shadow-lg p-6 text-white">
        <div class="flex items-center mb-4">
          <el-icon class="text-2xl mr-3"><ChatLineRound /></el-icon>
          <h3 class="text-lg font-semibold">AI 助手</h3>
        </div>
        <p class="text-blue-100 mb-4">
          对这道题目有疑问？让我来帮助你理解解题思路和方法。
        </p>
        <div class="flex gap-3">
          <el-input
            v-model="aiQuestion"
            placeholder="输入你的问题..."
            class="flex-1"
            size="large"
          >
            <template #prefix>
              <el-icon><QuestionFilled /></el-icon>
            </template>
          </el-input>
          <el-button 
            type="primary" 
            size="large"
            class="bg-white text-blue-600 border-white hover:bg-blue-50"
            @click="askAI"
          >
            询问 AI
          </el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import {
  Picture,
  Document,
  Edit,
  EditPen,
  InfoFilled,
  ChatLineRound,
  QuestionFilled
} from '@element-plus/icons-vue'

const draftContent = ref('')
const aiQuestion = ref('')

const askAI = () => {
  if (aiQuestion.value.trim()) {
    // 这里可以添加调用 AI API 的逻辑
    console.log('询问 AI:', aiQuestion.value)
    // 清空输入框
    aiQuestion.value = ''
  }
}
</script>

<style scoped>
/* 自定义 Element Plus 样式 */
:deep(.el-tag) {
  border-radius: 9999px;
}

:deep(.el-input__wrapper) {
  background: rgba(255, 255, 255, 0.9);
  border: none;
  border-radius: 12px;
}

:deep(.el-input__wrapper:hover) {
  background: white;
}

:deep(.el-button) {
  border-radius: 12px;
  font-weight: 600;
}

/* 滚动条样式 */
textarea::-webkit-scrollbar {
  width: 6px;
}

textarea::-webkit-scrollbar-track {
  background: #f1f5f9;
  border-radius: 3px;
}

textarea::-webkit-scrollbar-thumb {
  background: #3b82f6;
  border-radius: 3px;
}

textarea::-webkit-scrollbar-thumb:hover {
  background: #2563eb;
}
</style>