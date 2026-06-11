<template>
  <div class="article-detail">
    <Header />
    
    <div class="main-content">
      <div class="container">
        <div v-loading="loading" class="article-container">
          <!-- 文章头部 -->
          <div class="article-header">
            <h1 class="article-title">{{ article.title }}</h1>
            <div class="article-meta">
              <span class="author">作者：{{ article.author }}</span>
              <span class="time">发布时间：{{ formatDate(article.createTime) }}</span>
              <span class="category">分类：{{ article.categoryName || '未分类' }}</span>
              <span class="views">{{ article.viewCount || 0 }}次阅读</span>
            </div>
          </div>
          
          <!-- 封面图片 -->
          <div v-if="article.coverImage" class="article-cover">
            <img 
              :src="getImageUrl(article.coverImage)" 
              :alt="article.title"
              @error="handleImageError"
            >
          </div>
          
          <!-- 文章内容 -->
          <div v-if="!loading && article.id" class="article-content">
            <div v-if="article.summary || getSummary(article.content)" class="article-summary">
              <p>{{ article.summary || getSummary(article.content) }}</p>
            </div>
            <div class="article-body" v-html="article.content"></div>
          </div>
          
          <!-- 无数据提示 -->
          <div v-if="!loading && !article.id" class="no-data">
            <i class="el-icon-document"></i>
            <p>文章不存在或已被删除</p>
          </div>
          
          <!-- 评论区域 -->
          <div v-if="!loading && article.id" class="comments-section">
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
import articleApi from '@/api/modules/articleApi'
import commentApi from '@/api/modules/commentApi'
import { getImageUrl as getImageUrlUtil } from '@/utils/imageUtils'

export default {
  name: 'ArticleDetail',
  components: {
    Header
  },
  computed: {
    ...mapGetters(['isLoggedIn', 'currentUser'])
  },
  data() {
    return {
      loading: false,
      article: {
        id: null,
        title: '',
        content: '',
        summary: '',
        categoryId: null,
        categoryName: '',
        author: '',
        coverImage: '',
        viewCount: 0,
        status: 0,
        createTime: null,
        updateTime: null
      },
      comments: [],
      newComment: '',
      submitting: false
    }
  },
  
  mounted() {
    this.fetchArticle()
    this.fetchComments()
  },
  
  methods: {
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
    
    // 获取文章摘要
    getSummary(content) {
      if (!content) return ''
      // 移除HTML标签，获取纯文本
      const text = content.replace(/<[^>]+>/g, '')
      // 截取前150个字符
      return text.length > 150 ? text.substring(0, 150) + '...' : text
    },
    
    // 获取图片URL
    getImageUrl(imagePath) {
      if (!imagePath) return ''
      // 调用导入的工具函数
      return getImageUrlUtil(imagePath)
    },
    
    // 处理图片加载错误
    handleImageError(event) {
      console.warn('图片加载失败:', event.target.src)
      event.target.style.display = 'none'
    },
    // 获取文章详情
    async fetchArticle() {
      const articleId = this.$route.params.id
      if (!articleId) {
        this.$message.error('文章ID不存在')
        return
      }
      
      this.loading = true
      try {
        const response = await articleApi.getById(articleId)
        console.log('文章详情响应:', response)
        console.log('文章数据:', response.data)
        this.article = response.data
        

      } catch (error) {
        console.error('获取文章详情失败:', error)
        this.$message.error('获取文章详情失败')
      } finally {
        this.loading = false
      }
    },
    // 获取评论列表
    async fetchComments() {
      const articleId = this.$route.params.id
      if (!articleId) return
      
      try {
        const response = await commentApi.getByResource('article', articleId)
        this.comments = response.data || []
      } catch (error) {
        console.error('获取评论失败:', error)
      }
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
      const articleId = this.$route.params.id
      
      const comment = {
        content: this.newComment,
        userId: this.currentUser.id,
        userNickname: this.currentUser.nickname || this.currentUser.username,
        resourceType: 'article',
        resourceId: articleId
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
    }
  }
}
</script>

<style lang="scss" scoped>
.article-detail {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.main-content {
  padding: 40px 0;
}

.article-container {
  background: white;
  border-radius: 8px;
  padding: 40px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.article-header {
  text-align: center;
  margin-bottom: 40px;
  padding-bottom: 30px;
  border-bottom: 1px solid #eee;
  
  .article-title {
    color: #333;
    font-size: 32px;
    margin-bottom: 20px;
    line-height: 1.4;
  }
  
  .article-meta {
    color: #666;
    font-size: 14px;
    
    span {
      margin: 0 15px;
      
      &.author {
        color: #c41e3a;
      }
    }
  }
}

.article-cover {
  text-align: center;
  margin-bottom: 30px;
  
  img {
    max-width: 100%;
    height: auto;
    border-radius: 8px;
    box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
  }
}

.no-data {
  text-align: center;
  padding: 60px 20px;
  color: #999;
  
  i {
    font-size: 48px;
    margin-bottom: 20px;
    display: block;
  }
  
  p {
    font-size: 16px;
    margin: 0;
  }
}

.article-content {
  margin-bottom: 40px;
  
  .article-summary {
    background: #f8f9fa;
    padding: 20px;
    border-radius: 8px;
    margin-bottom: 30px;
    border-left: 4px solid #c41e3a;
    
    p {
      color: #666;
      font-size: 16px;
      line-height: 1.6;
      margin: 0;
      font-style: italic;
    }
  }
  
  .article-body {
    color: #333;
    line-height: 1.8;
    font-size: 16px;
    
    p {
      margin-bottom: 20px;
    }
  }
}

.comments-section {
  border-top: 1px solid #eee;
  padding-top: 30px;
  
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
  .article-container {
    padding: 20px;
  }
  
  .article-header .article-title {
    font-size: 24px;
  }
  
  .article-meta span {
    display: block;
    margin: 5px 0;
  }
}
</style>
