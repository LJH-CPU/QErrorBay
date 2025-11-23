<template>
  <!-- 全屏居中 -->
  <div
    class="min-h-screen flex items-center justify-center bg-gradient-to-br from-indigo-50 to-white"
  >
    <el-card class="w-[400px] shadow-xl">
      <!-- 标题 -->
      <template #header>
        <div class="text-center text-xl font-semibold text-gray-700">
          {{ isLogin ? '用户登录' : '用户注册' }}
        </div>
      </template>

      <!-- 表单 -->
      <el-form
        ref="ruleFormRef"
        :model="form"
        :rules="rules"
        label-width="0"
        size="large"
      >
        <!-- 用户名 -->
        <el-form-item prop="username">
          <el-input
            v-model="form.username"
            placeholder="请输入账号"
            clearable
            :prefix-icon="User"
          />
        </el-form-item>

        <!-- 密码 -->
        <el-form-item prop="password">
          <el-input
            v-model="form.password"
            type="password"
            placeholder="请输入密码"
            clearable
            show-password
            :prefix-icon="Lock"
          />
        </el-form-item>

        <!-- 确认密码（仅注册） -->
        <el-form-item v-if="!isLogin" prop="confirmPassword">
          <el-input
            v-model="form.confirmPassword"
            type="password"
            placeholder="请再次输入密码"
            clearable
            show-password
            :prefix-icon="Lock"
          />
        </el-form-item>

        <!-- 记住我（仅登录） -->
        <el-form-item v-if="isLogin">
          <el-checkbox v-model="form.remember">记住我</el-checkbox>
        </el-form-item>

        <!-- 提交按钮 -->
        <el-form-item>
          <el-button
            type="primary"
            class="w-full"
            :loading="loading"
            @click="submit"
          >
            {{ isLogin ? '登录' : '注册' }}
          </el-button>
        </el-form-item>

        <!-- 底部切换 -->
        <div class="text-center text-sm text-gray-500">
          {{ isLogin ? '还没有账号？' : '已有账号？' }}
          <el-link type="primary" :underline="false" @click="toggleMode">
            {{ isLogin ? '立即注册' : '去登录' }}
          </el-link>
        </div>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, computed } from 'vue'
import type { FormInstance, FormRules } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'
import { ElNotification } from 'element-plus'

/* 登录 / 注册 模式切换 */
const isLogin = ref(true)
function toggleMode() {
  isLogin.value = !isLogin.value
  ruleFormRef.value?.resetFields() // 切场时清掉校验痕迹
}

/* 表单数据 */
const form = reactive({
  username: '',
  password: '',
  confirmPassword: '',
  remember: false
})

/* 校验规则 */
const equalToPassword = (rule: any, value: string, callback: Function) => {
  if (value !== form.password) callback(new Error('两次输入密码不一致'))
  else callback()
}

const rules = computed<FormRules>(() => ({
  username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  ...(isLogin.value
    ? {}
    : {
        confirmPassword: [
          { required: true, message: '请再次输入密码', trigger: 'blur' },
          { validator: equalToPassword, trigger: 'blur' }
        ]
      })
}))

/* 提交 */
const ruleFormRef = ref<FormInstance>()
const loading = ref(false)

function submit() {
  ruleFormRef.value?.validate(async (valid) => {
    if (!valid) return
    loading.value = true
    try {
      // 这里调用真实接口
      // isLogin.value ? await loginApi(form) : await registerApi(form)
      ElNotification({
        type: 'success',
        message: isLogin.value ? '登录成功' : '注册成功'
      })
      if (!isLogin.value) {
        // 注册成功后自动切回登录
        toggleMode()
      }
    } finally {
      loading.value = false
    }
  })
}
</script>