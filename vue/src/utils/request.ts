// src/utils/request.ts
import axios from "axios";
// 创建了个人的axios的示例，所以的请求都调用这个。方便后期一键修改
const request = axios.create({
  // baseURL: "", // 打包用的,用完改回去
  baseURL: "http://localhost:8080", // 后端地址，按你的实际改。给每个接口都加上这个前缀
  timeout: 10000, // 10 秒超时
  withCredentials: false, // ① 关键：允许携带 cookie
});

// 响应拦截器：统一把后端 data 抛出去
request.interceptors.response.use(
  (response) => response.data, // 将返回的json里的data对象

  (error) => Promise.reject(error.response?.data || error) // 将里面可读的错误抛出去
);

/* ① 请求拦截器：统一带 token */
request.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem("token"); // 或从 cookie / pinia 拿
    if (token) {
      config.headers.Authorization = `${token}`;
    }
    return config;
  },
  (error) => Promise.reject(error)
);

export default request;
