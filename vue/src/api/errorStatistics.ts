// src/api/error.ts
import request from "@/utils/request";
import type { Statistics } from "@/types/statistics";


export const getErrorStatistics = async (): Promise<Statistics> => {
  const { data } = await request.get<Statistics>("/getErrorStatistics");
  return data;
};
