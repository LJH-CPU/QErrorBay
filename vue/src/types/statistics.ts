export interface Statistics {
  errorNumber: number;
  errorCompletion: number;
  todayError: number;
  fakeData: { tag: string; count: number }[]; // 加 [] 表示数组
}
