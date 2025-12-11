// types/result.ts
export interface Result<T = number> {
  code: number;
  msg: string;
  data: T;
}
