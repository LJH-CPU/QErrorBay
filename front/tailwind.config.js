import { fileURLToPath } from 'node:url'
import { dirname, resolve } from 'node:path'

const __filename = fileURLToPath(import.meta.url)
const __dirname  = dirname(__filename)

export default {
  content: [
    resolve(__dirname, './App.vue'),
    resolve(__dirname, '.@/pages/**/*.{vue,uvue}'),
    resolve(__dirname, './components/**/*.{vue,uvue}'),
  ],
  corePlugins: { preflight: false },   // 避免与小程序默认样式冲突
}