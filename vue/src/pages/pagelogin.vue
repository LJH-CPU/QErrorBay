<template>
  <div
    class="min-h-fill flex items-center justify-center bg-gradient-to-br from-indigo-50 to-white"
  >
    <el-card class="w-[400px] shadow-xl">
      <template #header>
        <div class="text-center text-xl font-semibold text-gray-700">
          {{ isLogin ? "用户登录" : "用户注册" }}
        </div>
      </template>

      <el-form ref="ruleFormRef" :model="form" :rules="rules" label-width="0" size="large">
        <!-- 手机号（账号） -->
        <el-form-item prop="phoneId">
          <el-input
            v-model="form.phoneId"
            placeholder="请输入手机号"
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

        <!-- 用户名（仅注册） -->
        <el-form-item v-if="!isLogin" prop="username">
          <el-input
            v-model="form.username"
            placeholder="请输入用户名"
            clearable
            :prefix-icon="User"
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

        <!-- 提交 -->
        <el-form-item>
          <el-button type="primary" class="w-full" :loading="loading" @click="submit">
            {{ isLogin ? "登录" : "注册" }}
          </el-button>
        </el-form-item>

        <!-- 底部切换 -->
        <div class="text-center text-sm text-gray-500">
          {{ isLogin ? "还没有账号？" : "已有账号？" }}
          <el-link type="primary" :underline="false" @click="toggleMode">
            {{ isLogin ? "立即注册" : "去登录" }}
          </el-link>
        </div>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, computed } from "vue";
import type { FormInstance, FormRules } from "element-plus";
import { User, Lock } from "@element-plus/icons-vue";
import { ElNotification } from "element-plus";
import { login, register } from "@/api/login"; // 请求函数放在这里
import router from "@/router";

/* 模式切换 */
const isLogin = ref(true);
function toggleMode() {
  isLogin.value = !isLogin.value;
  // 重置表单数据
  Object.assign(form, {
    phoneId: "",
    password: "",
    username: "",
    confirmPassword: "",
    remember: false,
  });
  ruleFormRef.value?.resetFields();
}

/* 表单 */
const form = reactive({
  phoneId: "",
  password: "",
  username: "",
  confirmPassword: "",
  remember: false,
});

/* 校验：只判空，其余交给后端 */
const rules = computed<FormRules>(() => ({
  // 公共规则（登录、注册都要）
  phoneId: [{ required: true, message: "请输入手机号", trigger: "blur" }],
  password: [{ required: true, message: "请输入密码", trigger: "blur" }],

  // 注册的特有规定。（基本逻辑）
  ...(isLogin.value
    ? {}
    : {
        username: [{ required: true, message: "请输入用户名", trigger: "blur" }],
        confirmPassword: [
          { required: true, message: "请再次输入密码", trigger: "blur" },
          {
            validator: (_: unknown, val: string, cb: (error?: string | Error) => void) =>
              val === form.password ? cb() : cb(new Error("两次密码不一致")),
            trigger: "blur",
          },
        ],
      }),
}));

/* 提交 */
const ruleFormRef = ref<FormInstance>(); // ruleFormRef 是 <el-form ref="ruleFormRef"> 的实例
const loading = ref(false);

async function submit() {
  const valid = await ruleFormRef.value?.validate().catch(() => false);
  if (!valid) return;

  loading.value = true;
  try {
    if (isLogin.value) {
      // 登录
      const res = (await login({
        phoneId: form.phoneId,
        password: form.password,

        // eslint-disable-next-line @typescript-eslint/no-explicit-any
      })) as any;
      alert(res.code);
      // 存储用户信息 & token
      localStorage.setItem("token", res.data.token);
      console.log(res.data.token);
      localStorage.setItem("username", res.data.username);
      localStorage.setItem("name", res.data.name);
      ElNotification({ type: "success", message: res.msg || "登录成功" });

      // 登录成功后跳转到首页
      router.push("/home");
      // window.location.href = "/home";
    } else {
      // 注册
      const res = await register({
        phoneId: form.phoneId,
        password: form.password,
        username: form.username,
      });
      ElNotification({ type: "success", message: res.data || "注册成功" });
      toggleMode(); // 注册完直接切登录
    }

    // eslint-disable-next-line @typescript-eslint/no-explicit-any
  } catch (e: any) {
    // 后端返回的错误直接弹出来
    ElNotification({ type: "error", message: e?.msg || "请求失败" });
    alert("请求失败，请联系热心市民");
    console.error(e);
  } finally {
    loading.value = false;
  }
}
</script>
