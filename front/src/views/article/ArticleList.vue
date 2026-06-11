<template>
  <div class="article-list">
    <Header />
    
    <div class="main-content">
      <div class="container">
        <div class="page-header">
          <h1>党史文章</h1>
          <p>深入学习党史，传承红色基因</p>
        </div>
        
        <!-- 搜索和筛选 -->
        <div class="search-section">
          <el-form :inline="true" :model="searchForm" class="search-form">
            <el-form-item label="关键词">
              <el-input v-model="searchForm.keyword" placeholder="搜索文章标题或内容" />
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
        
        <!-- 文章列表 -->
        <div v-loading="loading" class="articles-grid">
          <div v-if="articles.length === 0 && !loading" class="no-data">
            <i class="el-icon-document"></i>
            <p>暂无文章数据</p>
          </div>
          <div 
            v-for="article in articles" 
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
                 <span class="category">{{ article.categoryName }}</span>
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
import articleApi from '@/api/modules/articleApi'
import categoryApi from '@/api/modules/categoryApi'
import { getImageUrl } from '@/utils/imageUtils'

export default {
  name: 'ArticleList',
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
      articles: [],
      pagination: {
        current: 1,
        size: 12,
        total: 0
      }
    }
  },
  
  mounted() {
    this.fetchCategories()
    this.fetchArticles()
  },
  
  methods: {
    // 获取分类列表
    async fetchCategories() {
      try {
        const response = await categoryApi.getAll()
        // 只显示文章类型的分类
        this.categories = response.data.filter(category => category.type === 'article')
      } catch (error) {
        console.error('获取分类列表失败:', error)
      }
    },
    
    // 获取文章列表
    async fetchArticles() {
      this.loading = true
      try {
        const response = await articleApi.getByPage(
          this.pagination.current,
          this.pagination.size,
          this.searchForm.keyword,
          this.searchForm.category,
          1 // 只显示已发布的文章
        )
        this.articles = response.data.articles
        this.pagination.total = response.data.total
        this.pagination.current = response.data.pageNum
        this.pagination.size = response.data.pageSize
      } catch (error) {
        console.error('获取文章列表失败:', error)
        this.$message.error('获取文章列表失败')
      } finally {
        this.loading = false
      }
    },
    
    // 搜索
    handleSearch() {
      this.pagination.current = 1
      this.fetchArticles()
    },
    
    // 重置搜索
    resetSearch() {
      this.searchForm = {
        keyword: '',
        category: null
      }
      this.pagination.current = 1
      this.fetchArticles()
    },
    
    // 分页改变
    handleCurrentChange(page) {
      this.pagination.current = page
      this.fetchArticles()
    },
    
    // 跳转到文章详情
    goToArticle(id) {
      this.$router.push(`/article/${id}`)
    },
    
    // 格式化日期
    formatDate(date) {
      if (!date) return '-'
      const d = new Date(date)
      if (isNaN(d.getTime())) return '-'
      
      const year = d.getFullYear()
      const month = String(d.getMonth() + 1).padStart(2, '0')
      const day = String(d.getDate()).padStart(2, '0')
      const hours = String(d.getHours()).padStart(2, '0')
      const minutes = String(d.getMinutes()).padStart(2, '0')
      
      return `${year}-${month}-${day} ${hours}:${minutes}`
    },
    
    // 获取文章摘要
    getSummary(content) {
      if (!content) return '暂无内容'
      // 移除HTML标签，获取纯文本
      const text = content.replace(/<[^>]+>/g, '')
      // 截取前100个字符
      return text.length > 100 ? text.substring(0, 100) + '...' : text
    },
    
    // 获取图片URL
    getImageUrl(imagePath) {
      return getImageUrl(imagePath)
    }
  }
}
</script>

<style lang="scss" scoped>
.article-list {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.main-content {
  padding: 40px 0;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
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

.articles-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 30px;
  margin-bottom: 40px;
  min-height: 400px;
}

.no-data {
  grid-column: 1 / -1;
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

.article-card {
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
  
  .article-cover {
    height: 200px;
    overflow: hidden;
    position: relative;
    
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
  }
  
  .article-content {
    padding: 20px;
  }
  
  .article-title {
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
  
  .article-summary {
    color: #666;
    line-height: 1.6;
    margin-bottom: 15px;
    display: -webkit-box;
    -webkit-line-clamp: 3;
    -webkit-box-orient: vertical;
    overflow: hidden;
  }
  
  .article-meta {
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
  .articles-grid {
    grid-template-columns: 1fr;
    gap: 20px;
  }
  
  .page-header h1 {
    font-size: 24px;
  }
  
  .container {
    padding: 0 15px;
  }
}
</style>
