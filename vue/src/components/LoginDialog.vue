<script setup lang="ts">
import { ref } from 'vue'
import { ElMessage } from 'element-plus'

const props = defineProps<{ modelValue: boolean }>()
const emit = defineEmits<{ (e: 'update:modelValue', v: boolean): void }>()

const form = ref({ user: '', pwd: '' })
const loading = ref(false)

function close() {
  emit('update:modelValue', false)
}

async function login() {
  loading.value = true
  // 假装异步校验
  await new Promise(r => setTimeout(r, 1000))
  loading.value = false
  if (form.value.user === 'admin' && form.value.pwd === '123456') {
    ElMessage.success('登录成功')
    close()
  } else {
    ElMessage.error('账号或密码错误')
  }
}
</script>

<template>
  <el-dialog
    :model-value="props.modelValue"
    title="用户登录"
    width="360"
    @close="close"
  >
    <el-form :model="form" label-width="50">
      <el-form-item label="账号">
        <el-input v-model="form.user" placeholder="admin" />
      </el-form-item>
      <el-form-item label="密码">
        <el-input
          v-model="form.pwd"
          type="password"
          placeholder="123456"
          show-password
          @keyup.enter="login"
        />
      </el-form-item>
    </el-form>

    <template #footer>
      <el-button @click="close">取消</el-button>
      <el-button type="primary" :loading="loading" @click="login">登录</el-button>
    </template>
  </el-dialog>
</template>