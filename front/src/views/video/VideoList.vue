<template>
  <div class="video-list">
    <Header />
    
    <div class="main-content">
      <div class="container">
        <div class="page-header">
          <h1>党史视频</h1>
          <p>观看党史教育视频，重温光辉历程</p>
        </div>
        
        <!-- 搜索和筛选 -->
        <div class="search-section">
          <el-form :inline="true" :model="searchForm" class="search-form">
            <el-form-item label="关键词">
              <el-input v-model="searchForm.keyword" placeholder="搜索视频标题或内容" />
            </el-form-item>
            <el-form-item label="分类">
              <el-select v-model="searchForm.category" placeholder="选择分类" clearable>
                <el-option label="全部" :value="null" />
                <el-option
                  v-for="category in categories"
                  :key="category.id"
                  :label="category.name"
                  :value="category.id"
                />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleSearch">搜索</el-button>
              <el-button @click="resetSearch">重置</el-button>
            </el-form-item>
          </el-form>
        </div>
        
        <!-- 视频列表 -->
        <div v-loading="loading" class="videos-grid">
          <div 
            v-for="video in videos" 
            :key="video.id" 
            class="video-card"
            @click="goToVideo(video.id)"
          >
            <div class="video-cover">
              <img :src="getImageUrl(video.coverImage)" :alt="video.title">
              <div class="play-icon">
                <i class="el-icon-video-play"></i>
              </div>
              <div class="duration">{{ formatDuration(video.duration) }}</div>
            </div>
            <div class="video-content">
              <h3 class="video-title">{{ video.title }}</h3>
              <p class="video-summary">{{ video.description }}</p>
              <div class="video-meta">
                <span class="author">{{ video.author }}</span>
                <span class="views">{{ video.viewCount || 0 }}次观看</span>
                <span class="category">{{ getCategoryName(video.categoryId) }}</span>
              </div>
            </div>
          </div>
        </div>
        
        <!-- 分页 -->
        <div class="pagination">
          <el-pagination
            @current-change="handleCurrentChange"
            :current-page="pagination.current"
            :page-size="pagination.size"
            layout="total, prev, pager, next, jumper"
            :total="pagination.total"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import Header from '@/components/Header.vue'
import videoApi from '@/api/modules/videoApi'
import categoryApi from '@/api/modules/categoryApi'
import { getImageUrl } from '@/utils/imageUtils'

export default {
  name: 'VideoList',
  components: {
    Header
  },
  data() {
    return {
      loading: false,
      searchForm: {
        keyword: '',
        category: null
      },
      categories: [],
      videos: [],
      pagination: {
        current: 1,
        size: 12,
        total: 0
      }
    }
  },
  
  mounted() {
    this.fetchCategories()
    this.fetchVideos()
  },
  
  methods: {
    // 获取分类列表
    async fetchCategories() {
      try {
        const response = await categoryApi.getAll()
        // 只显示视频类型的分类
        this.categories = response.data.filter(category => category.type === 'video')
      } catch (error) {
        console.error('获取分类列表失败:', error)
      }
    },
    
    // 获取视频列表
    async fetchVideos() {
      this.loading = true
      try {
        const response = await videoApi.getByPage(
          this.pagination.current,
          this.pagination.size,
          this.searchForm.keyword,
          this.searchForm.category,
          1 // 只显示已发布的视频
        )
        this.videos = response.data.videos
        this.pagination.total = response.data.total
        this.pagination.current = response.data.pageNum
        this.pagination.size = response.data.pageSize
      } catch (error) {
        console.error('获取视频列表失败:', error)
        this.$message.error('获取视频列表失败')
      } finally {
        this.loading = false
      }
    },
    
    // 搜索
    handleSearch() {
      this.pagination.current = 1
      this.fetchVideos()
    },
    
    // 重置搜索
    resetSearch() {
      this.searchForm = {
        keyword: '',
        category: null
      }
      this.pagination.current = 1
      this.fetchVideos()
    },
    
    // 分页改变
    handleCurrentChange(page) {
      this.pagination.current = page
      this.fetchVideos()
    },
    
    // 跳转到视频详情
    goToVideo(id) {
      this.$router.push(`/video/${id}`)
    },
    
    // 格式化时长
    formatDuration(seconds) {
      if (!seconds) return '0:00'
      const minutes = Math.floor(seconds / 60)
      const remainingSeconds = seconds % 60
      return `${minutes}:${remainingSeconds.toString().padStart(2, '0')}`
    },
    
    // 获取分类名称
    getCategoryName(categoryId) {
      if (!categoryId) return '其他'
      const category = this.categories.find(cat => cat.id === categoryId)
      return category ? category.name : '其他'
    },
    
    // 获取图片URL
    getImageUrl(imagePath) {
      return getImageUrl(imagePath)
    }
  }
}
</script>

<style lang="scss" scoped>
.video-list {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.main-content {
  padding: 40px 0;
}

.page-header {
  text-align: center;
  margin-bottom: 40px;
  
  h1 {
    color: #333;
    font-size: 32px;
    margin-bottom: 10px;
  }
  
  p {
    color: #666;
    font-size: 16px;
    margin: 0;
  }
}

.search-section {
  background: white;
  padding: 20px;
  border-radius: 8px;
  margin-bottom: 30px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.videos-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 30px;
  margin-bottom: 40px;
}

.video-card {
  background: white;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
  cursor: pointer;
  
  &:hover {
    transform: translateY(-5px);
    box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
  }
  
  .video-cover {
    position: relative;
    height: 200px;
    overflow: hidden;
    
    img {
      width: 100%;
      height: 100%;
      object-fit: cover;
      transition: transform 0.3s;
    }
    
    .play-icon {
      position: absolute;
      top: 50%;
      left: 50%;
      transform: translate(-50%, -50%);
      width: 60px;
      height: 60px;
      background: rgba(196, 30, 58, 0.9);
      border-radius: 50%;
      display: flex;
      align-items: center;
      justify-content: center;
      color: white;
      font-size: 24px;
    }
    
    .duration {
      position: absolute;
      bottom: 10px;
      right: 10px;
      background: rgba(0, 0, 0, 0.7);
      color: white;
      padding: 4px 8px;
      border-radius: 4px;
      font-size: 12px;
    }
  }
  
  .video-content {
    padding: 20px;
  }
  
  .video-title {
    font-size: 18px;
    font-weight: bold;
    color: #333;
    margin-bottom: 10px;
    line-height: 1.4;
    display: -webkit-box;
    -webkit-line-clamp: 2;
    -webkit-box-orient: vertical;
    overflow: hidden;
  }
  
  .video-summary {
    color: #666;
    line-height: 1.6;
    margin-bottom: 15px;
    display: -webkit-box;
    -webkit-line-clamp: 3;
    -webkit-box-orient: vertical;
    overflow: hidden;
  }
  
  .video-meta {
    display: flex;
    justify-content: space-between;
    align-items: center;
    font-size: 14px;
    color: #999;
    
    .author {
      color: #c41e3a;
    }
    
    .category {
      background: #f0f0f0;
      padding: 2px 8px;
      border-radius: 4px;
      font-size: 12px;
    }
  }
}

.pagination {
  text-align: center;
}

@media (max-width: 768px) {
  .videos-grid {
    grid-template-columns: 1fr;
    gap: 20px;
  }
  
  .page-header h1 {
    font-size: 24px;
  }
}
</style>
