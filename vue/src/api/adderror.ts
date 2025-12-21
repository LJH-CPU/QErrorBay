import request from "@/utils/request";

// 拍照提交 - axios自动转换（接收FormData格式）
export function adderror(data: FormData) {
  return request.post("/adderror", data);
}

