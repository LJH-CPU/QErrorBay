<template>
  <section class="w-fill flex-none h-screen overflow-y-auto bg-white shadow-inner">
    <!-- 顶部：总数量 + 每页条数 -->
    <div
      class="sticky top-0 z-10 flex items-center justify-between bg-white/80 px-6 py-3 backdrop-blur"
    >
      <span class="text-sm text-gray-600">
        共 <strong>{{ total }}</strong> 条记录
      </span>
      <div class="flex items-center gap-2">
        <span class="text-sm text-gray-600">每页</span>
        <select
          v-model="pageSize"
          class="rounded border border-gray-300 px-2 py-1 text-sm focus:border-indigo-500 focus:outline-none"
        >
          <option :value="5">5</option>
          <option :value="10">10</option>
          <option :value="20">20</option>
        </select>
        <span class="text-sm text-gray-600">条</span>
      </div>
    </div>

    <!-- 原列表 -->
    <ul class="flex flex-col gap-6 px-6">
      <li
        v-for="item in pageList"
        :key="item.id"
        class="flex flex-none h-24 overflow-hidden rounded-xl bg-white shadow-md transition hover:shadow-lg"
      >
        <!-- 下面完全复用你原来的结构 -->
        <img
          v-if="item.img"
          :src="item.img"
          :alt="item.title"
          class="w-48 flex-none object-cover"
        />
        <div class="flex flex-none w-5/12">
          <div class="flex flex-col justify-between p-5 min-w-0">
            <div>
              <h3 class="text-xl font-semibold text-gray-900">{{ item.title }}</h3>
              <p class="mt-2 text-sm text-gray-600 truncate">{{ item.description }}</p>
            </div>
          </div>
        </div>
        <div class="ml-auto flex w-3/5 flex-row-reverse items-start gap-4 mt-6 mb-6">
          <div class="flex flex-none w-1/6">
            <slot name="footer" :item="item">
              <button
                @click="gotoErrorQuestion(item)"
                class="inline-flex items-center justify-center rounded-md bg-indigo-600 px-4 py-2 text-sm font-medium text-white shadow-sm transition hover:bg-indigo-700"
              >
                查看详情
              </button>
            </slot>
          </div>
          <div class="flex flex-none w-1/6 items-center justify-center">
            <span class="inline-flex items-center gap-1 whitespace-nowrap text-sm text-gray-500">
              <svg class="h-4 w-4 text-indigo-500" fill="currentColor" viewBox="0 0 20 20">
                <path
                  d="M16.707 5.293a1 1 0 010 1.414l-8 8a1 1 0 01-1.414 0l-4-4a1 1 0 011.414-1.414L8 12.586l7.293-7.293a1 1 0 011.414 0z"
                />
              </svg>
              完成 {{ item.finishCount ?? 0 }} 次
            </span>
          </div>
          <div v-if="item.tags?.length" class="flex flex-none flex-wrap gap-2 w-1/6">
            <span
              v-for="tag in item.tags"
              :key="tag"
              class="rounded-full bg-blue-100 px-4 py-1 text-xs font-medium text-blue-700"
            >
              {{ tag }}
            </span>
          </div>
        </div>
      </li>
    </ul>

    <!-- 底部页码 -->
    <nav class="flex items-center justify-center gap-1 px-6 py-4">
      <button
        :disabled="current === 1"
        @click="current--"
        class="rounded px-3 py-1 text-sm disabled:opacity-50 disabled:cursor-not-allowed hover:bg-gray-100"
      >
        上一页
      </button>

      <template v-for="p in pages" :key="p">
        <span v-if="p === '...'" class="px-2 text-sm text-gray-500">…</span>
        <button
          v-else
          @click="current = p"
          :class="[
            'rounded px-3 py-1 text-sm',
            p === current ? 'bg-indigo-600 text-white' : 'hover:bg-gray-100',
          ]"
        >
          {{ p }}
        </button>
      </template>

      <button
        :disabled="current === totalPage"
        @click="current++"
        class="rounded px-3 py-1 text-sm disabled:opacity-50 disabled:cursor-not-allowed hover:bg-gray-100"
      >
        下一页
      </button>
    </nav>
  </section>
</template>

<script setup lang="ts">
import { computed, ref, watch } from "vue";
import type { CardItem } from "@/types";
import { useRouter } from "vue-router";

const router = useRouter(); // 这一行必须存在，并且用于获取路由实例
const props = defineProps<{
  list: CardItem[];
}>();

// const emit = defineEmits<{ (e: "showDetail", item: CardItem): void }>();

/* 1. 分页状态 */
const pageSize = ref(10); // 每页条数
const current = ref(1); // 当前页

/* 2. 计算总量 */
const total = computed(() => props.list.length);

/* 3. 展示当前页数据 */
const pageList = computed(() => {
  const start = (current.value - 1) * pageSize.value;
  const end = start + pageSize.value;
  return props.list.slice(start, end);
});

/* 4. 总页数 + 页码生成器（带省略号） */
const totalPage = computed(() => Math.ceil(total.value / pageSize.value));

const pages = computed<(number | "...")[]>(() => {
  const total = totalPage.value;
  const cur = current.value;
  if (total <= 7) return Array.from({ length: total }, (_, i) => i + 1);
  if (cur <= 4) return [1, 2, 3, 4, 5, "...", total];
  if (cur >= total - 3) return [1, "...", total - 4, total - 3, total - 2, total - 1, total];
  return [1, "...", cur - 1, cur, cur + 1, "...", total];
});
``;

/* 5. 切换每页条数后回到第一页 */
watch(pageSize, () => (current.value = 1));

/* 6. 跳转到错题详情页 */
const gotoErrorQuestion = (item: CardItem) => {
  // ① 脱敏成 Plain Object  ② 再塞 state
  const plain = JSON.parse(JSON.stringify(item));
  router.push({
    name: "errorQuestion",
    params: { id: item.id },
    state: { errorDetail: plain },
  });
};
</script>
