<template>
  <div class="admin-page">
    <div class="page-header">
      <div class="page-title">
        <i class="el-icon-picture page-icon"></i>
        轮播图管理
      </div>
    </div>
    
    <div class="page-content">
      <!-- 搜索区域 -->
      <div class="search-section">
        <el-form :inline="true" :model="searchForm" class="search-form">
          <div class="search-filters">
            <div class="search-item">
              <el-form-item label="标题">
                <el-input v-model="searchForm.title" placeholder="请输入标题关键词" clearable />
              </el-form-item>
            </div>
            <div class="search-item">
              <el-form-item label="状态">
                <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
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
          <div class="search-actions">
            <el-button type="success" @click="handleAdd">
              <i class="el-icon-plus"></i> 新增轮播图
            </el-button>
          </div>
        </el-form>
      </div>
      
      <!-- 表格区域 -->
      <div class="table-section">
        <el-table :data="banners" style="width: 100%" v-loading="loading" >
          <el-table-column prop="id" label="ID" width="80" />
          <el-table-column prop="title" label="标题" min-width="150" />
          <el-table-column label="图片" width="120">
            <template slot-scope="scope">
              <el-image 
                :src="getImageUrl(scope.row.imageUrl)" 
                style="width: 80px; height: 50px; object-fit: cover;"
                :preview-src-list="[getImageUrl(scope.row.imageUrl)]"
                fit="cover"
              />
            </template>
          </el-table-column>
          <el-table-column prop="linkUrl" label="链接URL" min-width="150" show-overflow-tooltip />
          <el-table-column prop="sortOrder" label="排序" width="80" />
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
          <el-table-column prop="createTime" label="创建时间" width="160">
            <template slot-scope="scope">
              {{ formatDate(scope.row.createTime) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" width="200" fixed="right">
              <template slot-scope="scope">
                <el-button size="mini" type="primary" @click="handleEdit(scope.row)">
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
      
      <!-- 新增/编辑对话框 -->
      <el-dialog :append-to-body='true' :title="dialogTitle" :visible.sync="showAddDialog" width="60%" @close="resetForm">
      <el-form :model="bannerForm" :rules="bannerRules" ref="bannerForm" label-width="100px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="bannerForm.title" placeholder="请输入轮播图标题" />
        </el-form-item>
        <el-form-item label="图片" prop="imageUrl">
          <el-upload
            class="banner-uploader"
            :action="uploadUrl"
            :show-file-list="false"
            :on-success="handleImageSuccess"
            :before-upload="beforeImageUpload"
            :on-error="handleImageError"
          >
            <img v-if="bannerForm.imageUrl" :src="getImageUrl(bannerForm.imageUrl)" class="banner-image">
            <i v-else class="el-icon-plus banner-uploader-icon"></i>
          </el-upload>
        </el-form-item>
        <el-form-item label="链接URL" prop="linkUrl">
          <el-input v-model="bannerForm.linkUrl" placeholder="请输入链接URL（可选）" />
        </el-form-item>
        <el-form-item label="排序" prop="sortOrder">
          <el-input-number v-model="bannerForm.sortOrder" :min="0" :max="999" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="bannerForm.status">
            <el-radio :label="1">启用</el-radio>
            <el-radio :label="0">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="showAddDialog = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitLoading">确定</el-button>
      </div>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import { bannerApi } from '@/api/modules/bannerApi'

export default {
  name: 'BannerManagement',
  data() {
    return {
      loading: false,
      submitLoading: false,
      showAddDialog: false,
      isEdit: false,
      banners: [],
      searchForm: {
        title: '',
        status: ''
      },
      pagination: {
        pageNum: 1,
        pageSize: 10,
        total: 0
      },
      bannerForm: {
        title: '',
        imageUrl: '',
        linkUrl: '',
        sortOrder: 0,
        status: 1
      },
      bannerRules: {
        title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
        imageUrl: [{ required: true, message: '请选择图片', trigger: 'change' }],
        sortOrder: [{ required: true, message: '请输入排序', trigger: 'blur' }]
      },
      uploadUrl: '/api/file/upload' // 图片上传地址
    }
  },
  computed: {
    dialogTitle() {
      return this.isEdit ? '编辑轮播图' : '新增轮播图'
    }
  },
  created() {
    this.fetchBanners()
  },
  methods: {
    // 获取轮播图列表
    async fetchBanners() {
      this.loading = true
      try {
        const response = await bannerApi.getByPage(
          this.pagination.pageNum, 
          this.pagination.pageSize,
          this.searchForm.title,
          this.searchForm.status
        )
        this.banners = response.data.banners
        this.pagination.total = response.data.total
        this.pagination.pageNum = response.data.pageNum
        this.pagination.pageSize = response.data.pageSize
      } catch (error) {
        console.error('获取轮播图列表失败:', error)
        this.$message.error('获取轮播图列表失败')
      } finally {
        this.loading = false
      }
    },
    getImageUrl(imagePath) {
      console.log("imagePath", imagePath);
      
      if (!imagePath) return ''
      if (imagePath.startsWith('http')) return imagePath
      
      // 处理 /file/download/ 路径
      if (imagePath.startsWith('/file/download/')) {
        return `${window.location.origin}/api${imagePath}`
      }
      
      // 处理 /file/ 路径
      if (imagePath.startsWith('/file/')) {
        return `${window.location.origin}/api${imagePath}`
      }
      
      // 如果路径不是以 / 开头，添加 /
      if (!imagePath.startsWith('/')) {
        return `${window.location.origin}/${imagePath}`
      }
      
      return `${window.location.origin}${imagePath}`
    },
    // 搜索
    handleSearch() {
      this.pagination.pageNum = 1
      this.fetchBanners()
    },

    // 重置搜索
    resetSearch() {
      this.searchForm = {
        title: '',
        status: ''
      }
      this.pagination.pageNum = 1
      this.fetchBanners()
    },

    // 分页大小改变
    handleSizeChange(size) {
      this.pagination.pageSize = size
      this.pagination.pageNum = 1
      this.fetchBanners()
    },

    // 当前页改变
    handleCurrentChange(page) {
      this.pagination.pageNum = page
      this.fetchBanners()
    },

    // 新增轮播图
    handleAdd() {
      this.isEdit = false
      this.resetForm()
      this.showAddDialog = true
    },

    // 编辑轮播图
    handleEdit(row) {
      this.isEdit = true
      this.bannerForm = { ...row }
      this.showAddDialog = true
    },

    // 删除轮播图
    handleDelete(row) {
      this.$confirm('确定要删除这个轮播图吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          await bannerApi.delete(row.id)
          this.$message.success('删除成功')
          this.fetchBanners()
        } catch (error) {
          console.error('删除轮播图失败:', error)
          this.$message.error('删除失败')
        }
      })
    },

    // 状态改变
    async handleStatusChange(row) {
      try {
        await bannerApi.updateStatus(row.id, row.status)
        this.$message.success('状态更新成功')
      } catch (error) {
        console.error('状态更新失败:', error)
        this.$message.error('状态更新失败')
        // 恢复原状态
        row.status = row.status === 1 ? 0 : 1
      }
    },

    // 图片上传成功
    handleImageSuccess(response, file) {
      console.log('图片上传响应:', response)
      
      if (response.code === 200) {
        // 从返回的对象中提取url字段
        this.bannerForm.imageUrl = response.data[0].url || response.data
        this.$message.success('图片上传成功')
      } else {
        this.$message.error(response.message || '图片上传失败')
      }
    },

    // 图片上传前检查
    beforeImageUpload(file) {
      const isImage = file.type.startsWith('image/')
      const isLt2M = file.size / 1024 / 1024 < 2

      if (!isImage) {
        this.$message.error('只能上传图片文件!')
        return false
      }
      if (!isLt2M) {
        this.$message.error('图片大小不能超过 2MB!')
        return false
      }
      return true
    },

    // 图片上传失败
    handleImageError() {
      this.$message.error('图片上传失败，请重试')
    },




    // 提交表单
    async handleSubmit() {
      this.$refs.bannerForm.validate(async (valid) => {
        if (valid) {
          this.submitLoading = true
          try {
            if (this.isEdit) {
              // 编辑
              await bannerApi.update(this.bannerForm.id, this.bannerForm)
            } else {
              // 新增
              await bannerApi.create(this.bannerForm)
            }
            
            this.$message.success(this.isEdit ? '编辑成功' : '新增成功')
            this.showAddDialog = false
            this.fetchBanners()
          } catch (error) {
            console.error(this.isEdit ? '编辑轮播图失败:' : '新增轮播图失败:', error)
            this.$message.error(this.isEdit ? '编辑失败' : '新增失败')
          } finally {
            this.submitLoading = false
          }
        }
      })
    },

    // 重置表单
    resetForm() {
      this.isEdit = false
      this.bannerForm = {
        title: '',
        imageUrl: '',
        linkUrl: '',
        sortOrder: 0,
        status: 1
      }
      if (this.$refs.bannerForm) {
        this.$refs.bannerForm.resetFields()
      }
    },

    // 格式化日期
    formatDate(date) {
      if (!date) return ''
      const d = new Date(date)
      return d.toLocaleString('zh-CN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit',
        hour: '2-digit',
        minute: '2-digit'
      })
    }
  }
}
</script>

<style lang="scss" scoped>
@import '@/styles/admin-common.scss';

// 图片上传组件样式
.banner-uploader {
  .el-upload {
    border: 1px dashed #d9d9d9;
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
    width: 200px;
    height: 120px;
    
    &:hover {
      border-color: #409EFF;
    }
  }
  
  .banner-uploader-icon {
    font-size: 28px;
    color: #8c939d;
    width: 200px;
    height: 120px;
    line-height: 120px;
    text-align: center;
  }
  
  .banner-image {
    width: 200px;
    height: 120px;
    display: block;
    object-fit: cover;
  }
}

.upload-tip {
  font-size: 12px;
  color: #909399;
  margin-top: 8px;
  line-height: 1.4;
}

// 图片预览样式
.image-preview {
  margin-top: 15px;
  border: 2px solid #e4e7ed;
  border-radius: 6px;
  padding: 15px;
  background: #f8f9fa;
  
  @media (max-width: 768px) {
    margin-top: 12px;
    padding: 12px;
  }
}
</style>
