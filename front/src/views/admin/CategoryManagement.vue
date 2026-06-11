<template>
  <div class="admin-page">
    <div class="page-header">
      <div class="page-title">
        <i class="el-icon-menu page-icon"></i>
        分类管理
      </div>
    </div>
    
    <div class="page-content">
      <!-- 搜索区域 -->
      <div class="search-section">
        <el-form :inline="true" :model="searchForm" class="search-form">
          <div class="search-filters">
            <div class="search-item">
              <el-form-item label="分类名称">
                <el-input v-model="searchForm.name" placeholder="请输入分类名称" clearable />
              </el-form-item>
            </div>
            <div class="search-item">
              <el-form-item label="分类类型">
                <el-select v-model="searchForm.type" placeholder="请选择分类类型" clearable>
                  <el-option label="文章" value="article" />
                  <el-option label="视频" value="video" />
                </el-select>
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
            <el-button @click="handleReset">
              <i class="el-icon-refresh"></i> 重置
            </el-button>
          </div>
          <div class="search-actions">
            <el-button type="success" @click="showAddDialog = true">
              <i class="el-icon-plus"></i> 新增分类
            </el-button>
          </div>
        </el-form>
      </div>
      
      <!-- 表格区域 -->
      <div class="table-section">
        <el-table :data="categories" v-loading="loading" style="width: 100%">
          <el-table-column prop="id" label="ID" width="120" />
          <el-table-column prop="name" label="分类名称" min-width="300"/>
          <el-table-column prop="type" label="分类类型" width="200">
            <template slot-scope="scope">
              <el-tag :type="scope.row.type === 'article' ? 'primary' : 'success'">
                {{ scope.row.type === 'article' ? '文章' : '视频' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="sortOrder" label="排序" width="150" />
          <el-table-column prop="status" label="状态" width="150">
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
      <el-dialog :append-to-body='true' :title="dialogTitle" :visible.sync="showAddDialog" width="50%" @close="resetForm">
        <el-form :model="categoryForm" :rules="categoryRules" ref="categoryForm" label-width="100px">
          <el-form-item label="分类名称" prop="name">
            <el-input v-model="categoryForm.name" placeholder="请输入分类名称" />
          </el-form-item>
          <el-form-item label="分类类型" prop="type">
            <el-radio-group v-model="categoryForm.type">
              <el-radio label="article">文章</el-radio>
              <el-radio label="video">视频</el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="排序" prop="sortOrder">
            <el-input-number v-model="categoryForm.sortOrder" :min="1" :max="999" />
          </el-form-item>
          <el-form-item label="状态" prop="status">
            <el-radio-group v-model="categoryForm.status">
              <el-radio :label="1">启用</el-radio>
              <el-radio :label="0">禁用</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button @click="showAddDialog = false">取消</el-button>
          <el-button type="primary" @click="handleSubmit">确定</el-button>
        </div>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import categoryApi from '@/api/modules/categoryApi'

export default {
  name: 'CategoryManagement',
  data() {
    return {
      loading: false,
      showAddDialog: false,
      isEdit: false,
      categories: [],
      searchForm: {
        name: '',
        type: '',
        status: ''
      },
      categoryForm: {
        name: '',
        type: 'article',
        sortOrder: 1,
        status: 1
      },
      categoryRules: {
        name: [
          { required: true, message: '请输入分类名称', trigger: 'blur' }
        ],
        type: [
          { required: true, message: '请选择分类类型', trigger: 'change' }
        ]
      },
      pagination: {
        pageNum: 1,
        pageSize: 10,
        total: 0
      }
    }
  },
  computed: {
    dialogTitle() {
      return this.isEdit ? '编辑分类' : '新增分类'
    }
  },
  mounted() {
    this.fetchCategories()
  },
  methods: {
    async fetchCategories() {
      this.loading = true
      try {
        // 如果有搜索条件，使用搜索方法
        if (this.searchForm.name || this.searchForm.type || this.searchForm.status !== '') {
          const response = await categoryApi.getByPageWithSearch(
            this.pagination.pageNum, 
            this.pagination.pageSize, 
            this.searchForm.name, 
            this.searchForm.type, 
            this.searchForm.status
          )
          this.categories = response.data.categories || []
          this.pagination.total = response.data.total || 0
          this.pagination.pageNum = response.data.pageNum || 1
          this.pagination.pageSize = response.data.pageSize || 10
        } else {
          // 没有搜索条件，使用普通分页
          const response = await categoryApi.getByPage(this.pagination.pageNum, this.pagination.pageSize)
          this.categories = response.data.categories || []
          this.pagination.total = response.data.total || 0
          this.pagination.pageNum = response.data.pageNum || 1
          this.pagination.pageSize = response.data.pageSize || 10
        }
      } catch (error) {
        console.error('获取分类列表失败:', error)
        this.$message.error('获取分类列表失败')
      } finally {
        this.loading = false
      }
    },

    // 搜索
    handleSearch() {
      this.pagination.pageNum = 1 // 搜索时重置到第一页
      this.fetchCategories()
    },

    // 重置搜索
    handleReset() {
      this.searchForm = {
        name: '',
        type: '',
        status: ''
      }
      this.pagination.pageNum = 1 // 重置搜索时也重置到第一页
      this.fetchCategories()
    },

    handleEdit(row) {
      this.isEdit = true
      this.categoryForm = { ...row }
      this.showAddDialog = true
    },

    async handleDelete(row) {
      this.$confirm('确定要删除这个分类吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          await categoryApi.delete(row.id)
          this.$message.success('删除成功')
          this.fetchCategories()
        } catch (error) {
          console.error('删除失败:', error)
          this.$message.error('删除失败')
        }
      })
    },

    async handleStatusChange(row) {
      try {
        if (row.status === 1) {
          await categoryApi.enable(row.id)
          this.$message.success('启用成功')
        } else {
          await categoryApi.disable(row.id)
          this.$message.success('禁用成功')
        }
      } catch (error) {
        console.error('状态更新失败:', error)
        this.$message.error('状态更新失败')
        row.status = row.status === 1 ? 0 : 1
      }
    },

    handleSubmit() {
      this.$refs.categoryForm.validate(async (valid) => {
        if (valid) {
          try {
            if (this.isEdit) {
              await categoryApi.update(this.categoryForm.id, this.categoryForm)
              this.$message.success('编辑成功')
            } else {
              await categoryApi.create(this.categoryForm)
              this.$message.success('新增成功')
            }
            this.showAddDialog = false
            this.resetForm()
            this.fetchCategories()
          } catch (error) {
            console.error('操作失败:', error)
            this.$message.error('操作失败')
          }
        }
      })
    },

    resetForm() {
      this.isEdit = false
      this.categoryForm = {
        name: '',
        type: 'article',
        sortOrder: 1,
        status: 1
      }
      this.$refs.categoryForm.resetFields()
    },

    handleSizeChange(val) {
      this.pagination.pageSize = val
      this.fetchCategories()
    },

    handleCurrentChange(val) {
      this.pagination.pageNum = val
      this.fetchCategories()
    }
  }
}
</script>

<style lang="scss" scoped>
@import '@/styles/admin-common.scss';
</style>
