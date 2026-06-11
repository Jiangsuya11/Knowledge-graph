<template>
  <div class="home">
    <Header />
    <Banner />
    
    <div class="main-content">
      <div class="container">
        <!-- 文章区域 -->
        <section class="section articles-section">
          <div class="section-header">
            <h2 class="section-title">最新文章</h2>
            <router-link to="/articles" class="view-more">查看更多</router-link>
          </div>
          <div class="articles-grid">
            <div 
              v-for="article in latestArticles" 
              :key="article.id" 
              class="article-card"
              @click="goToArticle(article.id)"
            >
              <div class="article-cover">
                <img 
                  v-if="article.coverImage" 
                  :src="getImageUrl(article.coverImage)" 
                  :alt="article.title"
                >
                <div v-else class="no-cover">
                  <i class="el-icon-picture-outline"></i>
                </div>
              </div>
                             <div class="article-content">
                 <h3 class="article-title">{{ article.title }}</h3>
                 <p class="article-summary">{{ article.summary || getSummary(article.content) }}</p>
                 <div class="article-meta">
                   <span class="author">{{ article.author }}</span>
                   <span class="time">{{ formatDate(article.createTime) }}</span>
                 </div>
               </div>
            </div>
          </div>
        </section>
        
        <!-- 视频区域 -->
        <section class="section videos-section">
          <div class="section-header">
            <h2 class="section-title">最新视频</h2>
            <router-link to="/videos" class="view-more">查看更多</router-link>
          </div>
          <div class="videos-grid">
            <div 
              v-for="video in latestVideos" 
              :key="video.id" 
              class="video-card"
              @click="goToVideo(video.id)"
            >
              <div class="video-cover">
                <img 
                  v-if="video.coverImage" 
                  :src="getImageUrl(video.coverImage)" 
                  :alt="video.title"
                >
                <div v-else class="no-cover">
                  <i class="el-icon-picture-outline"></i>
                </div>
                <div class="play-icon">
                  <i class="el-icon-video-play"></i>
                </div>
                <div class="duration">{{ formatDuration(video.duration) }}</div>
              </div>
              <div class="video-content">
                <h3 class="video-title">{{ video.title }}</h3>
                <p class="video-summary">{{ video.description || '暂无描述' }}</p>
                <div class="video-meta">
                  <span class="author">{{ video.author }}</span>
                  <span class="views">{{ video.viewCount }}次观看</span>
                </div>
              </div>
            </div>
          </div>
        </section>
      </div>
    </div>
  </div>
</template>

<script>
import Header from '@/components/Header.vue'
import Banner from '@/components/Banner.vue'
import articleApi from '@/api/modules/articleApi'
import videoApi from '@/api/modules/videoApi'
import { getImageUrl } from '@/utils/imageUtils'

export default {
  name: 'Home',
  components: {
    Header,
    Banner
  },
  data() {
    return {
      loading: false,
      latestArticles: [],
      latestVideos: []
    }
  },
  
  mounted() {
    this.fetchLatestArticles()
    this.fetchLatestVideos()
  },
  
  methods: {
    async fetchLatestArticles() {
      try {
        const response = await articleApi.getLatestArticles(3)
        this.latestArticles = response.data
      } catch (error) {
        console.error('获取最新文章失败:', error)
      }
    },

    async fetchLatestVideos() {
      try {
        const response = await videoApi.getLatestVideos(3)
        this.latestVideos = response.data
      } catch (error) {
        console.error('获取最新视频失败:', error)
      }
    },
    
    goToArticle(id) {
      this.$router.push(`/article/${id}`)
    },
    goToVideo(id) {
      this.$router.push(`/video/${id}`)
    },
    formatDate(dateStr) {
      if (!dateStr) return '-'
      const date = new Date(dateStr)
      if (isNaN(date.getTime())) return '-'
      
      const year = date.getFullYear()
      const month = String(date.getMonth() + 1).padStart(2, '0')
      const day = String(date.getDate()).padStart(2, '0')
      const hours = String(date.getHours()).padStart(2, '0')
      const minutes = String(date.getMinutes()).padStart(2, '0')
      
      return `${year}-${month}-${day} ${hours}:${minutes}`
    },
    formatDuration(seconds) {
      const minutes = Math.floor(seconds / 60)
      const remainingSeconds = seconds % 60
      return `${minutes}:${remainingSeconds.toString().padStart(2, '0')}`
    },
    
    getSummary(content) {
      if (!content) return '暂无内容'
      const text = content.replace(/<[^>]+>/g, '')
      return text.length > 80 ? text.substring(0, 80) + '...' : text
    },
    
    getImageUrl(imagePath) {
      return getImageUrl(imagePath)
    }
  }
}
</script>

<style lang="scss" scoped>
.home {
  min-height: 100vh;
}

.main-content {
  padding: 40px 0;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.section {
  margin-bottom: 60px;
  
  .section-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 30px;
    
    .section-title {
      font-size: 28px;
      font-weight: bold;
      color: #333;
      margin: 0;
    }
    
    .view-more {
      color: #c41e3a;
      text-decoration: none;
      font-size: 16px;
      transition: color 0.3s;
      
      &:hover {
        color: #8b0000;
      }
    }
  }
}

.articles-grid,
.videos-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 30px;
}

.article-card,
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
  
  .article-cover,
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
    
    .no-cover {
      width: 100%;
      height: 100%;
      display: flex;
      align-items: center;
      justify-content: center;
      background: #f0f0f0;
      color: #999;
      
      i {
        font-size: 48px;
      }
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
  
  .article-content,
  .video-content {
    padding: 20px;
  }
  
  .article-title,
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
  
  .article-summary,
  .video-summary {
    color: #666;
    line-height: 1.6;
    margin-bottom: 15px;
    display: -webkit-box;
    -webkit-line-clamp: 3;
    -webkit-box-orient: vertical;
    overflow: hidden;
  }
  
  .article-meta,
  .video-meta {
    display: flex;
    justify-content: space-between;
    align-items: center;
    font-size: 14px;
    color: #999;
    
    .author {
      color: #c41e3a;
    }
  }
}

@media (max-width: 768px) {
  .container {
    padding: 0 15px;
  }
  
  .section .section-header .section-title {
    font-size: 24px;
  }
  
  .articles-grid,
  .videos-grid {
    grid-template-columns: 1fr;
    gap: 20px;
  }
}
</style>
