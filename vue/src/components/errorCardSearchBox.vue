<template>
  <div class="relative flex w-full items-center gap-2 px-4">
    <!-- 输入框 -->
    <div class="relative flex-1">
      <input
        v-model="keyword"
        @input="onInput"
        type="text"
        placeholder="搜索名称 / 描述"
        class="w-full rounded-lg border border-slate-200 bg-slate-50 py-2 pl-10 pr-4 text-sm placeholder-slate-400 transition focus:border-indigo-500 focus:outline-none focus:ring-2 focus:ring-indigo-200"
      />
      <!-- 图标 -->
      <svg
        class="absolute left-3 top-1/2 h-4 w-4 -translate-y-1/2 text-slate-400"
        fill="none"
        stroke="currentColor"
        viewBox="0 0 24 24"
      >
        <path
          stroke-linecap="round"
          stroke-linejoin="round"
          stroke-width="2"
          d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"
        />
      </svg>

      <!-- 下拉候选列表 -->
      <transition
        enter-from-class="scale-95 opacity-0"
        enter-active-class="transition"
        leave-to-class="scale-95 opacity-0"
        leave-active-class="transition"
      >
        <ul
          v-if="showList && result.length"
          class="absolute top-full z-10 mt-1 max-h-60 w-full overflow-auto rounded-lg border border-slate-200 bg-white py-2 shadow-lg"
        >
          <li
            v-for="(r, i) in result"
            :key="i"
            @click="choose(r)"
            class="cursor-pointer px-4 py-2 text-sm hover:bg-indigo-50"
          >
            <span v-html="highlight(r.label)"></span>
          </li>
        </ul>
      </transition>

    </div>

    <!-- 筛选按钮 -->
    <button
      @click="openFilter"
      class="flex-none rounded-lg border border-slate-200 bg-white px-3 py-2 text-sm text-slate-700 hover:bg-slate-50"
    >
      筛选
    </button>

    <!-- 抽屉面板 -->
    <teleport to="body">
      <transition
        enter-from-class="translate-x-full"
        enter-active-class="transition"
        leave-to-class="translate-x-full"
        leave-active-class="transition"
      >
        <div v-if="filterOpen" class="fixed inset-0 z-20 flex justify-end">
          <!-- 遮罩 -->
          <div @click="filterOpen = false" class="absolute inset-0 bg-black/30" />
          <!-- 面板 -->
          <div class="relative h-full w-80 bg-white p-6 shadow-xl">
            <div class="mb-4 flex items-center justify-between">
              <h3 class="font-semibold">筛选条件</h3>
              <button @click="filterOpen = false" class="text-slate-400 hover:text-slate-600">
                <svg class="h-5 w-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path
                    stroke-linecap="round"
                    stroke-linejoin="round"
                    stroke-width="2"
                    d="M6 18L18 6M6 6l12 12"
                  />
                </svg>
              </button>
            </div>
            <div class="space-y-4 text-sm">
              <!-- 这里随便放你的筛选字段 -->
              <div>
                <label class="block mb-1 text-slate-600">分类</label>
                <select
                  v-model="filter.category"
                  class="w-full rounded border border-slate-200 px-3 py-2"
                >
                  <option value="">全部</option>
                  <option>分类A</option>
                  <option>分类B</option>
                </select>
              </div>
              <div>
                <label class="block mb-1 text-slate-600">状态</label>
                <select
                  v-model="filter.status"
                  class="w-full rounded border border-slate-200 px-3 py-2"
                >
                  <option value="">全部</option>
                  <option>启用</option>
                  <option>禁用</option>
                </select>
              </div>
              <div class="pt-2">
                <button
                  @click="confirmFilter"
                  class="w-full rounded-lg bg-indigo-600 py-2 text-white hover:bg-indigo-500"
                >
                  确定
                </button>
              </div>
            </div>
          </div>
        </div>
      </transition>
    </teleport>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, nextTick } from "vue";

/* 1. 搜索逻辑 -------------------------------------------------- */
const keyword = ref("");
const result = ref<{ label: string; value: any }[]>([]);
const showList = ref(false);
let timer: number | null = null;

// 模拟数据，实际可换成接口
const allList = Array.from({ length: 30 }, (_, i) => ({
  label: `选项-${i + 1} 描述文字`,
  value: i + 1,
}));

function onInput() {
  if (timer) clearTimeout(timer);
  timer = window.setTimeout(() => {
    const kw = keyword.value.trim();
    if (!kw) {
      result.value = [];
      showList.value = false;
      return;
    }
    result.value = allList
      .filter((item) => item.label.toLowerCase().includes(kw.toLowerCase()))
      .slice(0, 10)
      .map((item) => ({ ...item }));
    showList.value = true;
  }, 200);
}
function choose(item: { label: string; value: any }) {
  keyword.value = item.label;
  showList.value = false;
  // 向父级抛事件
  emit("search", item);
}
function highlight(text: string) {
  return text.replace(
    new RegExp(`(${keyword.value})`, "gi"),
    '<span class="text-indigo-600 font-semibold">$1</span>'
  );
}

/* 2. 筛选逻辑 -------------------------------------------------- */
const filterOpen = ref(false);
const filter = reactive({ category: "", status: "" });
function openFilter() {
  filterOpen.value = true;
}
function confirmFilter() {
  emit("filter", { ...filter });
  filterOpen.value = false;
}

/* 3. 向父组件暴露事件 ------------------------------------------ */
const emit = defineEmits<{
  (e: "search", item: { label: string; value: any }): void;
  (e: "filter", val: { category: string; status: string }): void;
}>();

// 点击外部关闭下拉
nextTick(() => {
  document.addEventListener("click", (e: Event) => {
    const el = (e.target as HTMLElement).closest(".relative");
    if (!el) showList.value = false;
  });
});
</script>
