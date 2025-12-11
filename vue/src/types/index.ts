// src/types/index.ts
export interface CardItem {
  id: number | string;
  title: string;
  description: string;
  img?: string;
  finishCount?: number;
  tags?: string[];
  link?: string;
}
