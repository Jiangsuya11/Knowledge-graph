<template>
  <div class="header">
    <div class="header-container">
      <!-- 系统名称 -->
      <div class="logo" @click="goToHome">
        <h1>党建知识图谱系统</h1>
      </div>
      
      <!-- 导航菜单 -->
      <div class="nav-menu">
        <div class="nav-item">
          <a href="https://www.dswxyjy.org.cn/" target="_blank" class="external-link">
            中国共产党党史文献网
          </a>
        </div>
        <div class="nav-item">
          <a href="http://news.cnr.cn/mryxh/" target="_blank" class="external-link">
            每日一习话
          </a>
        </div>
        <div class="nav-item">
          <a href="https://www.hrbnu.edu.cn/" target="_blank" class="external-link">
            哈尔滨师范大学
          </a>
        </div>
        <div class="nav-item dropdown">
          <span class="dropdown-trigger">
            党史知识
            <i class="el-icon-arrow-down"></i>
          </span>
          <div class="dropdown-menu">
            <router-link to="/articles" class="dropdown-item">文章</router-link>
            <router-link to="/videos" class="dropdown-item">视频</router-link>
            <router-link to="/knowledge-graph" class="dropdown-item">知识图谱</router-link>
          </div>
        </div>
      </div>
      
      <!-- 用户状态 -->
      <div class="user-section">
        <div v-if="isLoggedIn" class="user-info">
          <el-dropdown @command="handleUserCommand">
            <span class="user-dropdown">
              <i class="el-icon-user"></i>
              {{ currentUser && currentUser.nickname }}
              <i class="el-icon-arrow-down"></i>
            </span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="profile">
                <i class="el-icon-user"></i> 个人中心
              </el-dropdown-item>
              <el-dropdown-item v-if="isAdmin" command="admin">
                <i class="el-icon-setting"></i> 后台管理
              </el-dropdown-item>
              <el-dropdown-item command="logout" divided>
                <i class="el-icon-switch-button"></i> 退出登录
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </div>
        <div v-else class="login-btn">
          <el-button type="primary" @click="goToLogin">登录</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { mapGetters, mapActions } from 'vuex'

export default {
  name: 'Header',
  computed: {
    ...mapGetters(['isLoggedIn', 'currentUser', 'isAdmin'])
  },
  methods: {
    ...mapActions(['logout']),
    handleUserCommand(command) {
      switch (command) {
        case 'profile':
          this.$router.push('/profile')
          break
        case 'admin':
          this.$router.push('/admin')
          break
        case 'logout':
          this.logout()
          this.$message.success('退出登录成功')
          this.$router.push('/')
          break
      }
    },
    goToLogin() {
      this.$router.push('/login')
    },
    goToHome() {
      this.$router.push('/')
    }
  }
}
</script>

<style lang="scss" scoped>
.header {
  background: linear-gradient(135deg, #c41e3a 0%, #8b0000 100%);
  color: white;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 1000;
}

.header-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 70px;
}

.logo {
  cursor: pointer;
  transition: opacity 0.3s ease;
  
  &:hover {
    opacity: 0.8;
  }
  
  h1 {
    font-size: 28px;
    font-weight: bold;
    margin: 0;
    color: white;
    
    @media (max-width: 768px) {
      font-size: 24px;
    }
    
    @media (max-width: 480px) {
      font-size: 20px;
    }
  }
}

.nav-menu {
  display: flex;
  align-items: center;
  gap: 30px;
}

.nav-item {
  position: relative;
  
  .external-link {
    color: white;
    text-decoration: none;
    font-size: 16px;
    transition: color 0.3s;
    
    @media (max-width: 768px) {
      font-size: 15px;
    }
    
    @media (max-width: 480px) {
      font-size: 14px;
    }
    
    &:hover {
      color: #ffd700;
    }
  }
  
  &.dropdown {
    .dropdown-trigger {
      cursor: pointer;
      display: flex;
      align-items: center;
      gap: 5px;
      font-size: 16px;
      transition: color 0.3s;
      
      @media (max-width: 768px) {
        font-size: 15px;
      }
      
      @media (max-width: 480px) {
        font-size: 14px;
      }
      
      &:hover {
        color: #ffd700;
      }
    }
    
    .dropdown-menu {
      position: absolute;
      top: 100%;
      left: 0;
      background: white;
      border-radius: 4px;
      box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
      min-width: 120px;
      opacity: 0;
      visibility: hidden;
      transform: translateY(-10px);
      transition: all 0.3s;
      
          .dropdown-item {
      display: block;
      padding: 12px 18px;
      color: #333;
      text-decoration: none;
      transition: background-color 0.3s;
      font-size: 15px;
      
      @media (max-width: 768px) {
        padding: 10px 15px;
        font-size: 14px;
      }
      
      &:hover {
        background-color: #f5f5f5;
      }
    }
    }
    
    &:hover .dropdown-menu {
      opacity: 1;
      visibility: visible;
      transform: translateY(0);
    }
  }
}

.user-section {
  .user-info {
    .user-dropdown {
      color: white;
      cursor: pointer;
      display: flex;
      align-items: center;
      gap: 5px;
      font-size: 16px;
      transition: color 0.3s;
      
      @media (max-width: 768px) {
        font-size: 15px;
      }
      
      @media (max-width: 480px) {
        font-size: 14px;
      }
      
      &:hover {
        color: #ffd700;
      }
    }
  }
  
  .login-btn {
    .el-button {
      background: rgba(255, 255, 255, 0.2);
      border: 1px solid rgba(255, 255, 255, 0.3);
      color: white;
      font-size: 16px;
      padding: 10px 20px;
      height: 40px;
      
      @media (max-width: 768px) {
        font-size: 15px;
        padding: 8px 16px;
        height: 36px;
      }
      
      @media (max-width: 480px) {
        font-size: 14px;
        padding: 6px 12px;
        height: 32px;
      }
      
      &:hover {
        background: rgba(255, 255, 255, 0.3);
        border-color: rgba(255, 255, 255, 0.5);
      }
    }
  }
}

@media (max-width: 768px) {
  .header-container {
    padding: 0 15px;
    height: 60px;
  }
  
  .nav-menu {
    gap: 15px;
  }
  
  .logo h1 {
    font-size: 24px;
  }
  
  .nav-item {
    .external-link,
    .dropdown-trigger {
      font-size: 15px;
    }
  }
  
  .user-section {
    .user-dropdown {
      font-size: 15px;
    }
  }
}

@media (max-width: 480px) {
  .header-container {
    padding: 0 10px;
    height: 50px;
  }
  
  .nav-menu {
    gap: 10px;
  }
  
  .logo h1 {
    font-size: 20px;
  }
  
  .nav-item {
    .external-link,
    .dropdown-trigger {
      font-size: 14px;
    }
  }
  
  .user-section {
    .user-dropdown {
      font-size: 14px;
    }
  }
}

@media (max-width: 768px) {
  .nav-menu {
    .nav-item {
      &.dropdown {
        .dropdown-menu {
          position: fixed;
          top: 60px;
          left: 0;
          right: 0;
          width: 100%;
          border-radius: 0;
          box-shadow: 0 4px 12px rgba(0, 0, 0, 0.2);
          
          .dropdown-item {
            padding: 15px 20px;
            border-bottom: 1px solid #eee;
            
            &:last-child {
              border-bottom: none;
            }
          }
        }
      }
    }
  }
}

@media (max-width: 480px) {
  .nav-menu {
    .nav-item {
      &.dropdown {
        .dropdown-menu {
          top: 50px;
          
          .dropdown-item {
            padding: 12px 16px;
          }
        }
      }
    }
  }
}
</style>
