// src/api/error.ts
import request from "@/utils/request";

/**
 * 分页获取错题列表
 * @param page  当前页码，从 1 开始
 * @param size  每页条数
 */
export function getErrorPage(page: number, size: number) {
  return request.get("/api/errors/page", {
    params: { page, size },
  });
}
