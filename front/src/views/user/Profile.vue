<template>
  <div class="profile-page">
    <Header />
    
    <div class="main-content">
      <div class="container">
        <div class="profile-container">
          <div class="profile-header">
            <h2>个人中心</h2>
          </div>
          
          <el-form 
            ref="profileForm" 
            :model="profileForm" 
            :rules="profileRules" 
            label-width="100px"
            class="profile-form"
          >
            <el-form-item label="用户名" prop="username">
              <el-input v-model="profileForm.username" disabled />
            </el-form-item>
            
            <el-form-item label="昵称" prop="nickname">
              <el-input v-model="profileForm.nickname" />
            </el-form-item>
            
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="profileForm.email" />
            </el-form-item>
            
            <el-form-item label="手机号" prop="phone">
              <el-input v-model="profileForm.phone" />
            </el-form-item>
            
            <el-form-item label="旧密码" prop="oldPassword">
              <el-input 
                v-model="profileForm.oldPassword" 
                type="password" 
                placeholder="修改密码时必填"
                show-password
              />
            </el-form-item>
            
            <el-form-item label="新密码" prop="newPassword">
              <el-input 
                v-model="profileForm.newPassword" 
                type="password" 
                placeholder="不修改请留空"
                show-password
              />
            </el-form-item>
            
            <el-form-item label="确认密码" prop="confirmPassword">
              <el-input 
                v-model="profileForm.confirmPassword" 
                type="password" 
                placeholder="不修改请留空"
                show-password
              />
            </el-form-item>
            
            <el-form-item>
              <el-button type="primary" @click="handleUpdate" :loading="loading">
                保存修改
              </el-button>
              <el-button @click="resetForm">重置</el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { mapGetters, mapActions } from 'vuex'
import Header from '@/components/Header.vue'
import userApi from '@/api/modules/userApi'

export default {
  name: 'Profile',
  components: {
    Header
  },
  data() {
    const validateConfirmPassword = (rule, value, callback) => {
      if (this.profileForm.newPassword && value !== this.profileForm.newPassword) {
        callback(new Error('两次输入的密码不一致'))
      } else {
        callback()
      }
    }
    
    return {
      loading: false,
      profileForm: {
        username: '',
        nickname: '',
        email: '',
        phone: '',
        oldPassword: '',
        newPassword: '',
        confirmPassword: ''
      },
      profileRules: {
        nickname: [
          { required: true, message: '请输入昵称', trigger: 'blur' }
        ],
        email: [
          { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
        ],
        phone: [
          { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
        ],
        oldPassword: [
          { 
            validator: (rule, value, callback) => {
              if (this.profileForm.newPassword && !value) {
                callback(new Error('修改密码时必须输入旧密码'))
              } else {
                callback()
              }
            }, 
            trigger: 'blur' 
          }
        ],
        newPassword: [
          { min: 6, message: '密码长度不能少于6位', trigger: 'blur' }
        ],
        confirmPassword: [
          { validator: validateConfirmPassword, trigger: 'blur' }
        ]
      }
    }
  },
  computed: {
    ...mapGetters(['currentUser'])
  },
  created() {
    this.initProfileForm()
  },
  methods: {
    ...mapActions(['login']),
    
    initProfileForm() {
      if (this.currentUser) {
        this.profileForm.username = this.currentUser.username
        this.profileForm.nickname = this.currentUser.nickname || ''
        this.profileForm.email = this.currentUser.email || ''
        this.profileForm.phone = this.currentUser.phone || ''
      }
    },
    
    async handleUpdate() {
      this.$refs.profileForm.validate(async (valid) => {
        if (valid) {
          this.loading = true
          try {
            // 准备更新数据
            const updateData = {
              id: this.currentUser.id,
              username: this.profileForm.username,
              nickName: this.profileForm.nickname,
              email: this.profileForm.email,
              phone: this.profileForm.phone
            }
            
            // 如果有新密码，则更新密码
            if (this.profileForm.newPassword) {
              if (!this.profileForm.oldPassword) {
                this.$message.error('修改密码时必须输入旧密码')
                return
              }
              
              // 调用修改密码API
              const passwordResult = await userApi.changePassword(
                this.currentUser.id, 
                this.profileForm.oldPassword,
                this.profileForm.newPassword
              )
              
              if (passwordResult.code !== 200) {
                this.$message.error('密码修改失败：' + (passwordResult.message || '未知错误'))
                return
              }
            }
            
            // 调用更新用户信息API
            const result = await userApi.update(this.currentUser.id, updateData)
            
            if (result.code === 200) {
              this.$message.success('个人信息更新成功')
              
              // 更新store中的用户信息
              const updatedUser = {
                id: this.currentUser.id,
                username: this.profileForm.username,
                nickname: this.profileForm.nickname,
                role: this.currentUser.role,
                email: this.profileForm.email,
                phone: this.profileForm.phone
              }
              
              // 重新登录以更新store中的用户信息
              await this.login(updatedUser)
              
              // 清空密码字段
              this.profileForm.oldPassword = ''
              this.profileForm.newPassword = ''
              this.profileForm.confirmPassword = ''
              
              // 重新初始化表单，显示最新数据
              this.initProfileForm()
              
              this.$message.success('个人信息已更新，请查看最新信息')
            } else {
              this.$message.error('更新失败：' + (result.message || '未知错误'))
            }
          } catch (error) {
            console.error('更新失败:', error)
            this.$message.error('更新失败，请重试')
          } finally {
            this.loading = false
          }
        }
      })
    },
    
    resetForm() {
      this.profileForm.oldPassword = ''
      this.profileForm.newPassword = ''
      this.profileForm.confirmPassword = ''
      this.initProfileForm()
    }
  }
}
</script>

<style lang="scss" scoped>
.profile-page {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.main-content {
  padding: 40px 0;
}

.container {
  max-width: 800px;
  margin: 0 auto;
  padding: 0 20px;
}

.profile-container {
  background: white;
  border-radius: 8px;
  padding: 40px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.profile-header {
  text-align: center;
  margin-bottom: 40px;
  
  h2 {
    color: #333;
    font-size: 28px;
    margin: 0;
  }
}

.profile-form {
  .el-form-item {
    margin-bottom: 25px;
  }
  
  .el-button {
    margin-right: 15px;
    
    &.el-button--primary {
      background: #c41e3a;
      border-color: #c41e3a;
      
      &:hover {
        background: #8b0000;
        border-color: #8b0000;
      }
    }
  }
}

@media (max-width: 768px) {
  .container {
    padding: 0 15px;
  }
  
  .profile-container {
    padding: 30px 20px;
  }
  
  .profile-header h2 {
    font-size: 24px;
  }
}
</style>
