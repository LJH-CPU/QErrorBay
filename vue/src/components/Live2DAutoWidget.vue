<template>
  <!-- 空容器，Live2D会自动插入到body中 -->
</template>

<script setup lang="ts">
import { onMounted, onBeforeUnmount } from "vue";

interface Props {
  modelUrl?: string;
  position?: "left" | "right";
}

const props = withDefaults(defineProps<Props>(), {
  modelUrl:
    "https://cdn.jsdelivr.net/npm/live2d-widget-model-shizuku@1.0.5/assets/shizuku.model.json",
  position: "right",
});

// 初始化配置
const initConfig = () => {
  window.live2dWidget = {
    model: {
      jsonPath: props.modelUrl,
    },
    display: {
      position: props.position,
      width: 280,
      height: 400,
      hOffset: 0,
      vOffset: -20,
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
const loadScript = () => {
  // 检查是否已加载
  if (document.querySelector('script[src*="live2d-widget"]')) {
    return;
  }

  const script = document.createElement("script");
  script.src = "https://fastly.jsdelivr.net/npm/live2d-widgets@1.0.0/dist/autoload.js";
  script.async = true;
  document.head.appendChild(script);
};

// 清理
const cleanup = () => {
  const widget = document.getElementById("live2d-widget");
  if (widget) {
    widget.remove();
  }
  delete window.live2dWidget;
};

onMounted(() => {
  initConfig();
  loadScript();
});

onBeforeUnmount(() => {
  cleanup();
});

</script>
