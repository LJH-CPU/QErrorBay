// src/utils/request.ts
import axios from "axios";

const request = axios.create({
  baseURL: "http://localhost:8080", // 后端地址，按你的实际改
  timeout: 10000, // 10 秒超时
});

// 响应拦截器：统一把后端 data 抛出去
request.interceptors.response.use(
  (response) => response.data,
  (error) => Promise.reject(error.response?.data || error)
);

export default request;
