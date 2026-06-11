<template>
  <div class="admin-page">
    <div class="page-header">
      <div class="page-title">
        <i class="el-icon-chat-dot-round page-icon"></i>
        评论管理
      </div>
    </div>
    
    <div class="page-content">
      <!-- 搜索区域 -->
      <div class="search-section">
        <el-form :model="searchForm" :inline="true" class="search-form">
          <div class="search-filters">
            <div class="search-item">
              <el-form-item label="评论内容">
                <el-input 
                  v-model="searchForm.content" 
                  placeholder="搜索评论内容" 
                  clearable
                  style="width: 200px;"
                />
              </el-form-item>
            </div>
            <div class="search-item">
              <el-form-item label="资源类型">
                <el-select v-model="searchForm.resourceType" placeholder="全部" clearable style="width: 120px;">
                  <el-option label="全部" value="" />
                  <el-option label="文章" value="article" />
                  <el-option label="视频" value="video" />
                </el-select>
              </el-form-item>
            </div>
            <div class="search-item">
              <el-form-item label="状态">
                <el-select v-model="searchForm.status" placeholder="全部" clearable style="width: 120px;">
                  <el-option label="全部" value="" />
                  <el-option label="启用" :value="1" />
                  <el-option label="禁用" :value="0" />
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
        </el-form>
      </div>
      
      <!-- 表格区域 -->
      <div class="table-section">
        <el-table 
          :data="comments" 
          style="width: 100%" 
          v-loading="loading"
          :max-height="500"
        >
          <el-table-column prop="id" label="ID" width="60" />
          <el-table-column prop="content" label="评论内容" width="400" show-overflow-tooltip />
          <el-table-column prop="userNickname" label="用户昵称" width="120" />
          <el-table-column prop="resourceType" label="资源类型" width="100">
            <template slot-scope="scope">
              <el-tag :type="scope.row.resourceType === 'article' ? 'success' : 'warning'">
                {{ scope.row.resourceType === 'article' ? '文章' : '视频' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="resourceTitle" label="资源标题" width="400" show-overflow-tooltip />
          <el-table-column label="创建时间" width="150">
            <template slot-scope="scope">
              {{ formatDate(scope.row.createTime) }}
            </template>
          </el-table-column>
          <el-table-column label="状态" width="100">
            <template slot-scope="scope">
              <el-switch
                v-model="scope.row.status"
                :active-value="1"
                :inactive-value="0"
                @change="handleStatusChange(scope.row)"
              />
            </template>
          </el-table-column>
          <el-table-column label="操作" width="100" fixed="right">
            <template slot-scope="scope">
              <el-button 
                size="mini" 
                type="danger" 
                @click="handleDelete(scope.row)"
              >
                <i class="el-icon-delete"></i> 删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        
        <!-- 分页 -->
        <div class="pagination-section">
          <el-pagination
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
            :current-page="pagination.pageNum"
            :page-sizes="[10, 20, 50, 100]"
            :page-size="pagination.pageSize"
            layout="total, sizes, prev, pager, next, jumper"
            :total="pagination.total"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import commentApi from '@/api/modules/commentApi'

export default {
  name: 'CommentManagement',
  data() {
    return {
      loading: false,
      comments: [],
      searchForm: {
        content: '',
        resourceType: '',
        status: null
      },
      pagination: {
        pageNum: 1,
        pageSize: 10,
        total: 0
      }
    }
  },

  mounted() {
    this.fetchComments()
  },

  methods: {
    // 获取评论列表
    async fetchComments() {
      this.loading = true
      try {
        const response = await commentApi.getByPageWithSearch(
          this.pagination.pageNum,
          this.pagination.pageSize,
          this.searchForm.content,
          this.searchForm.resourceType,
          this.searchForm.status
        )
        this.comments = response.data.comments
        this.pagination.total = response.data.total
        this.pagination.pageNum = response.data.pageNum
        this.pagination.pageSize = response.data.pageSize
      } catch (error) {
        console.error('获取评论列表失败:', error)
        this.$message.error('获取评论列表失败')
      } finally {
        this.loading = false
      }
    },

    // 搜索
    handleSearch() {
      this.pagination.pageNum = 1
      this.fetchComments()
    },

    // 重置搜索
    resetSearch() {
      this.searchForm = {
        content: '',
        resourceType: '',
        status: null
      }
      this.pagination.pageNum = 1
      this.fetchComments()
    },

    // 分页改变
    handleCurrentChange(page) {
      this.pagination.pageNum = page
      this.fetchComments()
    },



    // 删除评论
    handleDelete(comment) {
      this.$confirm(`确定要删除这条评论吗？`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          await commentApi.delete(comment.id)
          this.$message.success('删除成功')
          this.fetchComments()
        } catch (error) {
          console.error('删除评论失败:', error)
          this.$message.error('删除评论失败')
        }
      }).catch(() => {
        // 用户取消删除
      })
    },

    // 状态切换
    async handleStatusChange(row) {
      try {
        if (row.status === 1) {
          await commentApi.enable(row.id)
        } else {
          await commentApi.disable(row.id)
        }
        this.$message.success('状态更新成功')
      } catch (error) {
        console.error('状态更新失败:', error)
        this.$message.error('状态更新失败')
        // 恢复原状态
        row.status = row.status === 1 ? 0 : 1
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
    }
  }
}
</script>

<style lang="scss" scoped>
@import '@/styles/admin-common.scss';
</style>
