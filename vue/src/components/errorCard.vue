<template>
  <section class="w-fill flex-none h-screen overflow-y-auto bg-white shadow-inner">
    <!-- 纵向列表 -->
    <ul class="flex flex-col gap-6">
      <li
        v-for="item in list"
        :key="item.id"
        class="flex flex-none h-24 overflow-hidden rounded-xl bg-white shadow-md transition hover:shadow-lg"
      >
        <!-- 图片（固定宽，高自适应） -->
        <img
          v-if="item.img"
          :src="item.img"
          :alt="item.title"
          class="w-48 flex-none object-cover"
        />

        <!-- 内容区 -->
        <div class="flex flex-col justify-between p-5 min-w-0">
          <div>
            <h3 class="text-xl font-semibold text-gray-900">
              {{ item.title }}
            </h3>
            <p class="mt-2 text-sm text-gray-600 truncate">
              {{ item.desc }}
            </p>
          </div>
        </div>

        <!-- 标签 + 按钮：整体靠右，从右往左排 -->
        <div class="ml-auto flex w-3/5 flex-row-reverse items-start gap-4 mt-6 mb-6">
          <!-- 查看详情 -->
          <slot name="footer" :item="item">
            <a
              :href="item.link || 'javascript:;'"
              @click="item.link || $emit('showDetail', item)"
              class="inline-flex items-center justify-center rounded-md bg-indigo-600 px-4 py-2 text-sm font-medium text-white shadow-sm transition hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-indigo-500"
            >
              查看详情
            </a>
          </slot>
          <!-- 标签 -->
          <div v-if="item.tags?.length" class="flex flex-wrap gap-2">
            <span
              v-for="tag in item.tags"
              :key="tag"
              class="rounded-full bg-blue-100 px-4 py-1 text-xs font-medium text-blue-700"
            >
              {{ tag }}
            </span>
          </div>
        </div>
        <!--
        <div class="flex justify-items-end">

          <div v-if="item.tags?.length" class="mt-6 mb-8 flex flex-none flex-wrap gap-2">
            <span
              v-for="tag in item.tags"
              :key="tag"
              class="rounded-full bg-blue-100 px-4 py-1 text-xs font-medium text-blue-700"
            >
              {{ tag }}
            </span>
          </div>


          <div class="grid justify-items-end mt-6 mb-6">
            <slot name="footer" :item="item">
              <a
                :href="item.link || 'javascript:;'"
                @click="item.link || $emit('showDetail', item)"
                class="inline-flex items-center justify-center rounded-md bg-indigo-600 px-4 py-2 text-sm font-medium text-white shadow-sm transition hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-indigo-500"
              >
                查看详情
              </a>
            </slot>
          </div>
        </div>
         -->
      </li>
    </ul>
  </section>
</template>
<script setup lang="ts">
import type { CardItem } from "@/types";

defineProps<{
  list: CardItem[];
}>();
</script>
