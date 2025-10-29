import { fileURLToPath } from 'node:url'
import { dirname, resolve } from 'node:path'

const __filename = fileURLToPath(import.meta.url)
const __dirname = dirname(__filename)

export default {
  content: [
    resolve(__dirname, 'App.vue'),                      // ✅ 根目录下的 App.vue
    resolve(__dirname, 'pages/**/*.{vue,uvue}'),        // ✅ 扫描 pages
    resolve(__dirname, 'components/**/*.{vue,uvue}'),   // ✅ 扫描 components
  ],
  corePlugins: {
    preflight: false,
  },
}