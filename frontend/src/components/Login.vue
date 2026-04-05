<template>
  <div class="login-container">
    <div class="login-background"></div>
    <div class="login-content">
      <el-card class="login-card" shadow="hover">
        <template #header>
          <div class="login-header">
            <div class="logo">
              <el-icon class="logo-icon"><i-ep-school /></el-icon>
            </div>
            <h2>校园业务服务系统</h2>
            <p class="subtitle">欢迎回来，请登录您的账号</p>
          </div>
        </template>
        <el-form :model="loginForm" :rules="loginRules" ref="loginFormRef" label-width="0">
          <el-form-item prop="username">
            <el-input
              v-model="loginForm.username"
              placeholder="请输入用户名"
              prefix-icon="User"
              size="large"
              class="form-input"
            />
          </el-form-item>
          <el-form-item prop="password">
            <el-input
              v-model="loginForm.password"
              type="password"
              placeholder="请输入密码"
              prefix-icon="Lock"
              show-password
              size="large"
              class="form-input"
            />
          </el-form-item>
          <el-form-item class="remember-me">
            <el-checkbox v-model="rememberMe">记住我</el-checkbox>
            <el-link type="primary" :underline="false" class="forgot-password">忘记密码？</el-link>
          </el-form-item>
          <el-form-item>
            <el-button
              type="primary"
              @click="login"
              size="large"
              class="login-button"
              :loading="loading"
            >
              登录
            </el-button>
          </el-form-item>
          <div class="login-footer">
            <p>还没有账号？<el-link type="primary" :underline="false">立即注册</el-link></p>
          </div>
        </el-form>
      </el-card>
      <div class="login-info">
        <h3>系统功能</h3>
        <ul>
          <li><el-icon><i-ep-menu /></el-icon> 课程管理</li>
          <li><el-icon><i-ep-data-analysis /></el-icon> 成绩管理</li>
          <li><el-icon><i-ep-user /></el-icon> 用户管理</li>
          <li><el-icon><i-ep-notification /></el-icon> 通知公告</li>
        </ul>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Login',
  data() {
    return {
      loginForm: {
        username: '',
        password: ''
      },
      loginRules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' }
        ]
      },
      rememberMe: false,
      loading: false
    }
  },
  methods: {
    login() {
      this.$refs.loginFormRef.validate((valid) => {
        if (valid) {
          this.loading = true
          // 模拟登录成功
          setTimeout(() => {
            localStorage.setItem('user', JSON.stringify({ username: this.loginForm.username }))
            this.$router.push('/')
            this.loading = false
          }, 1000)
        }
      })
    }
  }
}
</script>

<style scoped>
.login-container {
  position: relative;
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  overflow: hidden;
}

.login-background {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  z-index: 0;
}

.login-background::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: url('https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=modern%20campus%20background%20with%20education%20elements&image_size=landscape_16_9');
  background-size: cover;
  background-position: center;
  opacity: 0.1;
  z-index: -1;
}

.login-content {
  position: relative;
  z-index: 1;
  display: flex;
  gap: 40px;
  align-items: center;
  padding: 0 20px;
}

.login-card {
  width: 420px;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  border-radius: 16px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
  animation: slideIn 0.5s ease-out;
}

.login-header {
  text-align: center;
  margin-bottom: 30px;
}

.logo {
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}

.logo-icon {
  font-size: 48px;
  color: #409EFF;
  animation: pulse 2s infinite;
}

.login-header h2 {
  margin: 0 0 10px 0;
  color: #303133;
  font-size: 24px;
  font-weight: 600;
}

.subtitle {
  margin: 0;
  color: #909399;
  font-size: 14px;
}

.form-input {
  margin-bottom: 20px;
  border-radius: 8px;
  transition: all 0.3s ease;
}

.form-input:hover {
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
}

.remember-me {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.forgot-password {
  font-size: 14px;
}

.login-button {
  width: 100%;
  height: 48px;
  border-radius: 8px;
  font-size: 16px;
  font-weight: 500;
  transition: all 0.3s ease;
}

.login-button:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(64, 158, 255, 0.3);
}

.login-footer {
  text-align: center;
  margin-top: 20px;
  font-size: 14px;
  color: #909399;
}

.login-info {
  max-width: 300px;
  color: white;
  animation: fadeIn 0.8s ease-out;
}

.login-info h3 {
  font-size: 20px;
  margin-bottom: 20px;
  font-weight: 600;
}

.login-info ul {
  list-style: none;
  padding: 0;
}

.login-info li {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
  font-size: 16px;
}

.login-info li el-icon {
  margin-right: 10px;
  font-size: 18px;
}

@keyframes slideIn {
  from {
    opacity: 0;
    transform: translateY(30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateX(-30px);
  }
  to {
    opacity: 1;
    transform: translateX(0);
  }
}

@keyframes pulse {
  0% {
    transform: scale(1);
  }
  50% {
    transform: scale(1.1);
  }
  100% {
    transform: scale(1);
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .login-content {
    flex-direction: column;
    text-align: center;
  }
  
  .login-info {
    order: -1;
    margin-bottom: 30px;
  }
  
  .login-card {
    width: 100%;
    max-width: 400px;
  }
}
</style>