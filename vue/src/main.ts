import { createApp } from "vue";
import App from "./App.vue";
import "./index.css";
// 导入路由配置
import router from "./router";

import ElementPlus from "element-plus";
import zhCn from "element-plus/es/locale/lang/zh-cn";
import * as echarts from "echarts";

const app = createApp(App);

// 使用路由
app.use(router);
//配置组件为中文
app.use(ElementPlus, {
  locale: zhCn,
});
app.mount("#app");
app.provide("$echarts", echarts);
app.use(ElementPlus, { size: "small", zIndex: 3000 });
