<template>
  <div class="admin-page">
    <div class="page-header">
      <div class="page-title">
        <i class="el-icon-arrow-left page-back-icon" @click="goBack"></i>
        <i class="el-icon-video-camera page-icon"></i>
        {{ isEdit ? '编辑视频' : '新增视频' }}
      </div>
      <div class="page-actions">
        <el-button @click="goBack">返回</el-button>
      </div>
    </div>
    
    <div class="page-content">
      <div class="form-section">
        <el-form 
          :model="videoForm" 
          :rules="videoRules" 
          ref="videoForm" 
          label-width="100px"
          class="video-form"
        >
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="标题" prop="title">
                <el-input v-model="videoForm.title" placeholder="请输入视频标题" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="作者" prop="author">
                <el-input v-model="videoForm.author" placeholder="请输入作者" />
              </el-form-item>
            </el-col>
          </el-row>
          
          <el-form-item label="描述" prop="description">
            <el-input
              v-model="videoForm.description"
              type="textarea"
              :rows="4"
              placeholder="请输入视频描述"
              maxlength="500"
              show-word-limit
            />
          </el-form-item>
          
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="分类" prop="categoryId">
                <el-select v-model="videoForm.categoryId" placeholder="请选择分类" style="width: 100%">
                  <el-option
                    v-for="category in categories"
                    :key="category.id"
                    :label="category.name"
                    :value="category.id"
                  />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="时长(秒)" prop="duration">
                <el-input-number 
                  v-model="videoForm.duration" 
                  :min="0" 
                  :max="7200"
                  style="width: 100%"
                  placeholder="请输入视频时长"
                />
              </el-form-item>
            </el-col>
          </el-row>
          
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="视频文件" prop="videoFile">
                <div v-if="!videoForm.videoUrl">
                  <el-upload
                    class="video-uploader"
                    :action="uploadUrl"
                    :headers="uploadHeaders"
                    :data="uploadData"
                    :before-upload="beforeVideoUpload"
                    :on-success="onVideoUploadSuccess"
                    :on-error="onVideoUploadError"
                    :on-progress="onVideoUploadProgress"
                    :on-remove="onVideoRemove"
                    :file-list="videoFileList"
                    :limit="1"
                    accept=".mp4,.avi,.mov,.wmv,.flv,.mkv"
                    drag
                    :show-file-list="false"
                  >
                    <i class="el-icon-upload"></i>
                    <div class="el-upload__text">将视频文件拖到此处，或<em>点击上传</em></div>
                    <div class="el-upload__tip" slot="tip">
                      支持 MP4、AVI、MOV、WMV、FLV、MKV 格式，文件大小不超过 500MB
                    </div>
                  </el-upload>
                </div>
                                  <div class="video-preview" v-if="videoForm.videoUrl">
                    <p><strong>已上传视频：</strong>{{ getVideoFileName(videoForm.videoUrl) }}</p>
                    <video 
                      :src="getVideoUrl(videoForm.videoUrl)" 
                      controls 
                      style="width: 300px; height: 180px; margin-top: 10px;"
                    />
                    <div class="video-actions">
                      <el-button size="mini" type="danger" @click="onVideoRemove">更换视频</el-button>
                    </div>
                  </div>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="封面图片" prop="coverImage">
                <div v-if="!videoForm.coverImage">
                  <el-upload
                    class="cover-uploader"
                    :action="uploadUrl"
                    :headers="uploadHeaders"
                    :data="uploadData"
                    :before-upload="beforeImageUpload"
                    :on-success="onImageUploadSuccess"
                    :on-error="onImageUploadError"
                    :on-remove="onImageRemove"
                    :file-list="coverFileList"
                    :limit="1"
                    accept="image/*"
                    list-type="picture-card"
                    :show-file-list="false"
                  >
                    <i class="el-icon-plus"></i>
                  </el-upload>
                </div>
                                  <div class="cover-preview" v-if="videoForm.coverImage">
                    <p><strong>已上传封面：</strong></p>
                    <el-image 
                      :src="getImageUrl(videoForm.coverImage)" 
                      style="width: 200px; height: 150px; object-fit: cover; border-radius: 4px;"
                      :preview-src-list="[getImageUrl(videoForm.coverImage)]"
                      fit="cover"
                    />
                    <div class="cover-actions">
                      <el-button size="mini" type="danger" @click="onImageRemove">更换封面</el-button>
                    </div>
                  </div>
                  <div class="upload-tip">建议尺寸：16:9，支持 JPG、PNG 格式</div>
              </el-form-item>
            </el-col>
          </el-row>
          
          <el-form-item>
            <el-button type="primary" @click="handleSubmit" :loading="submitLoading">
              {{ isEdit ? '更新视频' : '发布视频' }}
            </el-button>
            <el-button @click="goBack">取消</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script>
import videoApi from '@/api/modules/videoApi'
import categoryApi from '@/api/modules/categoryApi'
import { getImageUrl } from '@/utils/imageUtils'

export default {
  name: 'VideoAdd',
  data() {
    return {
      isEdit: false,
      submitLoading: false,
      categories: [],
      videoForm: {
        title: '',
        description: '',
        videoUrl: '',
        coverImage: '',
        duration: 0,
        categoryId: '',
        author: '',
        status: 1
      },
      videoRules: {
        title: [
          { required: true, message: '请输入视频标题', trigger: 'blur' }
        ],
        description: [
          { required: true, message: '请输入视频描述', trigger: 'blur' },
          { max: 500, message: '描述长度不能超过500个字符', trigger: 'blur' }
        ],
        videoUrl: [
          { required: true, message: '请上传视频文件', trigger: 'change' }
        ],
        categoryId: [
          { required: true, message: '请选择分类', trigger: 'change' }
        ],
        author: [
          { required: true, message: '请输入作者', trigger: 'blur' }
        ],
        duration: [
          { required: true, message: '请输入视频时长', trigger: 'blur' }
        ]
      },
      // 文件上传相关
      uploadUrl: '/api/file/upload',
      uploadHeaders: {},
      uploadData: {},
      videoFileList: [],
      coverFileList: [],
      uploadProgress: 0
    }
  },

  mounted() {
    this.fetchCategories()
    this.checkEditMode()
  },

  methods: {
    // 检查是否为编辑模式
    checkEditMode() {
      const videoId = this.$route.params.id
      if (videoId) {
        this.isEdit = true
        this.fetchVideo(videoId)
      }
    },
    getImageUrl(imagePath) {
      return getImageUrl(imagePath)
    },
    // 获取分类列表
    async fetchCategories() {
      try {
        const response = await categoryApi.getAll()
        // 只显示视频类型的分类
        this.categories = response.data.filter(category => category.type === 'video')
      } catch (error) {
        console.error('获取分类列表失败:', error)
        this.$message.error('获取分类列表失败')
      }
    },

    // 视频文件上传前验证
    beforeVideoUpload(file) {
      const isVideo = file.type.startsWith('video/')
      const isLt500M = file.size / 1024 / 1024 < 500
      
      if (!isVideo) {
        this.$message.error('只能上传视频文件!')
        return false
      }
      if (!isLt500M) {
        this.$message.error('视频文件大小不能超过 500MB!')
        return false
      }
      return true
    },

    // 视频文件上传成功
    onVideoUploadSuccess(response, file) {
      if (response.code === 200 && response.data && response.data.length > 0) {
        const fileResult = response.data[0]
        this.videoForm.videoUrl = fileResult.url
        this.videoFileList = [file]
        this.$message.success('视频上传成功')
      } else {
        this.$message.error('视频上传失败')
      }
    },

    // 视频文件上传失败
    onVideoUploadError() {
      this.$message.error('视频上传失败')
    },

    // 视频文件上传进度
    onVideoUploadProgress(event, file) {
      this.uploadProgress = Math.round(event.percent)
    },

    // 图片文件上传前验证
    beforeImageUpload(file) {
      const isImage = file.type.startsWith('image/')
      const isLt2M = file.size / 1024 / 1024 < 2
      
      if (!isImage) {
        this.$message.error('只能上传图片文件!')
        return false
      }
      if (!isLt2M) {
        this.$message.error('图片文件大小不能超过 2MB!')
        return false
      }
      return true
    },

    // 图片文件上传成功
    onImageUploadSuccess(response, file) {
      if (response.code === 200 && response.data && response.data.length > 0) {
        const fileResult = response.data[0]
        this.videoForm.coverImage = fileResult.url
        this.coverFileList = [file]
        this.$message.success('封面图片上传成功')
      } else {
        this.$message.error('封面图片上传失败')
      }
    },

    // 图片文件上传失败
    onImageUploadError() {
      this.$message.error('封面图片上传失败')
    },

    // 视频文件删除
    onVideoRemove(file, fileList) {
      this.videoForm.videoUrl = ''
      this.videoFileList = []
      this.$message.success('视频文件已移除')
    },

    // 封面图片删除
    onImageRemove(file, fileList) {
      this.videoForm.coverImage = ''
      this.coverFileList = []
      this.$message.success('封面图片已移除')
    },

    // 获取视频文件名
    getVideoFileName(url) {
      if (!url) return ''
      return url.split('/').pop()
    },

    // 获取图片文件名
    getImageFileName(url) {
      if (!url) return ''
      return url.split('/').pop()
    },

    // 获取视频完整URL
    getVideoUrl(url) {
      if (!url) return ''
      if (url.startsWith('http')) return url
      return `${window.location.origin}/api${url}`
    },

    // 获取视频详情
    async fetchVideo(id) {
      try {
        const response = await videoApi.getById(id)
        this.videoForm = { ...response.data }
        
        // 编辑模式下，设置文件列表以显示已上传的文件
        if (this.isEdit) {
          this.setFileListsForEdit()
        }
      } catch (error) {
        console.error('获取视频详情失败:', error)
        this.$message.error('获取视频详情失败')
        this.goBack()
      }
    },

    // 编辑模式下设置文件列表
    setFileListsForEdit() {
      // 设置视频文件列表
      if (this.videoForm.videoUrl) {
        const videoFileName = this.getVideoFileName(this.videoForm.videoUrl)
        this.videoFileList = [{
          name: videoFileName,
          url: this.getVideoUrl(this.videoForm.videoUrl),
          status: 'success'
        }]
      }
      
      // 设置封面图片列表
      if (this.videoForm.coverImage) {
        const imageFileName = this.getImageFileName(this.videoForm.coverImage)
        this.coverFileList = [{
          name: imageFileName,
          url: this.getImageUrl(this.videoForm.coverImage),
          status: 'success'
        }]
      }
    },

    // 提交表单
    handleSubmit() {
      this.$refs.videoForm.validate(async (valid) => {
        if (valid) {
          this.submitLoading = true
          try {
            if (this.isEdit) {
              await videoApi.update(this.videoForm.id, this.videoForm)
              this.$message.success('更新成功')
            } else {
              await videoApi.add(this.videoForm)
              this.$message.success('创建成功')
            }
            this.goBack()
          } catch (error) {
            console.error('操作失败:', error)
            this.$message.error(this.isEdit ? '更新失败' : '创建失败')
          } finally {
            this.submitLoading = false
          }
        }
      })
    },

    // 返回上一页
    goBack() {
      this.$router.go(-1)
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

.video-uploader {
  width: 100%;
  
  .el-upload-dragger {
    width: 100%;
    height: 180px;
  }
  
  .el-upload__text {
    margin-top: 10px;
    
    em {
      color: #409EFF;
      font-style: normal;
    }
  }
  
  .el-upload__tip {
    margin-top: 10px;
    color: #909399;
    font-size: 12px;
  }
}

.cover-uploader {
  .el-upload--picture-card {
    width: 120px;
    height: 80px;
    line-height: 80px;
  }
  
  .el-upload__tip {
    margin-top: 10px;
    color: #909399;
    font-size: 12px;
  }
}

.cover-preview {
  margin-top: 15px;
  
  p {
    margin-bottom: 10px;
    font-weight: 500;
  }
  
  .cover-actions {
    margin-top: 10px;
  }
}

.video-preview {
  margin-top: 15px;
  
  p {
    margin-bottom: 10px;
    font-weight: 500;
  }
  
  .video-actions {
    margin-top: 10px;
  }
}

.video-preview {
  margin-top: 15px;
  padding: 15px;
  background: #f5f7fa;
  border-radius: 4px;
  
  p {
    margin: 0 0 10px 0;
    color: #606266;
    font-size: 14px;
  }
}

.cover-preview {
  margin-top: 15px;
  
  p {
    margin: 0 0 10px 0;
    color: #606266;
    font-size: 14px;
  }
}

.image-preview {
  margin-top: 10px;
}

.upload-tip {
  margin-top: 10px;
  color: #909399;
  font-size: 12px;
}
</style>
