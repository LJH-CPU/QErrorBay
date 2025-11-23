import { createRouter, createWebHistory } from "vue-router";
import type { RouteRecordRaw } from "vue-router";

// 导入你的页面组件
const PageLogin = () => import("@/pages/pageLogin.vue");
const PageIndex = () => import("@/pages/pageIndex.vue");
const ErrorBook = () => import("@/pages/errorBook.vue");
const Statistics = () => import("@/pages/errorStatistics.vue");
const ReviewPlan = () => import("@/pages/reviewPlan.vue");

const routes: RouteRecordRaw[] = [
  {
    path: "/",
    name: "login",
    component: PageLogin,
  },
  {
    path: "/home",
    name: "Home",
    component: PageIndex,
  },
  {
    path: "/statistics",
    name: "Statistics",
    component: Statistics,
  },
  {
    path: "/error-book",
    name: "ErrorBook",
    component: ErrorBook,
  },
  {
    path: "/review-plan",
    name: "ReviewPlan",
    component: ReviewPlan,
  },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

export default router;
