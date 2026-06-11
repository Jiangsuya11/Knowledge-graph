<template>
  <div class="dashboard" v-loading="loading">
    <div class="dashboard-header">
      <h2>系统概览</h2>
      <p>欢迎使用党建知识图谱系统管理后台</p>
      <el-button type="primary" size="small" @click="refreshData" :loading="loading">
        <i class="el-icon-refresh"></i> 刷新数据
      </el-button>
    </div>
    
    <!-- 统计卡片 -->
    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon">
          <i class="el-icon-document"></i>
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ stats.articles }}</div>
          <div class="stat-label">文章总数</div>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon">
          <i class="el-icon-video-camera"></i>
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ stats.videos }}</div>
          <div class="stat-label">视频总数</div>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon">
          <i class="el-icon-user"></i>
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ stats.users }}</div>
          <div class="stat-label">用户总数</div>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon">
          <i class="el-icon-chat-dot-round"></i>
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ stats.comments }}</div>
          <div class="stat-label">评论总数</div>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon">
          <i class="el-icon-collection-tag"></i>
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ stats.categories }}</div>
          <div class="stat-label">分类总数</div>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon">
          <i class="el-icon-picture"></i>
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ stats.banners }}</div>
          <div class="stat-label">轮播图总数</div>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon">
          <i class="el-icon-share"></i>
        </div>
        <div class="stat-content">
          <div class="stat-number">{{ stats.knowledgeGraphs }}</div>
          <div class="stat-label">知识图谱总数</div>
        </div>
      </div>
    </div>
    
    <!-- 快速操作区域 -->
    <div class="quick-actions">
      <h3>快速操作</h3>
      <div class="action-buttons">
        <el-button type="primary" @click="$router.push('/admin/articles')">
          <i class="el-icon-document"></i> 管理文章
        </el-button>
        <el-button type="success" @click="$router.push('/admin/videos')">
          <i class="el-icon-video-camera"></i> 管理视频
        </el-button>
        <el-button type="warning" @click="$router.push('/admin/categories')">
          <i class="el-icon-collection-tag"></i> 管理分类
        </el-button>
        <el-button type="info" @click="$router.push('/admin/users')">
          <i class="el-icon-user"></i> 管理用户
        </el-button>
        <el-button type="danger" @click="$router.push('/admin/comments')">
          <i class="el-icon-chat-dot-round"></i> 管理评论
        </el-button>
        <el-button @click="$router.push('/admin/banners')">
          <i class="el-icon-picture"></i> 管理轮播图
        </el-button>
        <el-button type="success" @click="$router.push('/admin/knowledge-graph')">
          <i class="el-icon-share"></i> 管理知识图谱
        </el-button>
      </div>
    </div>

    <!-- 图表区域 -->
    <div class="charts-section">
      <div class="chart-container">
        <h3>最近7天访问统计</h3>
        <div class="chart-placeholder">
          <i class="el-icon-data-analysis"></i>
          <p>访问统计图表</p>
        </div>
      </div>
      
      <div class="chart-container">
        <h3>内容分类分布</h3>
        <div class="chart-placeholder">
          <i class="el-icon-pie-chart"></i>
          <p>分类分布图表</p>
        </div>
      </div>
    </div>
    
    <!-- 最近活动 -->
    <div class="recent-activities">
      <h3>最近活动</h3>
      <el-table :data="recentActivities" style="width: 100%">
        <el-table-column prop="time" label="时间" width="180" />
        <el-table-column prop="action" label="操作" />
        <el-table-column prop="user" label="用户" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === '成功' ? 'success' : 'danger'">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script>
import articleApi from '@/api/modules/articleApi'
import videoApi from '@/api/modules/videoApi'
import userApi from '@/api/modules/userApi'
import commentApi from '@/api/modules/commentApi'
import categoryApi from '@/api/modules/categoryApi'
import { bannerApi } from '@/api/modules/bannerApi'
import knowledgeGraphApi from '@/api/modules/knowledgeGraphApi'

export default {
  name: 'Dashboard',
  data() {
    return {
      loading: false,
      stats: {
        articles: 0,
        videos: 0,
        users: 0,
        comments: 0,
        categories: 0,
        banners: 0,
        knowledgeGraphs: 0
      },
      recentActivities: [
        {
          id: 1,
          time: '2025-01-22 14:30',
          action: '新增文章《党建知识图谱系统介绍》',
          user: 'admin',
          status: '成功'
        },
        {
          id: 2,
          time: '2025-01-22 13:15',
          action: '上传视频《党史专题讲座第一讲》',
          user: 'admin',
          status: '成功'
        },
        {
          id: 3,
          time: '2025-01-22 12:00',
          action: '用户 user123 注册成功',
          user: 'system',
          status: '成功'
        },
        {
          id: 4,
          time: '2025-01-22 11:45',
          action: '更新轮播图排序',
          user: 'admin',
          status: '成功'
        },
        {
          id: 5,
          time: '2025-01-22 10:30',
          action: '新增分类《政策宣讲》',
          user: 'admin',
          status: '成功'
        }
      ]
    }
  },
  
  mounted() {
    this.fetchDashboardData()
  },
  
  methods: {
    async fetchDashboardData() {
      this.loading = true
      try {
        // 并行获取各项统计数据
        const [articlesRes, videosRes, usersRes, commentsRes, categoriesRes, bannersRes, knowledgeGraphsRes] = await Promise.all([
          articleApi.getCount(),
          videoApi.getCount(),
          userApi.getCount(),
          commentApi.getCount(),
          categoryApi.getCount(),
          bannerApi.getCount(),
          knowledgeGraphApi.getCount()
        ])
        
        // 更新统计数据
        if (articlesRes.code === 200) this.stats.articles = articlesRes.data || 0
        if (videosRes.code === 200) this.stats.videos = videosRes.data || 0
        if (usersRes.code === 200) this.stats.users = usersRes.data || 0
        if (commentsRes.code === 200) this.stats.comments = commentsRes.data || 0
        if (categoriesRes.code === 200) this.stats.categories = categoriesRes.data || 0
        if (bannersRes.code === 200) this.stats.banners = bannersRes.data || 0
        if (knowledgeGraphsRes.code === 200) this.stats.knowledgeGraphs = knowledgeGraphsRes.data || 0
        
        this.recentActivities = [
          {
            time: new Date().toLocaleString(),
            action: '系统启动',
            user: 'system',
            status: '成功'
          }
        ]
        
      } catch (error) {
        console.error('获取仪表盘数据失败:', error)
        this.$message.error('获取数据失败')
      } finally {
        this.loading = false
      }
    },
    
    // 刷新数据
    refreshData() {
      this.fetchDashboardData()
    }
  }
}
</script>

<style lang="scss" scoped>
.dashboard {
  .dashboard-header {
    text-align: center;
    margin-bottom: 30px;
    
    h2 {
      color: #333;
      font-size: 24px;
      margin-bottom: 10px;
    }
    
    p {
      color: #666;
      margin: 0;
    }
  }
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.stat-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  
  .stat-icon {
    width: 60px;
    height: 60px;
    border-radius: 50%;
    background: linear-gradient(135deg, #c41e3a, #8b0000);
    display: flex;
    align-items: center;
    justify-content: center;
    margin-right: 20px;
    
    i {
      font-size: 24px;
      color: white;
    }
  }
  
  .stat-content {
    .stat-number {
      font-size: 28px;
      font-weight: bold;
      color: #333;
      margin-bottom: 5px;
    }
    
    .stat-label {
      color: #666;
      font-size: 14px;
    }
  }
}

.quick-actions {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  margin-bottom: 30px;
  
  h3 {
    color: #333;
    margin-bottom: 20px;
    font-size: 18px;
  }
  
  .action-buttons {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
    gap: 15px;
    
    .el-button {
      height: 50px;
      font-size: 14px;
      
      i {
        margin-right: 8px;
      }
    }
  }
}

.charts-section {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.chart-container {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  
  h3 {
    color: #333;
    margin-bottom: 20px;
    font-size: 18px;
  }
  
  .chart-placeholder {
    height: 200px;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    background: #f8f9fa;
    border-radius: 4px;
    border: 2px dashed #dee2e6;
    
    i {
      font-size: 48px;
      color: #adb5bd;
      margin-bottom: 10px;
    }
    
    p {
      color: #6c757d;
      margin: 0;
    }
  }
}

.recent-activities {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  
  h3 {
    color: #333;
    margin-bottom: 20px;
    font-size: 18px;
  }
}

@media (max-width: 768px) {
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
    gap: 15px;
  }
  
  .quick-actions .action-buttons {
    grid-template-columns: repeat(2, 1fr);
    gap: 10px;
  }
  
  .charts-section {
    grid-template-columns: 1fr;
    gap: 15px;
  }
  
  .stat-card {
    padding: 15px;
    
    .stat-icon {
      width: 50px;
      height: 50px;
      margin-right: 15px;
      
      i {
        font-size: 20px;
      }
    }
    
    .stat-content .stat-number {
      font-size: 24px;
    }
  }
}
</style>
