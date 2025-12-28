// src/types/index.ts
export interface CardItem {
  id: number | string;
  title: string;
  description: string;
  answer: String;
  img?: string;
  finishCount?: number;
  tags?: string[];
  link?: string;
  number?: number;
  createdAt?: Date;
  updatedAt?: Date;
  solutionImage?: string;
}
