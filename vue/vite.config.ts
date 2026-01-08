// 导入依赖
import { fileURLToPath, URL } from "node:url"; //Node.js 提供的工具，用于将 import.meta.url 转换为文件系统路径。

import { defineConfig } from "vite"; //Vite 提供的函数，用于类型提示和配置验证。
import vue from "@vitejs/plugin-vue"; //	Vite 的 Vue 插件，支持 .vue 单文件组件。
import vueDevTools from "vite-plugin-vue-devtools"; //开发环境下启用 Vue DevTools 支持的插件。

// element-plus导入依赖
import AutoImport from "unplugin-auto-import/vite";
import Components from "unplugin-vue-components/vite";
import { ElementPlusResolver } from "unplugin-vue-components/resolvers";

// 导出配置
export default defineConfig({
  plugins: [
    vue(),
    vueDevTools(),
    AutoImport({
      resolvers: [ElementPlusResolver()],
    }), //自动扫描代码里用到的 ElementPlus 提供的组合式 API（如 ElMessage, ElLoading 等），并生成对应的 import 语句。
    Components({
      resolvers: [ElementPlusResolver()],
    }), //自动扫描模板里出现的 ElementPlus 组件标签（如 <el-button>），并自动引入对应组件及样式。
  ], //	注册 Vue 和 Vue DevTools 插件，使项目支持 .vue 文件和调试工具。 ElementPlusResolver()告诉上面两个插件：“遇到 ElementPlus 的东西就按它的规则去解析”
  resolve: {
    alias: {
      "@": fileURLToPath(new URL("./src", import.meta.url)), //设置路径别名 @ 指向项目中的 ./src 目录，方便导入组件或模块时使用 @/components/xxx.vue 而不是 ../../components/xxx.vue。
    },
  },
  //配置后端的地址,/api不影响后端的路径
  server: {
    // host: "",
    host: "127.0.0.1",
    port: 5173,
    // 关键在这里
    allowedHosts: ["www.u2827821.nyat.app"], //配置樱花穿透的域名
    proxy: {
      "/api": {
        target: "http://localhost:8080",
        changeOrigin: true,
      },
    },
  },
});
