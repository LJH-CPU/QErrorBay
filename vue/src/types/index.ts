// src/types/index.ts
export interface CardItem {
  id: number | string;
  title: string;
  desc: string;
  img?: string;
  finishCount?: number;
  tags?: string[];
  link?: string;
}
1
