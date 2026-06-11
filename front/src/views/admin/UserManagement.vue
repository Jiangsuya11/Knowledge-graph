<template>
  <div class="admin-page">
    <div class="page-header">
      <div class="page-title">
        <i class="el-icon-user page-icon"></i>
        用户管理
      </div>
    </div>
    
    <div class="page-content">
      <!-- 搜索区域 -->
      <div class="search-section">
        <el-form :model="searchForm" :inline="true" class="search-form">
          <div class="search-filters">
            <div class="search-item">
              <el-form-item label="用户名">
                <el-input v-model="searchForm.username" placeholder="请输入用户名" clearable />
              </el-form-item>
            </div>
            <div class="search-item">
              <el-form-item label="邮箱">
                <el-input v-model="searchForm.email" placeholder="请输入邮箱" clearable />
              </el-form-item>
            </div>
            <div class="search-item">
              <el-form-item label="角色">
                <el-select v-model="searchForm.role" placeholder="请选择角色" clearable>
                  <el-option label="管理员" value="admin" />
                  <el-option label="普通用户" value="user" />
                </el-select>
              </el-form-item>
            </div>
            <div class="search-item">
              <el-form-item label="状态">
                <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
                  <el-option label="正常" :value="1" />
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
            <el-button type="success" @click="showAddDialog = true">
              <i class="el-icon-plus"></i> 新增用户
            </el-button>
          </div>
        </el-form>
      </div>
      
      <!-- 表格区域 -->
      <div class="table-section">
        <el-table :data="users" v-loading="loading" style="width: 100%">
          <el-table-column prop="id" label="ID" width="80" />
          <el-table-column prop="username" label="用户名" width="120" />
          <el-table-column prop="nickName" label="昵称" width="120" />
          <el-table-column prop="email" label="邮箱" width="180" />
          <el-table-column prop="phone" label="手机号" width="120" />
          <el-table-column prop="role" label="角色" width="100">
            <template slot-scope="scope">
              <el-tag :type="scope.row.role === 'admin' ? 'danger' : 'primary'">
                {{ scope.row.role === 'admin' ? '管理员' : '普通用户' }}
              </el-tag>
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
          <el-table-column prop="createTime" label="注册时间" width="180">
            <template slot-scope="scope">
              {{ formatDate(scope.row.createTime) }}
            </template>
          </el-table-column>
          <el-table-column prop="lastLoginTime" label="最后登录" width="180">
            <template slot-scope="scope">
              {{ formatDate(scope.row.lastLoginTime) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" width="350" fixed="right">
            <template slot-scope="scope">
              <el-button size="mini" type="primary" @click="handleEdit(scope.row)">
                <i class="el-icon-edit"></i> 编辑
              </el-button>

              <el-button size="mini" type="info" @click="handleResetPassword(scope.row)">
                <i class="el-icon-key"></i> 重置密码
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
            :current-page="pagination.current"
            :page-sizes="[10, 20, 50, 100]"
            :page-size="pagination.size"
            layout="total, sizes, prev, pager, next, jumper"
            :total="pagination.total"
          />
        </div>
      </div>
      
      <!-- 新增/编辑用户对话框 -->
      <el-dialog :append-to-body='true' :title="dialogTitle" :visible.sync="showAddDialog" width="60%">
        <el-form :model="userForm" :rules="userRules" ref="userForm" label-width="100px">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="用户名" prop="username">
                <el-input v-model="userForm.username" placeholder="请输入用户名" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="昵称" prop="nickName">
                <el-input v-model="userForm.nickName" placeholder="请输入昵称" />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="邮箱" prop="email">
                <el-input v-model="userForm.email" placeholder="请输入邮箱" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="手机号" prop="phone">
                <el-input v-model="userForm.phone" placeholder="请输入手机号" />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="角色" prop="role">
                <el-select v-model="userForm.role" placeholder="请选择角色">
                  <el-option label="管理员" value="admin" />
                  <el-option label="普通用户" value="user" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="状态" prop="status">
                <el-radio-group v-model="userForm.status">
                  <el-radio :label="1">正常</el-radio>
                  <el-radio :label="0">禁用</el-radio>
                </el-radio-group>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20" v-if="!isEdit">
            <el-col :span="12">
              <el-form-item label="密码" prop="password">
                <el-input v-model="userForm.password" type="password" placeholder="请输入密码" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="确认密码" prop="confirmPassword">
                <el-input v-model="userForm.confirmPassword" type="password" placeholder="请确认密码" />
              </el-form-item>
            </el-col>
          </el-row>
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
import userApi from '@/api/modules/userApi'

export default {
  name: 'UserManagement',
  data() {
    return {
      loading: false,
      submitting: false,
      resetting: false,
      showAddDialog: false,
      showResetPasswordDialog: false,
      isEdit: false,
      users: [],
      searchForm: {
        username: '',
        email: '',
        role: '',
        status: ''
      },
      userForm: {
        username: '',
        nickName: '',
        email: '',
        phone: '',
        password: '',
        role: 'user',
        status: 1
      },
      resetPasswordForm: {
        userId: null,
        newPassword: '',
        confirmPassword: ''
      },
      userRules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          { min: 3, max: 20, message: '用户名长度在 3 到 20 个字符', trigger: 'blur' }
        ],
        nickName: [
          { required: true, message: '请输入昵称', trigger: 'blur' }
        ],
        email: [
          { required: true, message: '请输入邮箱', trigger: 'blur' },
          { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
        ],
        phone: [
          { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号格式', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 6, message: '密码长度不能少于6位', trigger: 'blur' }
        ],
        role: [
          { required: true, message: '请选择角色', trigger: 'change' }
        ]
      },
      resetPasswordRules: {
        newPassword: [
          { required: true, message: '请输入新密码', trigger: 'blur' },
          { min: 6, message: '密码长度不能少于6位', trigger: 'blur' }
        ],
        confirmPassword: [
          { required: true, message: '请再次输入新密码', trigger: 'blur' },
          { validator: this.validateConfirmPassword, trigger: 'blur' }
        ]
      },
      pagination: {
        current: 1,
        size: 10,
        total: 0
      }
    }
  },
  
  computed: {
    dialogTitle() {
      return this.isEdit ? '编辑用户' : '新增用户'
    }
  },
  
  mounted() {
    this.fetchUsers()
  },
  
  methods: {
    async fetchUsers() {
      this.loading = true
      try {
        const params = {
          pageNum: this.pagination.current,
          pageSize: this.pagination.size,
          ...this.searchForm
        }
        
        Object.keys(params).forEach(key => {
          if (params[key] === '' || params[key] === null || params[key] === undefined) {
            delete params[key]
          }
        })
        
        const response = await userApi.getByPage(params)
        if (response.code === 200) {
          this.users = response.data.users
          this.pagination.total = response.data.total
        } else {
          this.$message.error(response.message || '获取用户列表失败')
        }
      } catch (error) {
        console.error('获取用户列表失败:', error)
        this.$message.error('获取用户列表失败')
      } finally {
        this.loading = false
      }
    },
    
    handleSearch() {
      this.pagination.current = 1
      this.fetchUsers()
    },
    
    resetSearch() {
      this.searchForm = {
        username: '',
        email: '',
        role: '',
        status: ''
      }
      this.pagination.current = 1
      this.fetchUsers()
    },
    
    handleSizeChange(size) {
      this.pagination.size = size
      this.pagination.current = 1
      this.fetchUsers()
    },
    
    handleCurrentChange(current) {
      this.pagination.current = current
      this.fetchUsers()
    },
    
    handleEdit(row) {
      this.isEdit = true
      this.userForm = { ...row }
      this.showAddDialog = true
    },
    
    handleDelete(row) {
      this.$confirm('确定要删除这个用户吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const response = await userApi.delete(row.id)
          if (response.code === 200) {
            this.$message.success('删除成功')
            this.fetchUsers()
          } else {
            this.$message.error(response.message || '删除失败')
          }
        } catch (error) {
          console.error('删除用户失败:', error)
          this.$message.error('删除用户失败')
        }
      })
    },
    
    async handleStatusChange(row) {
      try {
        let response
        if (row.status === 1) {
          response = await userApi.enable(row.id)
        } else {
          response = await userApi.disable(row.id)
        }
        
        if (response.code === 200) {
          this.$message.success('状态更新成功')
        } else {
          this.$message.error(response.message || '操作失败')
          row.status = row.status === 1 ? 0 : 1
        }
      } catch (error) {
        console.error('状态更新失败:', error)
        this.$message.error('状态更新失败')
        row.status = row.status === 1 ? 0 : 1
      }
    },
    
    handleResetPassword(row) {
      this.resetPasswordForm.userId = row.id
      this.resetPasswordForm.newPassword = ''
      this.resetPasswordForm.confirmPassword = ''
      this.showResetPasswordDialog = true
    },
    
    async handleResetPasswordSubmit() {
      this.$refs.resetPasswordForm.validate(async (valid) => {
        if (valid) {
          this.resetting = true
          try {
            const response = await userApi.resetPassword(
              this.resetPasswordForm.userId, 
              this.resetPasswordForm.newPassword
            )
            if (response.code === 200) {
              this.$message.success('密码重置成功')
              this.showResetPasswordDialog = false
            } else {
              this.$message.error(response.message || '密码重置失败')
            }
          } catch (error) {
            console.error('密码重置失败:', error)
            this.$message.error('密码重置失败')
          } finally {
            this.resetting = false
          }
        }
      })
    },
    
    async handleSubmit() {
      this.$refs.userForm.validate(async (valid) => {
        if (valid) {
          this.submitting = true
          try {
            let response
            if (this.isEdit) {
              response = await userApi.update(this.userForm.id, this.userForm)
            } else {
              response = await userApi.create(this.userForm)
            }
            
            if (response.code === 200) {
              this.$message.success(this.isEdit ? '编辑成功' : '新增成功')
              this.showAddDialog = false
              this.resetForm()
              this.fetchUsers()
            } else {
              this.$message.error(response.message || '操作失败')
            }
          } catch (error) {
            console.error('操作失败:', error)
            this.$message.error('操作失败')
          } finally {
            this.submitting = false
          }
        }
      })
    },
    
    resetForm() {
      this.isEdit = false
      this.userForm = {
        username: '',
        nickName: '',
        email: '',
        phone: '',
        password: '',
        role: 'user',
        status: 1
      }
      this.$nextTick(() => {
        this.$refs.userForm && this.$refs.userForm.clearValidate()
      })
    },
    
    validateConfirmPassword(rule, value, callback) {
      if (value !== this.userForm.password) {
        callback(new Error('两次输入密码不一致'))
      } else {
        callback()
      }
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
    }
  }
}
</script>

<style lang="scss" scoped>
@import '@/styles/admin-common.scss';

.el-table {
  .el-button {
    margin-right: 5px;
    
    &:last-child {
      margin-right: 0;
    }
  }
}
</style>
