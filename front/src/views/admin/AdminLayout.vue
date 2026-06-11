<template>
  <div class="admin-layout">
    <!-- 顶部导航 -->
    <div class="admin-header">
      <div class="header-left">
        <div class="sidebar-toggle" @click="toggleSidebar">
          <i :class="isCollapsed ? 'el-icon-s-unfold' : 'el-icon-s-fold'"></i>
        </div>
        <h1 @click="goToHome">党建知识图谱系统 - 管理后台</h1>
      </div>
      <div class="header-right">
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
            <el-dropdown-item command="home">
              <i class="el-icon-house"></i> 返回首页
            </el-dropdown-item>
            <el-dropdown-item command="logout" divided>
              <i class="el-icon-switch-button"></i> 退出登录
            </el-dropdown-item>
          </el-dropdown-menu>
        </el-dropdown>
      </div>
    </div>
    
    <div class="admin-container">
      <!-- 侧边栏菜单 -->
      <div class="admin-sidebar" :class="{ 'collapsed': isCollapsed }">
        <el-menu
          :default-active="$route.path"
          router
          background-color="#304156"
          text-color="#bfcbd9"
          active-text-color="#409EFF"
          class="admin-menu"
          :collapse="isCollapsed"
        >
          <!-- <el-menu-item index="/admin/dashboard">
            <i class="el-icon-s-data"></i>
            <span slot="title">仪表盘</span>
          </el-menu-item> -->
          
          <el-menu-item index="/admin/knowledge-graph">
            <i class="el-icon-connection"></i>
            <span slot="title">知识图谱管理</span>
          </el-menu-item>
          
          <el-menu-item index="/admin/banners">
            <i class="el-icon-picture"></i>
            <span slot="title">轮播图管理</span>
          </el-menu-item>
          
          <el-menu-item index="/admin/categories">
            <i class="el-icon-folder"></i>
            <span slot="title">分类管理</span>
          </el-menu-item>
          
          <el-menu-item index="/admin/articles">
            <i class="el-icon-document"></i>
            <span slot="title">文章管理</span>
          </el-menu-item>
          
          <el-menu-item index="/admin/videos">
            <i class="el-icon-video-camera"></i>
            <span slot="title">视频管理</span>
          </el-menu-item>
          
          <el-menu-item index="/admin/comments">
            <i class="el-icon-chat-dot-round"></i>
            <span slot="title">评论管理</span>
          </el-menu-item>
          
          <el-menu-item index="/admin/users">
            <i class="el-icon-user"></i>
            <span slot="title">用户管理</span>
          </el-menu-item>
        </el-menu>
      </div>
      
      <!-- 主内容区域 -->
      <div class="admin-main" :class="{ 'expanded': isCollapsed }">
        <router-view />
      </div>
    </div>
  </div>
</template>

<script>
import { mapGetters, mapActions } from 'vuex'

export default {
  name: 'AdminLayout',
  data() {
    return {
      isCollapsed: false
    }
  },
  computed: {
    ...mapGetters(['currentUser'])
  },
  mounted() {
    this.checkScreenSize()
    window.addEventListener('resize', this.checkScreenSize)
  },
  beforeDestroy() {
    window.removeEventListener('resize', this.checkScreenSize)
  },
  methods: {
    ...mapActions(['logout']),
    handleUserCommand(command) {
      switch (command) {
        case 'profile':
          this.$router.push('/profile')
          break
        case 'home':
          this.$router.push('/')
          break
        case 'logout':
          this.logout()
          this.$message.success('退出登录成功')
          this.$router.push('/login')
          break
      }
    },
    goToHome() {
      this.$router.push('/')
    },
    toggleSidebar() {
      this.isCollapsed = !this.isCollapsed
    },
    checkScreenSize() {
      // 小屏幕自动收缩侧边栏
      if (window.innerWidth <= 768) {
        this.isCollapsed = true
      } else {
        this.isCollapsed = false
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.admin-layout {
  min-height: 100vh;
  background-color: #f0f2f5;
}

.admin-header {
  background: #fff;
  height: 70px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  box-shadow: 0 2px 8px rgba(0, 21, 41, 0.1);
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 1000;
  
  .header-left {
    display: flex;
    align-items: center;
    gap: 15px;
    
    .sidebar-toggle {
      cursor: pointer;
      padding: 8px;
      border-radius: 4px;
      transition: all 0.3s ease;
      font-size: 20px;
      color: #666;
      
      &:hover {
        background-color: #f5f5f5;
        color: #409EFF;
      }
      
      @media (max-width: 768px) {
        font-size: 18px;
        padding: 6px;
      }
    }
    
    h1 {
      font-size: 22px;
      color: #333;
      margin: 0;
      cursor: pointer;
      transition: opacity 0.3s ease;
      
      &:hover {
        opacity: 0.8;
      }
      
      @media (max-width: 768px) {
        font-size: 18px;
      }
      
      @media (max-width: 480px) {
        font-size: 16px;
      }
    }
  }
  
  .header-right {
    .user-dropdown {
      cursor: pointer;
      color: #666;
      display: flex;
      align-items: center;
      gap: 8px;
      font-size: 16px;
      
      @media (max-width: 768px) {
        font-size: 15px;
        gap: 6px;
      }
      
      &:hover {
        color: #409EFF;
      }
    }
  }
}

.admin-container {
  display: flex;
  position: fixed;  
  top: 70px;
  left: 0;
  right: 0;
  bottom: 0;
  overflow: hidden;
}

.admin-sidebar {
  width: 240px;
  background: #304156;
  position: fixed;
  left: 0;
  top: 70px;
  bottom: 0;
  overflow-y: auto;
  transition: all 0.3s ease;
  z-index: 999;
  
  &.collapsed {
    width: 64px;
  }
  
  .admin-menu {
    border: none;
    
    .el-menu-item {
      height: 56px;
      line-height: 56px;
      font-size: 16px;
      
      @media (max-width: 768px) {
        height: 52px;
        line-height: 52px;
        font-size: 15px;
      }
      
      &:hover {
        background-color: #263445;
      }
      
      &.is-active {
        background-color: #1890ff;
        color: #fff;
      }
      
      i {
        margin-right: 12px;
        font-size: 18px;
        
        @media (max-width: 768px) {
          font-size: 17px;
          margin-right: 10px;
        }
      }
      
      span {
        font-size: 16px;
        font-weight: 500;
        
        @media (max-width: 768px) {
          font-size: 15px;
        }
      }
    }
  }
  
  // 滚动条样式
  &::-webkit-scrollbar {
    width: 6px;
  }
  
  &::-webkit-scrollbar-track {
    background: #263445;
  }
  
  &::-webkit-scrollbar-thumb {
    background: #4a5568;
    border-radius: 3px;
    
    &:hover {
      background: #718096;
    }
  }
}

.admin-main {
  flex: 1;
  margin-left: 240px;
  padding: 25px;
  background-color: #f0f2f5;
  transition: all 0.3s ease;
  height: 100%;
  overflow-y: auto;
  
  &.expanded {
    margin-left: 64px;
  }
  
  @media (max-width: 768px) {
    margin-left: 64px;
    padding: 20px;
    
    &.expanded {
      margin-left: 64px;
    }
  }
  
  @media (max-width: 480px) {
    margin-left: 64px;
    padding: 15px;
    
    &.expanded {
      margin-left: 64px;
    }
  }
}

// 响应式设计
@media (max-width: 768px) {
  .admin-header {
    height: 60px;
    padding: 0 15px;
    
    .header-left {
      gap: 12px;
      
      .sidebar-toggle {
        font-size: 18px;
        padding: 6px;
      }
      
      h1 {
        font-size: 18px;
      }
    }
  }
  
  .admin-container {
    margin-top: 60px;
    min-height: calc(100vh - 60px);
  }
  
  .admin-sidebar {
    top: 60px;
    width: 64px;
    
    &.collapsed {
      width: 64px;
    }
    
    .admin-menu {
      .el-menu-item {
        height: 52px;
        line-height: 52px;
        font-size: 15px;
        
        i {
          font-size: 17px;
          margin-right: 10px;
        }
        
        span {
          font-size: 15px;
        }
      }
    }
  }
  
  .admin-main {
    margin-left: 64px;
    padding: 20px;
    
    &.expanded {
      margin-left: 64px;
    }
  }
}

@media (max-width: 480px) {
  .admin-header {
    height: 55px;
    padding: 0 10px;
    
    .header-left {
      gap: 10px;
      
      .sidebar-toggle {
        font-size: 16px;
        padding: 5px;
      }
      
      h1 {
        font-size: 16px;
      }
    }
    
    .header-right {
      .user-dropdown {
        font-size: 14px;
        gap: 5px;
      }
    }
  }
  
  .admin-container {
    margin-top: 55px;
    min-height: calc(100vh - 55px);
  }
  
  .admin-sidebar {
    top: 55px;
    width: 64px;
    
    &.collapsed {
      width: 64px;
    }
    
    .admin-menu {
      .el-menu-item {
        height: 48px;
        line-height: 48px;
        font-size: 14px;
        
        i {
          font-size: 16px;
          margin-right: 8px;
        }
        
        span {
          font-size: 14px;
        }
      }
    }
  }
  
  .admin-main {
    margin-left: 64px;
    padding: 15px;
    
    &.expanded {
      margin-left: 64px;
    }
  }
}

// 触摸设备优化
@media (hover: none) and (pointer: coarse) {
  .admin-sidebar {
    .admin-menu {
      .el-menu-item {
        min-height: 56px;
        
        @media (max-width: 768px) {
          min-height: 52px;
        }
        
        @media (max-width: 480px) {
          min-height: 48px;
        }
      }
    }
  }
  
  .sidebar-toggle {
    min-height: 44px;
    min-width: 44px;
    display: flex;
    align-items: center;
    justify-content: center;
  }
}
</style>
