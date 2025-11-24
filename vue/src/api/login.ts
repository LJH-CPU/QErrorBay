import request from "@/utils/request";

/** 登录 */
export function login(data: { phoneId: string; password: string }) {
  return request.post("/login", data);
}

/** 注册 */
export function register(data: { phoneId: string; password: string; username: string }) {
  return request.post("/register", data);
}
