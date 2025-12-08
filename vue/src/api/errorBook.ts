// src/api/error.ts
import request from "@/utils/request";
import type { CardItem } from "@/types";

export const getErrorPage = async (): Promise<CardItem[]> => {
  const { data } = await request.get<CardItem[]>("/api/errors");
  return data;
};
