<template>
  <div class="admin-page">
    <div class="page-header">
      <div class="page-title">
        <i class="el-icon-video-camera page-icon"></i>
        视频管理
      </div>
    </div>
    
    <div class="page-content">
      <!-- 搜索区域 -->
      <div class="search-section">
        <el-form :inline="true" :model="searchForm" class="search-form">
          <div class="search-filters">
            <div class="search-item">
              <el-form-item label="标题">
                <el-input v-model="searchForm.title" placeholder="搜索视频标题" clearable />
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
                  <el-option label="禁用" :value="0" />
                  <el-option label="启用" :value="1" />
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
              <i class="el-icon-plus"></i> 新增视频
            </el-button>
          </div>
        </el-form>
      </div>
      
      <!-- 表格区域 -->
      <div class="table-section">
        <el-table 
          :data="videos" 
          style="width: 100%" 
          v-loading="loading"
          :max-height="500"
        >
          <el-table-column prop="id" label="ID" width="60" />
          <el-table-column prop="title" label="标题" width="180" show-overflow-tooltip />
          <el-table-column prop="description" label="描述" width="250" show-overflow-tooltip />
          <el-table-column label="封面图片" width="200">
            <template slot-scope="scope">
              <el-image 
                v-if="scope.row.coverImage"
                :src="getImageUrl(scope.row.coverImage)" 
                style="width: 120px; height: 60px; object-fit: cover;"
                :preview-src-list="[getImageUrl(scope.row.coverImage)]"
                fit="cover"
              />
              <span v-else class="no-image">无封面</span>
            </template>
          </el-table-column>
          <el-table-column prop="categoryName" label="分类" width="100" />
          <el-table-column prop="author" label="作者" width="80" />
          <el-table-column prop="duration" label="时长" width="80">
            <template slot-scope="scope">
              {{ formatDuration(scope.row.duration) }}
            </template>
          </el-table-column>
          <el-table-column prop="viewCount" label="播放次数" width="100" />
          <el-table-column prop="createTime" label="创建时间" width="180">
            <template slot-scope="scope">
              {{ formatDate(scope.row.createTime) }}
            </template>
          </el-table-column>
          <el-table-column prop="status" label="状态" width="80">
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
import videoApi from '@/api/modules/videoApi'
import categoryApi from '@/api/modules/categoryApi'

export default {
  name: 'VideoManagement',
  data() {
    return {
      loading: false,
      categories: [],
      searchForm: {
        title: '',
        categoryId: null,
        status: null
      },
      videos: [],
      pagination: {
        current: 1,
        size: 10,
        total: 0
      }
    }
  },

  mounted() {
    this.fetchVideos()
    this.fetchCategories()
  },
  
  methods: {
    // 获取视频列表
    async fetchVideos() {
      this.loading = true
      try {
        const response = await videoApi.getByPage(
          this.pagination.current,
          this.pagination.size,
          this.searchForm.title,
          this.searchForm.categoryId,
          this.searchForm.status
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
    
    // 格式化时长
    formatDuration(seconds) {
      if (!seconds) return '0:00'
      const minutes = Math.floor(seconds / 60)
      const remainingSeconds = seconds % 60
      return `${minutes}:${remainingSeconds.toString().padStart(2, '0')}`
    },

    // 获取图片URL
    getImageUrl(imagePath) {
      if (!imagePath) return ''
      if (imagePath.startsWith('http')) return imagePath
      
      // 确保URL以/api开头
      if (imagePath.startsWith('/file/download/')) {
        return `${window.location.origin}/api${imagePath}`
      }
      
      return `${window.location.origin}${imagePath}`
    },

    // 搜索
    handleSearch() {
      this.pagination.current = 1
      this.fetchVideos()
    },

    // 重置搜索
    resetSearch() {
      this.searchForm = {
        title: '',
        categoryId: null,
        status: null
      }
      this.pagination.current = 1
      this.fetchVideos()
    },

    // 分页改变
    handleCurrentChange(page) {
      this.pagination.current = page
      this.fetchVideos()
    },

    // 跳转到新增页面
    goToAdd() {
      this.$router.push('/admin/video/add')
    },

    // 跳转到编辑页面
    goToEdit(video) {
      this.$router.push(`/admin/video/edit/${video.id}`)
    },

    // 删除视频
    handleDelete(video) {
      this.$confirm(`确定要删除视频"${video.title}"吗？`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          await videoApi.delete(video.id)
          this.$message.success('删除成功')
          this.fetchVideos()
        } catch (error) {
          console.error('删除视频失败:', error)
          this.$message.error('删除视频失败')
        }
      }).catch(() => {
        // 用户取消删除
      })
    },

    // 状态切换
    async handleStatusChange(row) {
      try {
        await videoApi.updateStatus(row.id, row.status)
        this.$message.success('状态更新成功')
      } catch (error) {
        console.error('状态更新失败:', error)
        this.$message.error('状态更新失败')
        // 恢复原状态
        row.status = row.status === 1 ? 0 : 1
      }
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
