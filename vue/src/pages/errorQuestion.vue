<template>
  <div class="min-h-screen bg-gradient-to-br from-blue-50 via-white to-blue-50 p-4">
    <div class="max-w-4xl mx-auto space-y-6">
      <!-- 主卡片 -->
      <div class="bg-white rounded-2xl shadow-xl border border-blue-100 overflow-hidden">
        <!-- 标题 -->
        <div class="bg-gradient-to-r from-blue-600 to-blue-700 text-white p-6">
          <h1 class="text-2xl font-bold">{{ errorDetail?.title || "错题详情" }}</h1>
          <p class="text-blue-100 mt-1">Question Details</p>
        </div>

        <!-- 图片展示 -->
        <div class="p-6">
          <div class="bg-blue-50 rounded-xl p-4 mb-6">
            <h3 class="text-lg font-semibold text-blue-800 mb-3 flex items-center">
              <el-icon class="mr-2"><Picture /></el-icon>题目图片
            </h3>
            <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div v-if="errorDetail?.img" class="relative group">
                <img
                  :src="errorDetail.img"
                  alt="题目图片"
                  class="w-full h-48 object-cover rounded-lg shadow-md transition-transform group-hover:scale-105"
                />
                <div
                  class="absolute inset-0 bg-blue-600 bg-opacity-0 group-hover:bg-opacity-10 transition-all rounded-lg"
                ></div>
              </div>
              <div v-if="errorDetail?.solutionImage" class="relative group">
                <img
                  :src="errorDetail.solutionImage"
                  alt="解析图片"
                  class="w-full h-48 object-cover rounded-lg shadow-md transition-transform group-hover:scale-105"
                />
                <div
                  class="absolute inset-0 bg-blue-600 bg-opacity-0 group-hover:bg-opacity-10 transition-all rounded-lg"
                ></div>
              </div>
            </div>
          </div>

          <!-- 文本展示 -->
          <div class="bg-white border-2 border-blue-100 rounded-xl p-6 mb-6">
            <h3 class="text-lg font-semibold text-blue-800 mb-3 flex items-center">
              <el-icon class="mr-2"><Document /></el-icon>题目内容
            </h3>
            <p class="text-gray-700 leading-relaxed text-lg">{{ errorDetail?.description }}</p>
          </div>

          <!-- 标准答案 -->
          <div class="bg-gradient-to-r from-blue-50 to-blue-100 rounded-xl p-6 mb-6">
            <h3 class="text-lg font-semibold text-blue-800 mb-4 flex items-center">
              <el-icon class="mr-2"><Edit /></el-icon>标准答案
            </h3>
            <div class="bg-white rounded-lg p-4 shadow-inner">
              <p class="font-medium text-blue-900">{{ errorDetail?.answer }}</p>
            </div>
          </div>

          <!-- 草稿区域 -->
          <div class="bg-white border-2 border-dashed border-blue-300 rounded-xl p-6">
            <h3 class="text-lg font-semibold text-blue-800 mb-4 flex items-center">
              <el-icon class="mr-2"><EditPen /></el-icon>草稿区域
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

      <!-- 基础信息 -->
      <div class="bg-white rounded-2xl shadow-lg border border-blue-100 p-6">
        <h3 class="text-lg font-semibold text-blue-800 mb-4 flex items-center">
          <el-icon class="mr-2"><InfoFilled /></el-icon>基础信息
        </h3>
        <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
          <div class="bg-blue-50 rounded-lg p-4">
            <div class="text-sm text-blue-600 mb-1">标签</div>
            <div class="flex flex-wrap gap-2">
              <el-tag
                v-for="tag in errorDetail?.tags"
                :key="tag"
                type="primary"
                class="bg-blue-100 text-blue-800 border-blue-200"
              >
                {{ tag }}
              </el-tag>
            </div>
          </div>
          <div class="bg-blue-50 rounded-lg p-4">
            <div class="text-sm text-blue-600 mb-1">完成次数</div>
            <div class="text-2xl font-bold text-blue-800">{{ errorDetail?.finishCount ?? 0 }}</div>
          </div>
          <div class="bg-blue-50 rounded-lg p-4">
            <div class="text-sm text-blue-600 mb-1">添加时间</div>
            <div class="text-sm text-blue-800 font-medium">{{ errorDetail?.createdAt ?? "" }}</div>
          </div>
          <div class="bg-blue-50 rounded-lg p-4">
            <div class="text-sm text-blue-600 mb-1">上次完成</div>
            <div class="text-sm text-blue-800 font-medium">
              {{ errorDetail?.lastCompletedAt ?? "" }}
            </div>
          </div>
        </div>
      </div>

      <!-- AI 助手 -->
      <div class="bg-gradient-to-r from-blue-600 to-blue-700 rounded-2xl shadow-lg p-6 text-white">
        <div class="flex items-center mb-4">
          <el-icon class="text-2xl mr-3"><ChatLineRound /></el-icon>
          <h3 class="text-lg font-semibold">AI 助手</h3>
        </div>
        <p class="text-blue-100 mb-4">对这道题目有疑问？让我来帮助你理解解题思路和方法。</p>
        <div class="flex gap-3">
          <el-input v-model="aiQuestion" placeholder="输入你的问题..." class="flex-1" size="large">
            <template #prefix
              ><el-icon><QuestionFilled /></el-icon
            ></template>
          </el-input>
          <el-button
            type="primary"
            size="large"
            class="bg-white text-blue-600 border-white hover:bg-blue-50"
            @click="askAI"
            >询问 AI</el-button
          >
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from "vue";
import { useRoute } from "vue-router";
import { getErrorDetail } from "@/api/errorBook";
import type { CardItem } from "@/types";
import {
  Picture,
  Document,
  Edit,
  EditPen,
  InfoFilled,
  ChatLineRound,
  QuestionFilled,
} from "@element-plus/icons-vue";

/* ------- 路由 ------- */
const route = useRoute();

/* ------- 数据 ------- */
// 优先拿列表页带过来的整条数据
const errorDetail = ref<CardItem | null>((history.state.errorDetail as CardItem) ?? null);
const loading = ref(!errorDetail.value); // 没拿到就显示骨架

const draftContent = ref("");
const aiQuestion = ref("");

/* ------- 生命周期 ------- */
onMounted(async () => {
  // 刷新后 state 会消失，这里兜底再请求
  if (!errorDetail.value) {
    try {
      errorDetail.value = await getErrorDetail(Number(route.params.id));
    } catch (e) {
      console.error("获取错题详情失败:", e);
    }
  }
  loading.value = false;
});

/* ------- AI ------- */
const askAI = () => {
  if (aiQuestion.value.trim()) {
    console.log("询问 AI:", aiQuestion.value);
    aiQuestion.value = "";
  }
};
</script>
