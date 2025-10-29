// tailwind.config.ts
import type { Config } from 'tailwindcss'

const config: Config = {
  content: [
    'C:/Users/LJH/Documents/QErrorBay/front/App.vue',
    'C:/Users/LJH/Documents/QErrorBay/front/pages/**/*.{vue,uvue}',
    'C:/Users/LJH/Documents/QErrorBay/front/components/**/*.{vue,uvue}',
  ],
  corePlugins: {
    preflight: false,
  },
  theme: {
    extend: {},
  },
  plugins: [],
}

export default config