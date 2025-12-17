import { createRouter, createWebHistory } from "vue-router";
import type { RouteRecordRaw } from "vue-router";

// 导入你的页面组件
const PageLogin = () => import("@/pages/pageLogin.vue");
const PageIndex = () => import("@/pages/pageIndex.vue");
const ErrorBook = () => import("@/pages/errorBook.vue");
const Statistics = () => import("@/pages/errorStatistics.vue");
const ReviewPlan = () => import("@/pages/reviewPlan.vue");
const ErrorQuestion= () => import("@/pages/errorQuestion.vue");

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
  {
    path: '/errorBook/:id(\\d+)', // 使用正则表达式确保 id 是数字
    name: 'errorQuestion', // 保持路由名称一致
    component: ErrorQuestion,
    props: (route) => ({
      id: Number(route.params.id) // 将 id 转换为数字类型
    }
    )
  }

];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

// 只要用户没登录（浏览器里没 token），就强制他先去登录页；登录了才放行

// 注册一个全局前置钩子——每次跳页面前都会先跑这个函数。

// router.beforeEach((to, from, next) => {

//   console.log('[guard] to:', to.path);
  
//   const token = localStorage.getItem("token"); //提取token

//   console.log('[guard] token:' , token);
//   if (to.path !== "/" && !token)
//     return next("/");
//     next();
// });

export default router;
