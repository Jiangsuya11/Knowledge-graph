<template>
  <div class="admin-page">
    <div class="page-header">
      <div class="page-title">
        <i class="el-icon-arrow-left page-back-icon" @click="goBack"></i>
        <i class="el-icon-document page-icon"></i>
        {{ isEdit ? '编辑文章' : '新增文章' }}
      </div>
      <div class="page-actions">
        <el-button @click="saveAsDraft">保存草稿</el-button>
        <el-button type="primary" @click="handleSubmit">{{ isEdit ? '更新文章' : '发布文章' }}</el-button>
      </div>
    </div>
    
    <div class="page-content">
      <div class="form-section">
        <el-form :model="articleForm" :rules="articleRules" ref="articleForm" label-width="100px">
          <el-row :gutter="20">
            <el-col :span="16">
              <el-form-item label="标题" prop="title">
                <el-input v-model="articleForm.title" placeholder="请输入文章标题" size="large" />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="分类" prop="categoryId">
                <el-select v-model="articleForm.categoryId" placeholder="请选择分类" style="width: 100%">
                  <el-option
                    v-for="category in categories"
                    :key="category.id"
                    :label="category.name"
                    :value="category.id"
                  />
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
          
          <el-form-item label="摘要" prop="summary">
            <el-input
              v-model="articleForm.summary"
              type="textarea"
              :rows="3"
              placeholder="请输入文章摘要，建议200字以内"
              maxlength="500"
              show-word-limit
            />
          </el-form-item>
          
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="作者" prop="author">
                <el-input v-model="articleForm.author" placeholder="请输入作者" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="封面图片" prop="coverImage">
                <div class="image-upload-container">
                  <el-upload
                    class="image-uploader"
                    :action="uploadUrl"
                    :show-file-list="false"
                    :on-success="handleImageSuccess"
                    :before-upload="beforeImageUpload"
                    :on-error="handleImageError"
                    accept="image/*"
                  >
                    <img v-if="articleForm.coverImage" :src="getImageUrl(articleForm.coverImage)" class="uploaded-image" />
                    <i v-else class="el-icon-plus image-uploader-icon"></i>
                  </el-upload>
                  <div class="image-tip">点击上传封面图片，支持 JPG、PNG 格式</div>
                </div>
              </el-form-item>
            </el-col>
          </el-row>
          
          <el-form-item label="内容" prop="content">
            <div class="editor-container">
              <quill-editor
                v-model="articleForm.content"
                :options="editorOption"
                @blur="onEditorBlur($event)"
                @focus="onEditorFocus($event)"
                @change="onEditorChange($event)"
              />
            </div>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script>
import articleApi from '@/api/modules/articleApi'
import categoryApi from '@/api/modules/categoryApi'
import fileApi from '@/api/modules/fileApi'
import { getImageUrl } from '@/utils/imageUtils'
import 'quill/dist/quill.core.css'
import 'quill/dist/quill.snow.css'
import 'quill/dist/quill.bubble.css'
import { quillEditor } from 'vue-quill-editor'

export default {
  name: 'ArticleAdd',
  components: {
    quillEditor
  },
  data() {
    return {
      isEdit: false,
      articleId: null,
      uploadUrl: '/api/file/upload',
      categories: [],
      articleForm: {
        title: '',
        summary: '',
        categoryId: '',
        author: '',
        coverImage: '',
        content: '',
        status: 0
      },
      articleRules: {
        title: [
          { required: true, message: '请输入文章标题', trigger: 'blur' }
        ],
        summary: [
          { required: true, message: '请输入文章摘要', trigger: 'blur' },
          { max: 500, message: '摘要长度不能超过500个字符', trigger: 'blur' }
        ],
        categoryId: [
          { required: true, message: '请选择分类', trigger: 'change' }
        ],
        author: [
          { required: true, message: '请输入作者', trigger: 'blur' }
        ],
        content: [
          { required: true, message: '请输入文章内容', trigger: 'blur' }
        ]
      },
      editorOption: {
        placeholder: '请输入文章内容...',
        modules: {
          toolbar: [
            ['bold', 'italic', 'underline', 'strike'],
            ['blockquote', 'code-block'],
            [{ 'header': [1, 2, 3, 4, 5, 6, false] }],
            [{ 'list': 'ordered'}, { 'list': 'bullet' }],
            [{ 'script': 'sub'}, { 'script': 'super' }],
            [{ 'indent': '-1'}, { 'indent': '+1' }],
            [{ 'direction': 'rtl' }],
            [{ 'size': ['small', false, 'large', 'huge'] }],
            [{ 'color': [] }, { 'background': [] }],
            [{ 'font': [] }],
            [{ 'align': [] }],
            ['clean'],
            ['link', 'image', 'video'],
            ['table']
          ]
        }
      }
    }
  },
  mounted() {
    this.fetchCategories()
    this.checkEditMode()
  },
  methods: {
    // 检查是否为编辑模式
    checkEditMode() {
      const articleId = this.$route.params.id
      if (articleId) {
        this.isEdit = true
        this.articleId = articleId
        this.fetchArticle(articleId)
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

    // 获取文章详情（编辑模式）
    async fetchArticle(id) {
      try {
        const response = await articleApi.getById(id)
        this.articleForm = { ...response.data }
      } catch (error) {
        console.error('获取文章详情失败:', error)
        this.$message.error('获取文章详情失败')
      }
    },

    // 返回上一页
    goBack() {
      this.$router.go(-1)
    },

    // 保存草稿
    async saveAsDraft() {
      this.articleForm.status = 0
      await this.submitArticle()
    },

    // 发布文章
    async handleSubmit() {
      this.articleForm.status = 1
      await this.submitArticle()
    },

    // 提交文章
    async submitArticle() {
      this.$refs.articleForm.validate(async (valid) => {
        if (valid) {
          try {
            if (this.isEdit) {
              await articleApi.update(this.articleId, this.articleForm)
              this.$message.success(this.articleForm.status === 1 ? '更新成功' : '保存草稿成功')
            } else {
              await articleApi.create(this.articleForm)
              this.$message.success(this.articleForm.status === 1 ? '发布成功' : '保存草稿成功')
            }
            this.$router.push('/admin/articles')
          } catch (error) {
            console.error('操作失败:', error)
            this.$message.error('操作失败')
          }
        }
      })
    },

         // 富文本编辑器事件
     onEditorBlur(quill) {
       console.log('editor blur!', quill)
     },
     onEditorFocus(quill) {
       console.log('editor focus!', quill)
     },
     onEditorChange({ quill, html, text }) {
       this.articleForm.content = html
     },

     // 图片上传相关方法
     // 上传前验证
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

     // 图片上传成功
     handleImageSuccess(response) {
       if (response.code === 200 && response.data && response.data.length > 0) {
         const result = response.data[0]
         this.articleForm.coverImage = result.url
         this.$message.success('封面图片上传成功')
       } else {
         this.$message.error('图片上传失败')
       }
     },

     // 图片上传失败
     handleImageError() {
       this.$message.error('图片上传失败，请重试')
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

.page-back-icon {
  cursor: pointer;
  color: #606266;
  
  &:hover {
    color: #409EFF;
  }
}

.editor-container {
  .ql-editor {
    min-height: 500px;
    max-height: 800px;
    overflow-y: auto;
    font-size: 14px;
    line-height: 1.6;
  }
  
  .ql-toolbar {
    border-top: 1px solid #ccc;
    border-left: 1px solid #ccc;
    border-right: 1px solid #ccc;
    background: #f8f9fa;
    border-radius: 4px 4px 0 0;
  }
  
  .ql-container {
    border-bottom: 1px solid #ccc;
    border-left: 1px solid #ccc;
    border-right: 1px solid #ccc;
    border-radius: 0 0 4px 4px;
  }
}

.image-upload-container {
  .image-uploader {
    border: 1px dashed #d9d9d9;
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
    width: 200px;
    height: 150px;
    
    &:hover {
      border-color: #409EFF;
    }
  }
  
  .image-uploader-icon {
    font-size: 28px;
    color: #8c939d;
    width: 200px;
    height: 150px;
    line-height: 150px;
    text-align: center;
  }
  
  .uploaded-image {
    width: 200px;
    height: 150px;
    display: block;
    object-fit: cover;
  }
  
  .image-tip {
    font-size: 12px;
    color: #999;
    margin-top: 8px;
    line-height: 1.4;
  }
}

// 响应式设计
@media (max-width: 768px) {
  .editor-container {
    .ql-editor {
      min-height: 400px;
    }
  }
  
  .image-upload-container {
    .image-uploader,
    .image-uploader-icon,
    .uploaded-image {
      width: 150px;
      height: 112px;
    }
    
    .image-uploader-icon {
      line-height: 112px;
    }
  }
}

@media (max-width: 480px) {
  .editor-container {
    .ql-editor {
      min-height: 300px;
    }
  }
  
  .image-upload-container {
    .image-uploader,
    .image-uploader-icon,
    .uploaded-image {
      width: 120px;
      height: 90px;
    }
    
    .image-uploader-icon {
      line-height: 90px;
    }
  }
}
</style>
