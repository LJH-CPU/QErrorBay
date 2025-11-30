<!-- ErrorBook.vue -->
<template>
  <div class="flex h-screen">
    <!-- 左侧功能栏 -->
    <aside
      class="w-40 h-full bg-gray-100 flex flex-col items-center py-4 space-y-4 shadow"
    >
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
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="80px"
        class="mt-4"
      >
        <el-form-item label="错题标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入错题标题" />
        </el-form-item>

        <el-form-item label="错题内容" prop="desc">
          <el-input
            v-model="form.desc"
            type="textarea"
            :rows="4"
            placeholder="请输入题目内容"
          />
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
            action="https://your-oss-upload-endpoint" 
            :limit="1"
            :on-success="handleUploadSuccess"
            :on-remove="handleRemove"
            :before-upload="beforeUpload"
          >
            <el-icon class="el-icon--upload"><upload-filled /></el-icon>
            <div class="el-upload__text">
              将图片拖到此处或 <em>点击上传</em>
            </div>
          </el-upload>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="submit">提交</el-button>
          <el-button @click="handleClose">取消</el-button>
        </el-form-item>
      </el-form>
    </el-drawer>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { UploadFilled } from '@element-plus/icons-vue'
import axios from 'axios'

/* ----------------- 左侧菜单 ----------------- */
const active = ref(0)
const menuList = ref([
  { icon: '💬', label: '拍照上传' },
  { icon: '📄', label: '文档上传' },
  { icon: '🔍', label: '搜索上传' },
  { icon: '📚', label: '导出pdf' },
])

const visible = ref(false)
function handleMenuClick(idx: number) {
  active.value = idx
  if (idx === 0) visible.value = true
}

/* ----------------- 表单 ----------------- */
const formRef = ref()
const form = reactive({
  title: '',
  desc: '',
  tags: [] as string[],
  img: '',
})

const rules = {
  title: [{ required: true, message: '请输入错题标题', trigger: 'blur' }],
  desc: [{ required: true, message: '请输入错题内容', trigger: 'blur' }],
}

function handleUploadSuccess(res: any) {
  // 假设 OSS 直传返回 { url: 'https://xxx' }
  form.img = res.url
}
function handleRemove() {
  form.img = ''
}
function beforeUpload(file: File) {
  const isImg = file.type.startsWith('image/')
  if (!isImg) ElMessage.error('只能上传图片')
  return isImg
}

function handleClose(done?: () => void) {
  ElMessageBox.confirm('确定关闭并清空已填写内容？')
    .then(() => {
      resetForm()
      done?.()
    })
    .catch(() => {})
}
function resetForm() {
  form.title = ''
  form.desc = ''
  form.tags = []
  form.img = ''
  visible.value = false
}

/* ----------------- 提交 ----------------- */
async function submit() {
  await formRef.value.validate()
  try {
    const payload = {
      title: form.title,
      desc: form.desc,
      tags: form.tags,
      img: form.img,
    }
    const { data } = await axios.post('/adderrors', payload)
    if (data.code === 1) {
      ElMessage.success('上传成功')
      resetForm()
    }
  // eslint-disable-next-line @typescript-eslint/no-explicit-any
  } catch (e: any) {
    ElMessage.error(e.response?.data?.msg || '上传失败')
  }
}
</script>

<style scoped>
/* 让 el-upload 宽度撑满 */
.el-upload-dragger {
  width: 100% !important;
}
</style>