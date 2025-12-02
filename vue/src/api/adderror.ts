import request from "@/utils/request";

// 拍照提交 - axios自动转换（接收FormData格式）
export function adderror(data: FormData) {
  return request.post("/adderror", data);
}

// /** 注册 */
// export function register(data: { phoneId: string; password: string; username: string }) {
//   return request.post("/register", data);
// }
