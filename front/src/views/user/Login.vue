<template>
  <div class="login-page">
    <div class="login-container">
      <div class="login-form">
        <div class="login-header">
          <h2>党建知识图谱系统</h2>
          <p>用户登录</p>
        </div>
        
        <el-form 
          ref="loginForm" 
          :model="loginForm" 
          :rules="loginRules" 
          class="form"
          @submit.native.prevent="handleLogin"
        >
          <el-form-item prop="username">
            <el-input
              v-model="loginForm.username"
              placeholder="请输入用户名"
              prefix-icon="el-icon-user"
              size="large"
            />
          </el-form-item>
          
          <el-form-item prop="password">
            <el-input
              v-model="loginForm.password"
              type="password"
              placeholder="请输入密码"
              prefix-icon="el-icon-lock"
              size="large"
              @keyup.enter.native="handleLogin"
            />
          </el-form-item>
          
          <el-form-item>
            <el-button
              type="primary"
              size="large"
              class="login-btn"
              :loading="loading"
              @click="handleLogin"
            >
              登录
            </el-button>
          </el-form-item>
        </el-form>
        
        <div class="login-footer">
          <p>没有账号？<a href="#" @click.prevent="goToRegister">去注册一个</a></p>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { mapActions } from 'vuex'
import userApi from '@/api/modules/userApi'

export default {
  name: 'Login',
  data() {
    return {
      loading: false,
      loginForm: {
        username: '',
        password: ''
      },
      loginRules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 6, message: '密码长度不能少于6位', trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    ...mapActions(['login']),
    async handleLogin() {
      this.$refs.loginForm.validate(async (valid) => {
        if (valid) {
          this.loading = true
          try {
            // 调用后端登录API
            const result = await userApi.login(this.loginForm)
            
            if (result.code === 200 && result.data) {
              const user = result.data
              
              // 登录成功，存储用户信息到store
              await this.login({
                id: user.id,
                username: user.username,
                nickname: user.nickName || user.nickname || user.username,
                role: user.role || 'user',
                email: user.email
              })
              
              this.$message.success('登录成功')
              
              // 根据角色跳转
              if (user.role === 'admin') {
                this.$router.push('/admin')
              } else {
                this.$router.push('/')
              }
            } else {
              this.$message.error(result.message || '用户名或密码错误')
            }
          } catch (error) {
            console.error('登录失败:', error)
            this.$message.error('登录失败，请重试')
          } finally {
            this.loading = false
          }
        }
      })
    },
    
    goToRegister() {
      this.$router.push('/register')
    }
  }
}
</script>

<style lang="scss" scoped>
.login-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #c41e3a 0%, #8b0000 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.login-container {
  width: 100%;
  max-width: 400px;
}

.login-form {
  background: white;
  border-radius: 8px;
  padding: 40px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
}

.login-header {
  text-align: center;
  margin-bottom: 30px;
  
  h2 {
    color: #c41e3a;
    font-size: 24px;
    margin-bottom: 10px;
  }
  
  p {
    color: #666;
    font-size: 16px;
    margin: 0;
  }
}

.form {
  .el-form-item {
    margin-bottom: 20px;
  }
  
  .login-btn {
    width: 100%;
    background: #c41e3a;
    border-color: #c41e3a;
    font-size: 16px;
    padding: 12px 0;
    
    &:hover {
      background: #8b0000;
      border-color: #8b0000;
    }
  }
}

.login-footer {
  margin-top: 30px;
  padding-top: 20px;
  border-top: 1px solid #eee;
  text-align: center;
  
  p {
    color: #999;
    font-size: 14px;
    margin: 5px 0;
    
    a {
      color: #c41e3a;
      text-decoration: none;
      
      &:hover {
        text-decoration: underline;
      }
    }
  }
}

@media (max-width: 480px) {
  .login-form {
    padding: 30px 20px;
  }
}
</style>
