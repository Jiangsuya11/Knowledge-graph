<template>
  <div class="admin-page">
    <div class="page-header">
      <div class="page-title">
        <i class="el-icon-document page-icon"></i>
        文章管理
      </div>
    </div>
    
    <div class="page-content">
      <!-- 搜索区域 -->
      <div class="search-section">
        <el-form :inline="true" :model="searchForm" class="search-form">
          <div class="search-filters">
            <div class="search-item">
              <el-form-item label="标题">
                <el-input v-model="searchForm.title" placeholder="请输入文章标题" clearable />
              </el-form-item>
            </div>
            <div class="search-item">
              <el-form-item label="分类">
                <el-select v-model="searchForm.categoryId" placeholder="请选择分类" clearable>
                  <el-option label="全部" :value="null" />
                  <el-option
                    v-for="category in categories"
                    :key="category.id"
                    :label="category.name"
                    :value="category.id"
                  />
                </el-select>
              </el-form-item>
            </div>
            <div class="search-item">
              <el-form-item label="状态">
                <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
                  <el-option label="全部" :value="null" />
                  <el-option label="草稿" :value="0" />
                  <el-option label="已发布" :value="1" />
                </el-select>
              </el-form-item>
            </div>
            <el-button type="info" @click="handleSearch">
              <i class="el-icon-search"></i> 搜索
            </el-button>
            <el-button @click="resetSearch">
              <i class="el-icon-refresh"></i> 重置
            </el-button>
          </div>
          <div class="search-actions">
            <el-button type="success" @click="goToAdd">
              <i class="el-icon-plus"></i> 新增文章
            </el-button>
          </div>
        </el-form>
      </div>
      
      <!-- 表格区域 -->
      <div class="table-section">
        <el-table :data="articles" style="width: 100%" v-loading="loading">
          <el-table-column prop="id" label="ID" width="80" />
          <el-table-column prop="title" label="标题" min-width="200" />
          <el-table-column prop="summary" label="摘要" min-width="300" show-overflow-tooltip />
          <el-table-column label="封面图片" width="120">
            <template slot-scope="scope">
              <el-image 
                v-if="scope.row.coverImage"
                :src="getImageUrl(scope.row.coverImage)" 
                style="width: 80px; height: 50px; object-fit: cover;"
                :preview-src-list="[getImageUrl(scope.row.coverImage)]"
                fit="cover"
              />
              <span v-else class="no-image">无封面</span>
            </template>
          </el-table-column>
          <el-table-column prop="categoryName" label="分类" width="120" />
          <el-table-column prop="author" label="作者" width="120" />
          <el-table-column label="创建时间" width="180">
            <template slot-scope="scope">
              {{ formatDate(scope.row.createTime) }}
            </template>
          </el-table-column>
          <el-table-column prop="status" label="状态" width="100">
            <template slot-scope="scope">
              <el-switch
                v-model="scope.row.status"
                :active-value="1"
                :inactive-value="0"
                @change="handleStatusChange(scope.row)"
              />
            </template>
          </el-table-column>
          <el-table-column label="操作" width="200" fixed="right">
            <template slot-scope="scope">
              <el-button size="mini" type="primary" @click="goToEdit(scope.row)">
                <i class="el-icon-edit"></i> 编辑
              </el-button>
              <el-button size="mini" type="danger" @click="handleDelete(scope.row)">
                <i class="el-icon-delete"></i> 删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        
        <!-- 分页 -->
        <div class="pagination-section">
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
import articleApi from '@/api/modules/articleApi'
import categoryApi from '@/api/modules/categoryApi'
import { getImageUrl } from '@/utils/imageUtils'

export default {
  name: 'ArticleManagement',
  data() {
    return {
      loading: false,
      categories: [],
      searchForm: {
        title: '',
        categoryId: null,
        status: null
      },
      articles: [],
      pagination: {
        current: 1,
        size: 10,
        total: 0
      }
    }
  },

  mounted() {
    this.fetchArticles()
    this.fetchCategories()
  },
  methods: {
    // 获取文章列表
    async fetchArticles() {
      this.loading = true
      try {
        const response = await articleApi.getByPage(
          this.pagination.current,
          this.pagination.size,
          this.searchForm.title,
          this.searchForm.categoryId,
          this.searchForm.status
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
    
    // 格式化日期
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

    // 搜索
    handleSearch() {
      this.pagination.current = 1
      this.fetchArticles()
    },

    // 重置搜索
    resetSearch() {
      this.searchForm = {
        title: '',
        categoryId: null,
        status: null
      }
      this.pagination.current = 1
      this.fetchArticles()
    },

         // 跳转到新增文章页面
     goToAdd() {
       this.$router.push('/admin/article/add')
     },

     // 跳转到编辑文章页面
     goToEdit(row) {
       this.$router.push(`/admin/article/edit/${row.id}`)
     },

    // 删除文章
    async handleDelete(row) {
      this.$confirm('确定要删除这篇文章吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          await articleApi.delete(row.id)
          this.$message.success('删除成功')
          this.fetchArticles()
        } catch (error) {
          console.error('删除失败:', error)
          this.$message.error('删除失败')
        }
      })
    },

    // 状态切换
    async handleStatusChange(row) {
      try {
        await articleApi.updateStatus(row.id, row.status)
        this.$message.success('状态更新成功')
      } catch (error) {
        console.error('状态更新失败:', error)
        this.$message.error('状态更新失败')
        // 恢复原状态
        row.status = row.status === 1 ? 0 : 1
      }
    },

    // 分页改变
    handleCurrentChange(page) {
      this.pagination.current = page
      this.fetchArticles()
    },

    // 获取图片完整URL
    getImageUrl(imagePath) {
      return getImageUrl(imagePath)
    }

    
  }
}
</script>

<style lang="scss" scoped>
@import '@/styles/admin-common.scss';

.no-image {
  color: #999;
  font-size: 12px;
}
</style>
