import type { Answer } from "@/types/Answer";
import request from "@/utils/request";

// 答案 - axios自动转换（接收FormData格式）
export function submitAnswerToBackend(data:Answer) {
  return request.post("/getAnswer", data);
}


