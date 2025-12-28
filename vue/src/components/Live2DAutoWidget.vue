<template>
  <!-- Live2D 容器，用于占位 -->
  <div id="live2d-container"></div>
</template>

<script setup lang="ts">
import { onMounted, onBeforeUnmount } from "vue";

// 声明全局类型
declare global {
  interface Window {
    live2dWidget?: {
      model: {
        jsonPath: string;
      };
      display: {
        position: "left" | "right";
        width: number;
        height: number;
        hOffset: number;
        vOffset: number;
      };
      mobile: {
        show: boolean;
        scale: number;
      };
      react: {
        opacity: number;
      };
      dialog: {
        enable: boolean;
        script: {
          mouseover: string[];
          click: string[];
        };
      };
    };
  }
}

interface Props {
  modelUrl?: string;
  position?: "left" | "right";
  width?: number;
  height?: number;
  vOffset?: number;
}

const props = withDefaults(defineProps<Props>(), {
  modelUrl:
    "https://cdn.jsdelivr.net/npm/live2d-widget-model-shizuku@1.0.5/assets/shizuku.model.json",
  position: "right",
  width: 280,
  height: 400,
  vOffset: -20,
});

// 初始化配置
const initConfig = () => {
  window.live2dWidget = {
    model: {
      jsonPath: props.modelUrl,
    },
    display: {
      position: props.position,
      width: props.width,
      height: props.height,
      hOffset: 0,
      vOffset: props.vOffset,
    },
    mobile: {
      show: true,
      scale: 0.8,
    },
    react: {
      opacity: 1,
    },
    dialog: {
      enable: true,
      script: {
        mouseover: ["你在看我吗？", "想碰我吗？"],
        click: ["呀！别乱摸！", "再摸我要生气了！"],
      },
    },
  };
};

// 加载脚本
const loadScript = (): Promise<void> => {
  return new Promise((resolve) => {
    // 检查是否已加载
    if (document.querySelector('script[src*="live2d-widget"]')) {
      resolve();
      return;
    }

    const script = document.createElement("script");
    script.src = "https://fastly.jsdelivr.net/npm/live2d-widgets@1.0.0/dist/autoload.js";
    script.async = true;

    script.onload = () => resolve();
    script.onerror = () => {
      console.error("Failed to load Live2D widget script");
      resolve();
    };

    document.head.appendChild(script);
  });
};

// 清理
const cleanup = () => {
  // 移除 Live2D 生成的 DOM 元素
  const widget = document.getElementById("live2d-widget");
  if (widget) {
    widget.remove();
  }

  // 移除样式
  const style = document.getElementById("live2d-widget-style");
  if (style) {
    style.remove();
  }

  // 清理全局变量
  if (window.live2dWidget) {
    delete window.live2dWidget;
  }
};

onMounted(async () => {
  try {
    initConfig();
    await loadScript();
  } catch (error) {
    console.error("Failed to initialize Live2D:", error);
  }
});

onBeforeUnmount(() => {
  cleanup();
});
</script>

<style scoped>
#live2d-container {
  /* 这个容器只是占位，Live2D 实际会插入到 body 中 */
  display: none;
}
</style>
