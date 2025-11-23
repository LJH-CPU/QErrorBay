<template>
  <!-- 全屏居中 -->
  <div
    class="min-h-fill flex items-center justify-center bg-gradient-to-br from-indigo-50 to-white"
  >
    <el-card class="w-[400px] shadow-xl">
      <template #header>
        <div class="text-center text-xl font-semibold text-gray-700">用户登录</div>
      </template>

      <el-form ref="ruleFormRef" :model="form" :rules="rules" label-width="0" size="large">
        <!-- 账号 -->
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

        <!-- 记住我 -->
        <el-form-item>
          <el-checkbox v-model="form.remember">记住我</el-checkbox>
        </el-form-item>

        <!-- 登录按钮 -->
        <el-form-item >
          <el-button type="primary" class="w-full" :loading="loading" @click="submit" >
            <text class="text-gray-700">登录</text>
          </el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from "vue";
import type { FormInstance, FormRules } from "element-plus";
import { User, Lock } from "@element-plus/icons-vue";
import { ElNotification } from "element-plus";

/* 表单数据 */
const form = reactive({
  username: "",
  password: "",
  remember: false,
});

/* 校验规则 */
const rules = reactive<FormRules>({
  username: [{ required: true, message: "请输入账号", trigger: "blur" }],
  password: [{ required: true, message: "请输入密码", trigger: "blur" }],
});

/* 提交 */
const ruleFormRef = ref<FormInstance>();
const loading = ref(false);

function submit() {
  ruleFormRef.value?.validate(async (valid) => {
    if (!valid) return;
    loading.value = true;
    try {
      // 这里写真实的登录请求
      // await loginApi(form)
      ElNotification({ type: "success", message: "登录成功" });
    } finally {
      loading.value = false;
    }
  });
}
</script>
