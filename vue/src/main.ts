import { createApp } from "vue";
import App from "./App.vue";
import "./index.css";

// 导入路由配置
import router from "./router";

const app = createApp(App);

// 使用路由
app.use(router);

app.mount("#app");
