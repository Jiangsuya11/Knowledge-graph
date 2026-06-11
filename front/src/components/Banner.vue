<template>
  <div class="banner">
    <el-carousel height="400px" :interval="5000" arrow="hover">
      <el-carousel-item v-for="(banner, index) in banners" :key="index">
        <div class="banner-item" :style="{ backgroundImage: `url(${getImageUrl(banner.imageUrl)})` }">
          <div class="banner-content">
            <h2 class="banner-title">{{ banner.title }}</h2>
            <el-button v-if="banner.linkUrl" type="primary" size="large" @click="handleBannerClick(banner)">
              了解更多
            </el-button>
          </div>
        </div>
      </el-carousel-item>
    </el-carousel>
  </div>
</template>

<script>
import { bannerApi } from '@/api/modules/bannerApi'

export default {
  name: 'Banner',
  data() {
    return {
      banners: [],
      loading: false
    }
  },
  created() {
    this.fetchBanners()
  },
  methods: {
    // 获取启用的轮播图
    async fetchBanners() {
      this.loading = true
      try {
        const response = await bannerApi.getAllEnabled()
        // 由于request.js已经处理了code=200的情况，直接返回res.data
        this.banners = response.data
      } catch (error) {
        console.error('获取轮播图失败:', error)
        // 如果获取失败，使用默认数据
        this.banners = this.getDefaultBanners()
      } finally {
        this.loading = false
      }
    },

    // 获取默认轮播图数据
    getDefaultBanners() {
      return [
        {
          title: '传承红色基因',
          description: '深入学习党史，传承红色基因，弘扬革命精神',
          imageUrl: '/file/banners/banner1.jpg',
          linkUrl: '/articles'
        },
        {
          title: '党史知识图谱',
          description: '构建完整的党史知识体系，助力党史学习教育',
          imageUrl: '/file/banners/banner2.jpg',
          linkUrl: '/knowledge-graph'
        },
        {
          title: '党史教育视频',
          description: '观看党史教育视频，重温光辉历程',
          imageUrl: '/file/banners/banner3.jpg',
          linkUrl: '/videos'
        }
      ]
    },

    handleBannerClick(banner) {
      if (banner.linkUrl && banner.linkUrl.startsWith('http')) {
        window.open(banner.linkUrl, '_blank')
      } else if (banner.linkUrl) {
        this.$router.push(banner.linkUrl)
      }
    },

    // 获取图片完整URL
    getImageUrl(imagePath) {
      if (!imagePath) return ''
      if (imagePath.startsWith('http')) return imagePath
      
      // 如果是本地路径，拼接完整的URL
      if (imagePath.startsWith('/file/')) {
        return `${window.location.origin}/api${imagePath}`
      }
      
      return imagePath
    }
  }
}
</script>

<style lang="scss" scoped>
.banner {
  margin-bottom: 40px;
  
  .banner-item {
    height: 400px;
    background-size: cover;
    background-position: center;
    background-repeat: no-repeat;
    position: relative;
    
    @media (max-width: 768px) {
      height: 300px;
    }
    
    @media (max-width: 480px) {
      height: 250px;
    }
    
    &::before {
      content: '';
      position: absolute;
      top: 0;
      left: 0;
      right: 0;
      bottom: 0;
      background: rgba(0, 0, 0, 0.4);
    }
  }
  
  .banner-content {
    position: absolute;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
    text-align: center;
    color: white;
    z-index: 1;
    max-width: 600px;
    padding: 0 20px;
    
    @media (max-width: 768px) {
      max-width: 500px;
      padding: 0 15px;
    }
    
    @media (max-width: 480px) {
      max-width: 400px;
      padding: 0 10px;
    }
  }
  
  .banner-title {
    font-size: 42px;
    font-weight: bold;
    margin-bottom: 30px;
    text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.5);
    
    @media (max-width: 768px) {
      font-size: 32px;
      margin-bottom: 25px;
    }
    
    @media (max-width: 480px) {
      font-size: 24px;
      margin-bottom: 20px;
    }
  }
  
  .el-button {
    background: rgba(196, 30, 58, 0.9);
    border: 2px solid white;
    font-size: 18px;
    padding: 14px 32px;
    height: 48px;
    border-radius: 6px;
    
    @media (max-width: 768px) {
      font-size: 16px;
      padding: 12px 28px;
      height: 44px;
    }
    
    @media (max-width: 480px) {
      font-size: 15px;
      padding: 10px 24px;
      height: 40px;
    }
    
    &:hover {
      background: rgba(196, 30, 58, 1);
      transform: translateY(-2px);
      box-shadow: 0 4px 12px rgba(0, 0, 0, 0.3);
    }
  }
}

</style>
