<template>
  <section class="w-screen flex-none h-screen overflow-y-auto bg-white shadow-inner">
    <!-- 纵向列表 -->
    <ul class="flex flex-col gap-6">
      <li
        v-for="item in list"
        :key="item.id"
        class="flex flex-none h-40 overflow-hidden rounded-xl bg-white shadow-md transition hover:shadow-lg"
      >
        <!-- 图片（固定宽，高自适应） -->
        <img
          v-if="item.img"
          :src="item.img"
          :alt="item.title"
          class="w-48 flex-none object-cover"
        />

        <!-- 内容区 -->
        <div class="flex flex-none flex-col justify-between p-5">
          <div>
            <h3 class="text-xl font-semibold text-gray-900">
              {{ item.title }}
            </h3>
            <p class="mt-2 text-sm text-gray-600">
              {{ item.desc }}
            </p>
          </div>
        </div>

        <!-- 标签 -->
        <div v-if="item.tags?.length" class="mt-3 flex flex-none flex-wrap gap-2">
          <span
            v-for="tag in item.tags"
            :key="tag"
            class="rounded-full bg-blue-100 px-2 py-1 text-xs font-medium text-blue-700"
          >
            {{ tag }}
          </span>
        </div>

        <!-- 底部插槽 / 链接 -->
        <div class="mt-4">
          <slot name="footer" :item="item">
            <!-- 去掉 v-if，按钮常驻 -->
            <a
              :href="item.link || 'javascript:;'"
              @click="item.link || $emit('showDetail', item)"
              class="inline-flex items-center justify-center rounded-md bg-indigo-600 px-4 py-2 text-sm font-medium text-white shadow-sm transition hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-indigo-500"
            >
              查看详情
            </a>
          </slot>
        </div>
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
