<!-- ErrorBook.vue -->
<template>
  <div class="flex h-screen">
    <!-- 左侧功能栏 -->
    <aside class="w-40 h-full bg-gray-100 flex flex-col items-center py-4 space-y-4 shadow">
      <h1 class="text-lg font-semibold">功能区域</h1>
      <button
        v-for="(item, idx) in menuList"
        :key="idx"
        class="w-full h-12 rounded-lg hover:bg-white hover:shadow flex items-center px-4 text-gray-600 hover:text-blue-600 transition"
        :class="{ 'bg-white shadow text-blue-600': active === idx }"
        @click="handleMenuClick(idx)"
      >
        <span class="text-xl mb-1 mr-2">{{ item.icon }}</span>
        <span class="text-sm">{{ item.label }}</span>
      </button>
    </aside>

    <!-- 拍照上传抽屉 -->
    <el-drawer
      v-model="visible"
      title="拍照上传错题"
      direction="rtl"
      size="420px"
      :before-close="handleClose"
    >
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px" class="mt-4">
        <el-form-item label="错题标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入错题标题" />
        </el-form-item>

        <el-form-item label="错题内容" prop="desc">
          <el-input v-model="form.desc" type="textarea" :rows="4" placeholder="请输入题目内容" />
        </el-form-item>

        <el-form-item label="错题答案" prop="answer">
          <el-input v-model="form.answer" type="textarea" :rows="4" placeholder="错题答案" />
        </el-form-item>

        <el-form-item label="错题标签">
          <el-select
            v-model="form.tags"
            multiple
            filterable
            allow-create
            placeholder="请选择或输入标签"
            class="w-full"
          >
            <el-option label="数学" value="数学" />
            <el-option label="语文" value="语文" />
            <el-option label="英语" value="英语" />
          </el-select>
        </el-form-item>

        <el-form-item label="上传图片">
          <el-upload
            ref="uploadRef"
            class="w-full"
            drag
            :auto-upload="false"
            :limit="1"
            :on-change="handleFileChange"
            :on-remove="handleRemove"
            :before-upload="beforeUpload"
            accept="image/*"
          >
            <el-icon class="el-icon--upload"><upload-filled /></el-icon>
            <div class="el-upload__text">将图片拖到此处或 <em>点击上传</em></div>
            <template #tip>
              <div class="el-upload__tip text-xs text-gray-500">
                支持 jpg、png、gif 格式，大小不超过 5MB
              </div>
            </template>
          </el-upload>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="submit" :loading="loading">提交</el-button>
          <el-button @click="handleClose">取消</el-button>
        </el-form-item>
      </el-form>
    </el-drawer>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from "vue";
import type { UploadFile, UploadInstance, FormInstance } from "element-plus";
import { ElMessage, ElMessageBox } from "element-plus";
import { UploadFilled } from "@element-plus/icons-vue";
import { adderror } from "@/api/adderror";

/* ----------------- 左侧菜单 ----------------- */
const active = ref(0);
const menuList = ref([
  { icon: "💬", label: "拍照上传" },
  { icon: "📄", label: "文档上传" },
  { icon: "🔍", label: "搜索上传" },
  { icon: "📚", label: "导出pdf" },
]);

// 控制侧边栏菜单和拍照上传抽屉显示/隐藏的逻辑：
const visible = ref(false);
function handleMenuClick(idx: number) {
  active.value = idx;
  if (idx === 0) visible.value = true;
}

/* ----------------- 表单相关 ----------------- */
const formRef = ref<FormInstance>();
const uploadRef = ref<UploadInstance>();
const loading = ref(false);

const form = reactive({
  title: "",
  desc: "",
  answer: "",
  tags: [] as string[],
});

// 存储图片文件
const imageFile = ref<File | null>(null);

const rules = {
  title: [{ required: true, message: "请输入错题标题", trigger: "blur" }],
  desc: [{ required: true, message: "请输入错题内容", trigger: "blur" }],
  answer: [{ required: true, message: "请输入错题答案", trigger: "blur" }],
};

// 文件改变事件（当用户上传照片就调用此函数，照片的值赋值给imageFile）
// fileList: UploadFiles: 上传组件的文件列表（数组），包含所有已选择的文件（这里没有使用）
function handleFileChange(file: UploadFile) {
  if (file.raw) {
    imageFile.value = file.raw;
  }
}

// 文件上传前验证
function beforeUpload(file: File) {
  const isImage = file.type.startsWith("image/");
  const isLt5M = file.size / 1024 / 1024 < 5;

  if (!isImage) {
    ElMessage.error("只能上传图片格式文件!");
    return false;
  }

  if (!isLt5M) {
    ElMessage.error("图片大小不能超过5MB!");
    return false;
  }

  return true;
}

// 移除文件
function handleRemove() {
  imageFile.value = null;
  if (uploadRef.value) {
    uploadRef.value.clearFiles();
  }
}

// 关闭抽屉
function handleClose(done?: () => void) {
  if (form.title || form.desc || form.tags.length > 0 || imageFile.value) {
    ElMessageBox.confirm("确定关闭并清空已填写内容？", "提示", {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning",
    })
      .then(() => {
        resetForm();
        done?.();
      })
      .catch(() => {});
  } else {
    resetForm();
    done?.();
  }
}

// 重置表单
function resetForm() {
  form.title = "";
  form.desc = "";
  form.answer = "";
  form.tags = [];
  imageFile.value = null;
  if (uploadRef.value) {
    uploadRef.value.clearFiles();
  }
  visible.value = false;
}

/* ----------------- 提交功能 ----------------- */
async function submit() {
  // 检测是否填写
  if (!formRef.value) return;

  try {
    // 表单验证
    await formRef.value.validate();

    // 检查图片文件
    if (!imageFile.value) {
      ElMessage.warning("请先上传错题图片");
      return;
    }

    loading.value = true;

    // 创建 FormData 对象
    const formData = new FormData();

    // 添加文本字段
    formData.append("title", form.title);
    formData.append("desc", form.desc);
    formData.append("answer", form.answer);

    // 将标签数组转换为 JSON 字符串
    if (form.tags.length > 0) {
      formData.append("tags", JSON.stringify(form.tags));
    }

    // 添加图片文件
    formData.append("img", imageFile.value);

    // 发送请求
    const data = (await adderror(formData)) as any;
    if (data.code === 1) {
      ElMessage.success("上传成功");
      resetForm();
    } else {
      ElMessage.error(data.msg || "上传失败");
    }
  } catch (error: any) {
    // 验证失败或请求失败
    if (error?.message && error.message !== "请先上传错题图片") {
      ElMessage.error(error.response?.data?.msg || error.message || "上传失败");
    }
  } finally {
    loading.value = false;
  }
}
</script>

<style scoped>
/* 让 el-upload 宽度撑满 */
:deep(.el-upload-dragger) {
  width: 100% !important;
}

/* 抽屉内容区域样式 */
:deep(.el-drawer__body) {
  padding: 20px;
}
</style>
