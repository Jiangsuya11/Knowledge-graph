<template>
  <div class="admin-page">
    <div class="page-header">
      <div class="page-title">
        <i class="el-icon-share page-icon"></i>
        知识图谱管理
      </div>
    </div>

    <div class="page-content">
      <!-- 搜索区域 -->
      <div class="search-section">
        <el-form :inline="true" :model="searchForm" class="search-form">
          <div class="search-filters">
            <div class="search-item">
              <el-form-item label="图谱名称">
                <el-input v-model="searchForm.name" placeholder="请输入图谱名称" clearable></el-input>
              </el-form-item>
            </div>

            <div class="search-item">
              <el-form-item label="状态">
                <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
                  <el-option label="启用" :value="1"></el-option>
                  <el-option label="禁用" :value="0"></el-option>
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
            <el-button type="success" @click="showCreateDialog">
              <i class="el-icon-plus"></i> 新建图谱
            </el-button>
          </div>
        </el-form>
      </div>

      <!-- 表格区域 -->
      <div class="table-section">
        <el-table :data="graphList" v-loading="loading"  style="width: 100%">
          <el-table-column prop="id" label="ID" width="80"></el-table-column>
          <el-table-column prop="name" label="图谱名称" width="200"></el-table-column>
          <el-table-column prop="description" label="描述" min-width="200" show-overflow-tooltip>
            <template slot-scope="scope">
              <span>{{ scope.row.description || '暂无描述' }}</span>
            </template>
          </el-table-column>

          <el-table-column prop="nodeCount" label="节点数量" width="100"></el-table-column>
          <el-table-column prop="linkCount" label="关系数量" width="100"></el-table-column>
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
          <el-table-column prop="createTime" label="创建时间" width="180">
            <template slot-scope="scope">
              {{ formatDate(scope.row.createTime) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" width="400" fixed="right">
            <template slot-scope="scope">
              <el-button size="mini" type="info" @click="viewGraph(scope.row)">
                <i class="el-icon-view"></i> 查看
              </el-button>
              <el-button size="mini" type="primary" @click="editGraph(scope.row)">
                <i class="el-icon-edit"></i> 编辑
              </el-button>
              <el-button size="mini" type="success" @click="manageNodes(scope.row)">
                <i class="el-icon-setting"></i> 管理节点
              </el-button>

              <el-button size="mini" type="danger" @click="deleteGraph(scope.row)">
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
          >
          </el-pagination>
        </div>
      </div>

      <!-- 创建/编辑图谱对话框 -->
      <el-dialog
        :append-to-body='true' 
        :title="dialogTitle" 
        :visible.sync="dialogVisible" 
        width="600px"
        :center="true"
        @close="resetForm"
      >
        <el-form :model="graphForm" :rules="graphRules" ref="graphForm" label-width="100px">
          <el-form-item label="图谱名称" prop="name">
            <el-input v-model="graphForm.name" placeholder="请输入图谱名称"></el-input>
          </el-form-item>

          <el-form-item label="描述" prop="description">
            <el-input 
              type="textarea" 
              v-model="graphForm.description" 
              placeholder="请输入图谱描述"
              :rows="3"
            ></el-input>
          </el-form-item>
          <el-form-item label="状态" prop="status">
            <el-radio-group v-model="graphForm.status">
              <el-radio :label="1">启用</el-radio>
              <el-radio :label="0">禁用</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitForm" :loading="submitting">确定</el-button>
        </div>
      </el-dialog>


    </div>
  </div>
</template>

<script>
import { formatDate } from '@/utils/dateUtils'
import html2canvas from 'html2canvas'
import knowledgeGraphApi from '@/api/modules/knowledgeGraphApi'
export default {
  name: 'KnowledgeGraphManagement',
  components: {
  },
  data() {
    return {
      loading: false,
      submitting: false,
      dialogVisible: false,
      createNodeDialogVisible: false,
      createLinkDialogVisible: false,
      batchImportDialogVisible: false,
      jsonDataVisible: false,
      helpVisible: false,
      isEdit: false,
      currentNode: null,
      selectedNode: null,
      isFullscreen: false,
      activeTab: 'nodes',
      activeHelp: ['basic'],
      

      
      // 上传相关
      uploadUrl: '/api/file/upload',
      
      // 搜索表单
      searchForm: {
        name: '',
        status: ''
      },
      
      // 图谱表单
      graphForm: {
        name: '',
        description: '',
        status: 1,
        nodeCount: 0,
        shipCount: 0,
        createUser: 'admin',
        commend: 0
      },
      
      // 节点表单
      nodeForm: {
        name: '',
        type: '',
        description: ''
      },
      
      // 关系表单
      linkForm: {
        sourceId: '',
        targetId: '',
        label: ''
      },
      
      // 批量导入表单
      batchImportForm: {
        type: '1',
        content: ''
      },
      
      // 表单验证规则
      graphRules: {
        name: [
          { required: true, message: '请输入图谱名称', trigger: 'blur' }
        ]
      },
      
      nodeRules: {
        name: [
          { required: true, message: '请输入节点名称', trigger: 'blur' }
        ],
        type: [
          { required: true, message: '请选择节点类型', trigger: 'change' }
        ]
      },
      
      linkRules: {
        sourceId: [
          { required: true, message: '请选择源节点', trigger: 'change' }
        ],
        targetId: [
          { required: true, message: '请选择目标节点', trigger: 'change' }
        ],
        label: [
          { required: true, message: '请输入关系标签', trigger: 'blur' }
        ]
      },
      
      // 数据列表
      graphList: [],
      nodeList: [],
      linkList: [],
      
      // 分页
      pagination: {
        current: 1,
        size: 10,
        total: 0
      }
    }
  },
  
  computed: {
    dialogTitle() {
      if (this.isEdit && this.graphForm && this.graphForm.name) {
        return `编辑图谱：${this.graphForm.name}`
      }
      return this.isEdit ? '编辑图谱' : '新建图谱'
    },
    
    nodeDialogTitle() {
      const graphName = this.currentGraph && this.currentGraph.name || ''
      if (this.isEdit) {
        return `编辑节点 - ${graphName}`
      }
      return `新增节点 - ${graphName}`
    }
  },
  
  mounted() {
    this.fetchGraphList()
  },
  
  methods: {
    formatDate,
    
    // 获取图谱列表
    async fetchGraphList() {
      this.loading = true
      try {
        const result = await knowledgeGraphApi.getByPage(
          this.pagination.current,
          this.pagination.size,
          {
            name: this.searchForm.name,
            status: this.searchForm.status
          }
        )
        
        if (result.code === 200) {
          this.graphList = result.data.graphs || []
          this.pagination.total = result.data.total || 0
        } else {
          this.$message.error(result.message || '获取图谱列表失败')
        }
      } catch (error) {
        console.error('获取图谱列表失败:', error)
        this.$message.error('获取图谱列表失败')
      } finally {
        this.loading = false
      }
    },
    

    
    // 获取节点类型标签
    getNodeTypeLabel(type) {
      const typeMap = {
        'concept': '概念',
        'entity': '实体',
        'event': '事件',
        'theory': '理论'
      }
      return typeMap[type] || type
    },
    
    // 获取节点类型标签类型
    getNodeTypeTagType(type) {
      const typeTagMap = {
        'concept': 'info',
        'entity': 'success',
        'event': 'warning',
        'theory': 'primary'
      }
      return typeTagMap[type] || 'info'
    },
    
    // 搜索
    handleSearch() {
      this.pagination.current = 1
      this.fetchGraphList()
    },
    
    // 重置搜索
    resetSearch() {
      this.searchForm = {
        name: '',
        status: ''
      }
      this.handleSearch()
    },
    
    // 分页大小改变
    handleSizeChange(size) {
      this.pagination.size = size
      this.fetchGraphList()
    },
    
    // 当前页改变
    handleCurrentChange(current) {
      this.pagination.current = current
      this.fetchGraphList()
    },
    
    // 显示创建对话框
    showCreateDialog() {
      this.isEdit = false
      this.dialogVisible = true
    },
    
    // 编辑图谱
    editGraph(row) {
      this.isEdit = true
      this.graphForm = { 
        ...row,
        nodeCount: row.nodeCount || 0,
        shipCount: row.shipCount || 0,
        createUser: row.createUser || 'admin',
        commend: row.commend || 0
      }
      this.dialogVisible = true
    },
    
    // 提交表单
    submitForm() {
      this.$refs.graphForm.validate(async (valid) => {
        if (valid) {
          this.submitting = true
          try {
            let result
            if (this.isEdit) {
              result = await knowledgeGraphApi.update(this.graphForm.id, this.graphForm)
            } else {
              result = await knowledgeGraphApi.create(this.graphForm)
            }
            
            if (result.code === 200) {
              this.$message.success(this.isEdit ? '编辑成功' : '创建成功')
              this.dialogVisible = false
              this.fetchGraphList()
            } else {
              this.$message.error(result.message || '操作失败')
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
    
    // 重置表单
    resetForm() {
      this.graphForm = {
        name: '',
        description: '',
        status: 1,
        nodeCount: 0,
        shipCount: 0,
        createUser: 'admin',
        commend: 0
      }
      this.$refs.graphForm && this.$refs.graphForm.resetFields()
    },
    
    // 查看图谱
    viewGraph(row) {
      this.$router.push(`/knowledge-graph/${row.id}`)
    },
    
    // 管理节点
    manageNodes(row) {
      // 直接跳转到知识图谱构建器页面
      this.$router.push({
        path: '/kgbuilder',
        query: {
          domain: row.name,
          domainId: row.id,
          isAdmin: 'true'
        }
      })
    },
    

    
    // 显示创建节点对话框
    showCreateNodeDialog() {
      this.isEdit = false
      this.createNodeDialogVisible = true
    },
    
    // 编辑节点
    editNode(row) {
      this.isEdit = true
      this.nodeForm = { ...row }
      this.createNodeDialogVisible = true
    },
    
    // 提交节点表单
    submitNodeForm() {
      this.$refs.nodeForm.validate(async (valid) => {
        if (valid) {
          this.submitting = true
          try {
            // 模拟API调用
            await new Promise(resolve => setTimeout(resolve, 1000))
            
            if (this.isEdit) {
              this.$message.success('编辑节点成功')
            } else {
              this.$message.success('创建节点成功')
            }
            
            this.createNodeDialogVisible = false
            this.loadNodeData(this.currentNode.id)
          } catch (error) {
            this.$message.error('操作失败')
          } finally {
            this.submitting = false
          }
        }
      })
    },
    
    // 显示创建关系对话框
    showCreateLinkDialog() {
      this.createLinkDialogVisible = true
    },
    
    // 提交关系表单
    submitLinkForm() {
      this.$refs.linkForm.validate(async (valid) => {
        if (valid) {
          this.submitting = true
          try {
            // 模拟API调用
            await new Promise(resolve => setTimeout(resolve, 1000))
            
            this.$message.success('创建关系成功')
            this.createLinkDialogVisible = false
            this.loadNodeData(this.currentNode.id)
          } catch (error) {
            this.$message.error('操作失败')
          } finally {
            this.submitting = false
          }
        }
      })
    },
    
    // 删除节点
    deleteNode(row) {
      this.$confirm(`确定要删除节点"${row.name}"吗？`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          // 模拟API调用
          await new Promise(resolve => setTimeout(resolve, 1000))
          
          this.$message.success('删除节点成功')
          this.loadNodeData(this.currentNode.id)
        } catch (error) {
          this.$message.error('删除失败')
        }
      })
    },
    
    // 删除关系
    deleteLink(row) {
      this.$confirm(`确定要删除关系"${row.sourceName} -> ${row.targetName}"吗？`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          // 模拟API调用
          await new Promise(resolve => setTimeout(resolve, 1000))
          
          this.$message.success('删除关系成功')
          this.loadNodeData(this.currentNode.id)
        } catch (error) {
          this.$message.error('删除失败')
        }
      })
    },
    
    // 状态切换
    async handleStatusChange(row) {
      try {
        const result = await knowledgeGraphApi.toggleStatus(row.id, row.status)
        if (result.code === 200) {
          this.$message.success('状态更新成功')
        } else {
          this.$message.error(result.message || '状态更新失败')
          // 恢复原状态
          row.status = row.status === 1 ? 0 : 1
        }
      } catch (error) {
        console.error('状态更新失败:', error)
        this.$message.error('状态更新失败')
        // 恢复原状态
        row.status = row.status === 1 ? 0 : 1
      }
    },
    
    // 删除图谱
    deleteGraph(row) {
      this.$confirm(`确定要删除图谱"${row.name}"吗？\n\n⚠️ 警告：此操作将永久删除该图谱及其所有节点、关系数据，删除后无法恢复！`, '危险操作', {
        confirmButtonText: '确定删除',
        cancelButtonText: '取消',
        type: 'error',
        dangerouslyUseHTMLString: true
      }).then(async () => {
        try {
          const result = await knowledgeGraphApi.delete(row.id)
          if (result.code === 200) {
            this.$message.success('删除成功')
            this.fetchGraphList()
          } else {
            this.$message.error(result.message || '删除失败')
          }
        } catch (error) {
          console.error('删除失败:', error)
          this.$message.error('删除失败')
        }
      })
    },
    

    

    

    
    // 显示JSON数据
    showJsonData() {
      this.jsonDataVisible = true
    },
    
    // 截图功能
    saveImage() {
      html2canvas(document.querySelector("#kg-edit-container"), {
        width: document.querySelector("#kg-edit-container").offsetWidth,
        height: document.querySelector("#kg-edit-container").offsetHeight,
        scale: 2,
        backgroundColor: '#ffffff'
      }).then(canvas => {
        const link = document.createElement('a')
        link.download = `知识图谱_${(this.currentNode && this.currentNode.name) || 'default'}_${new Date().getTime()}.png`
        link.href = canvas.toDataURL()
        link.click()
        this.$message.success('截图已保存')
      }).catch(error => {
        console.error('截图失败:', error)
        this.$message.error('截图失败，请重试')
      })
    },
    
    // 导入图谱
    importGraph() {
      this.batchImportDialogVisible = true
    },
    
    // 导出图谱
    exportGraph() {
      const dataStr = JSON.stringify(this.graphData, null, 2)
      const dataBlob = new Blob([dataStr], { type: 'application/json' })
      const url = URL.createObjectURL(dataBlob)
      const link = document.createElement('a')
      link.href = url
      link.download = `知识图谱_${(this.currentNode && this.currentNode.name) || 'default'}_${new Date().getTime()}.json`
      link.click()
      URL.revokeObjectURL(url)
      this.$message.success('导出成功')
    },
    
    // 显示帮助
    showHelp() {
      this.helpVisible = true
    },
    
    // 显示批量导入对话框
    showBatchImportDialog() {
      this.batchImportDialogVisible = true
    },
    
    // 处理文件上传
    handleFileChange(file) {
      const reader = new FileReader()
      reader.onload = (e) => {
        try {
          const content = e.target.result
          this.batchImportForm.content = content
        } catch (error) {
          this.$message.error('文件读取失败')
        }
      }
      reader.readAsText(file.raw)
    },
    
    // 确认批量导入
    confirmBatchImport() {
      try {
        if (this.batchImportForm.type === '1') {
          // 处理三元组格式
          const lines = this.batchImportForm.content.split('\n').filter(line => line.trim())
          const newLinks = []
          
          lines.forEach((line, index) => {
            const parts = line.split(',').map(part => part.trim())
            if (parts.length >= 3) {
              const sourceName = parts[0]
              const targetName = parts[1]
              const label = parts[2]
              
              // 检查源节点是否存在，不存在则创建
              let sourceNode = this.graphData.nodes.find(n => n.name === sourceName)
              if (!sourceNode) {
                sourceNode = {
                  id: `import_${Date.now()}_${index}_source`,
                  name: sourceName,
                  type: 'concept',
                  color: this.getNodeColor('concept'),
                  r: 20,
                  x: Math.random() * this.width,
                  y: Math.random() * this.height,
                  description: ''
                }
                this.graphData.nodes.push(sourceNode)
              }
              
              // 检查目标节点是否存在，不存在则创建
              let targetNode = this.graphData.nodes.find(n => n.name === targetName)
              if (!targetNode) {
                targetNode = {
                  id: `import_${Date.now()}_${index}_target`,
                  name: targetName,
                  type: 'concept',
                  color: this.getNodeColor('concept'),
                  r: 20,
                  x: Math.random() * this.width,
                  y: Math.random() * this.height,
                  description: ''
                }
                this.graphData.nodes.push(targetNode)
              }
              
              // 创建关系
              newLinks.push({
                id: `import_${Date.now()}_${index}`,
                source: sourceNode.id,
                target: targetNode.id,
                label: label
              })
            }
          })
          
          this.graphData.links.push(...newLinks)
          this.renderGraph()
          this.batchImportDialogVisible = false
          this.batchImportForm.content = ''
          this.$message.success(`成功导入 ${newLinks.length} 个关系`)
        }
      } catch (error) {
        this.$message.error('导入失败，请检查数据格式')
      }
    },
    
    // 复制数据
    copyJsonData() {
      const text = JSON.stringify(this.graphData, null, 2)
      if (navigator.clipboard) {
        navigator.clipboard.writeText(text).then(() => {
          this.$message.success('数据已复制到剪贴板')
        })
      } else {
        // 兼容旧浏览器
        const textArea = document.createElement('textarea')
        textArea.value = text
        document.body.appendChild(textArea)
        textArea.select()
        document.execCommand('copy')
        document.body.removeChild(textArea)
        this.$message.success('数据已复制到剪贴板')
      }
    },
    
    // 关闭对话框
    handleClose(done) {
      done()
    },
    
    // 关闭图谱编辑
    closeGraphEdit(done) {
      this.selectedNode = null
      this.currentGraph = null
      this.graphData = { nodes: [], links: [] }
      if (this.svg) {
        this.svg.selectAll('*').remove()
      }
      done()
    },
    
    // 图片上传成功
    handleImageSuccess(response, file) {
      if (this.selectedNode) {
        this.selectedNode.imageUrl = response.data
        this.updateNode()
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
    }
  }
}
</script>

<style lang="scss" scoped>
@import '@/styles/admin-common.scss';



// 图片上传样式
.avatar-uploader {
  .el-upload {
    border: 1px dashed #d9d9d9;
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
    
    &:hover {
      border-color: #409eff;
    }
  }
  
  .avatar-uploader-icon {
    font-size: 28px;
    color: #8c939d;
    width: 80px;
    height: 80px;
    line-height: 80px;
    text-align: center;
  }
  
  .avatar {
    width: 80px;
    height: 80px;
    display: block;
  }
}

// 对话框样式
.json-data-content {
  .el-tabs {
    .el-tab-pane {
      .el-table {
        margin-top: 10px;
      }
      
      pre {
        background: #f5f5f5;
        padding: 15px;
        border-radius: 4px;
        overflow: auto;
        max-height: 400px;
        font-family: 'Courier New', monospace;
        font-size: 12px;
        line-height: 1.5;
      }
    }
  }
}

.help-content {
  .help-item {
    h4 {
      color: #409eff;
      margin-bottom: 10px;
    }
    
    ul {
      padding-left: 20px;
      
      li {
        margin-bottom: 8px;
        line-height: 1.6;
        
        strong {
          color: #333;
        }
      }
    }
  }
}

.dialog-footer {
  text-align: right;
}

// 工具栏分隔符样式
.el-divider--vertical {
  margin: 0 15px;
  height: 20px;
}
</style>
