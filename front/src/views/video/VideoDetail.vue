<template>
  <div class="video-detail">
    <Header />
    
    <div class="main-content">
      <div class="container">
        <div class="video-container" v-loading="loading">
          <!-- 视频信息 -->
          <div class="video-info">
            <h1 class="video-title">{{ video.title }}</h1>
            <div class="video-meta">
              <span class="author">作者：{{ video.author || '未知' }}</span>
              <span class="views">{{ video.viewCount || 0 }}次观看</span>
              <span class="duration">时长：{{ formatDuration(video.duration) }}</span>
              <span class="category">分类：{{ video.categoryName || '未分类' }}</span>
              <span class="publish-time">发布时间：{{ formatDate(video.createTime) }}</span>
            </div>
            <div class="video-description">
              <h3>视频描述</h3>
              <p>{{ video.description || '暂无描述' }}</p>
            </div>
          </div>
          
          <!-- 视频播放器 -->
          <div class="video-player">
            <video 
              v-if="video.videoUrl" 
              :src="getVideoUrl(video.videoUrl)" 
              controls 
              style="width: 100%; height: 100%;"
              poster=""
            >
              您的浏览器不支持视频播放
            </video>
            <div v-else class="video-placeholder">
              <i class="el-icon-video-play"></i>
              <p>暂无视频</p>
            </div>
          </div>
          
          <!-- 评论区域 -->
          <div class="comments-section">
            <h3>评论 ({{ comments.length }})</h3>
            
            <!-- 发表评论 -->
            <div v-if="isLoggedIn" class="comment-form">
              <el-input
                v-model="newComment"
                type="textarea"
                :rows="3"
                placeholder="写下你的评论..."
              />
              <el-button type="primary" @click="submitComment" :loading="submitting">
                发表评论
              </el-button>
            </div>
            <div v-else class="login-tip">
              <p>请 <router-link to="/login">登录</router-link> 后发表评论</p>
            </div>
            
            <!-- 评论列表 -->
            <div class="comments-list">
              <div v-for="comment in comments" :key="comment.id" class="comment-item">
                <div class="comment-header">
                  <span class="comment-author">{{ comment.userNickname }}</span>
                  <span class="comment-time">{{ formatDate(comment.createTime) }}</span>
                </div>
                <div class="comment-content">
                  {{ comment.content }}
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import Header from '@/components/Header.vue'
import videoApi from '@/api/modules/videoApi'
import commentApi from '@/api/modules/commentApi'
import { getImageUrl } from '@/utils/imageUtils'

export default {
  name: 'VideoDetail',
  components: {
    Header
  },
  computed: {
    ...mapGetters(['isLoggedIn', 'currentUser'])
  },
  data() {
    return {
      video: {},
      comments: [],
      newComment: '',
      submitting: false,
      loading: false
    }
  },
  
  mounted() {
    this.fetchVideoDetail()
    this.fetchComments()
  },
  
  methods: {
    // 获取视频详情
    async fetchVideoDetail() {
      const videoId = this.$route.params.id
      if (!videoId) {
        this.$message.error('视频ID不存在')
        this.$router.push('/videos')
        return
      }
      
      this.loading = true
      try {
        const response = await videoApi.getById(videoId)
        this.video = response.data
        
        // 增加播放次数
        this.incrementViewCount(videoId)
      } catch (error) {
        console.error('获取视频详情失败:', error)
        this.$message.error('获取视频详情失败')
        this.$router.push('/videos')
      } finally {
        this.loading = false
      }
    },
    
    // 增加播放次数
    async incrementViewCount(videoId) {
      try {
        await videoApi.incrementViewCount(videoId)
      } catch (error) {
        console.error('增加播放次数失败:', error)
      }
    },

    // 获取评论列表
    async fetchComments() {
      const videoId = this.$route.params.id
      if (!videoId) return
      
      try {
        const response = await commentApi.getByResource('video', videoId)
        this.comments = response.data || []
      } catch (error) {
        console.error('获取评论失败:', error)
      }
    },
    formatDuration(seconds) {
      if (!seconds) return '0:00'
      const minutes = Math.floor(seconds / 60)
      const remainingSeconds = seconds % 60
      return `${minutes}:${remainingSeconds.toString().padStart(2, '0')}`
    },
    getCategoryName(category) {
      const categoryMap = {
        'lecture': '党史讲座',
        'story': '党史故事',
        'person': '党史人物'
      }
      return categoryMap[category] || '其他'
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
    submitComment() {
      if (!this.newComment.trim()) {
        this.$message.warning('请输入评论内容')
        return
      }
      
      if (!this.currentUser) {
        this.$message.error('用户信息获取失败，请重新登录')
        return
      }
      
      this.submitting = true
      const videoId = this.$route.params.id
      
      const comment = {
        content: this.newComment,
        userId: this.currentUser.id,
        userNickname: this.currentUser.nickname || this.currentUser.username,
        resourceType: 'video',
        resourceId: videoId
      }
      
      commentApi.add(comment).then(response => {
        if (response.code === 200) {
          this.$message.success('评论发表成功')
          this.newComment = ''
          // 重新获取评论列表
          this.fetchComments()
        } else {
          this.$message.error('评论发表失败')
        }
      }).catch(error => {
        console.error('评论发表失败:', error)
        this.$message.error('评论发表失败')
      }).finally(() => {
        this.submitting = false
      })
    },
    
    // 获取视频完整URL
    getVideoUrl(url) {
      if (!url) return ''
      if (url.startsWith('http')) return url
      return `${window.location.origin}/api${url}`
    },
    
    // 获取图片URL
    getImageUrl(imagePath) {
      return getImageUrl(imagePath)
    }
  }
}
</script>

<style lang="scss" scoped>
.video-detail {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.main-content {
  padding: 40px 0;
}

.video-container {
  background: white;
  border-radius: 8px;
  padding: 40px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.video-player {
  margin-bottom: 30px;
  
  .video-placeholder {
    height: 400px;
    background: #f8f9fa;
    border: 2px dashed #dee2e6;
    border-radius: 8px;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    
    i {
      font-size: 64px;
      color: #adb5bd;
      margin-bottom: 20px;
    }
    
    p {
      color: #6c757d;
      font-size: 18px;
      margin: 0;
    }
  }
}

.video-info {
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 1px solid #eee;
  
  .video-title {
    color: #333;
    font-size: 28px;
    margin-bottom: 20px;
    line-height: 1.4;
  }
  
  .video-meta {
    margin-bottom: 20px;
    
    span {
      color: #666;
      font-size: 14px;
      margin-right: 20px;
      
      &.author {
        color: #c41e3a;
      }
    }
  }
  
  .video-description {
    color: #666;
    line-height: 1.6;
    font-size: 16px;
    
    h3 {
      color: #333;
      font-size: 18px;
      margin-bottom: 10px;
    }
    
    p {
      margin: 0;
    }
  }
}

.comments-section {
  h3 {
    color: #333;
    margin-bottom: 20px;
  }
}

.comment-form {
  margin-bottom: 30px;
  
  .el-button {
    margin-top: 15px;
  }
}

.login-tip {
  text-align: center;
  padding: 20px;
  background: #f8f9fa;
  border-radius: 8px;
  margin-bottom: 30px;
  
  a {
    color: #c41e3a;
    text-decoration: none;
    
    &:hover {
      text-decoration: underline;
    }
  }
}

.comments-list {
  .comment-item {
    padding: 20px 0;
    border-bottom: 1px solid #f0f0f0;
    
    &:last-child {
      border-bottom: none;
    }
    
    .comment-header {
      margin-bottom: 10px;
      
      .comment-author {
        color: #c41e3a;
        font-weight: bold;
        margin-right: 15px;
      }
      
      .comment-time {
        color: #999;
        font-size: 12px;
      }
    }
    
    .comment-content {
      color: #333;
      line-height: 1.6;
    }
  }
}

@media (max-width: 768px) {
  .video-container {
    padding: 20px;
  }
  
  .video-info .video-title {
    font-size: 24px;
  }
  
  .video-meta span {
    display: block;
    margin: 5px 0;
  }
}
</style>
