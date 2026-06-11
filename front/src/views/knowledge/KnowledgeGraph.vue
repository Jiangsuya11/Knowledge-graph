 <template>
  <div class="knowledge-graph">
    <Header />
    
    <!-- 图谱显示区域 -->
    <div class="graph-container">
      <div class="graph-header">
        <h2>知识图谱</h2>
        <!-- <p>查看和浏览知识图谱，支持缩放和移动，仅限查看模式</p> -->
      </div>
      
      <!-- 图谱选择器 -->
      <div class="graph-selector">
        <el-select 
          v-model="selectedGraphId" 
          placeholder="请选择要查看的图谱"
          @change="onGraphChange"
          style="width: 300px;"
        >
          <el-option
            v-for="graph in graphList"
            :key="graph.id"
            :label="graph.name"
            :value="graph.id"
          />
        </el-select>
      </div>
      
      <!-- kgbuilder组件容器 -->
      <div class="kgbuilder-container" v-if="selectedGraphId">
        <KgBuilder 
          :domain="selectedGraphName"
          :domainId="selectedGraphId"
          :isAdmin="false"
          :readonly="true"
        />
      </div>
      
      <!-- 提示信息 -->
      <div v-else class="empty-tip">
        <el-empty description="请选择一个图谱进行查看">
          <el-button type="primary" @click="loadDefaultGraph">查看示例图谱</el-button>
        </el-empty>
      </div>
    </div>
  </div>
 </template>

 <script>
import Header from '@/components/Header.vue'
import KgBuilder from '@/views/kgbuilder/index.vue'
import knowledgeGraphApi from '@/api/modules/knowledgeGraphApi'

export default {  
  name: 'KnowledgeGraph',
  components: {
    Header,
    KgBuilder
  },
  data() {
    return {
      graphList: [],
      selectedGraphId: null,
      selectedGraphName: '',
      loading: false
    }
  },
  
  mounted() {
    this.loadGraphList()
    
    // 检查URL参数，如果有ID参数则自动选择该图谱
    this.checkUrlParams()
  },
  
  methods: {
    
    // 检查URL参数
    checkUrlParams() {
      const graphId = this.$route.params.id
      if (graphId && this.graphList.length > 0) {
        // 查找对应的图谱
        const targetGraph = this.graphList.find(graph => graph.id == graphId)
        if (targetGraph) {
          this.onGraphChange(targetGraph.id)
        }
      }
    },
    
    // 加载图谱列表
    async loadGraphList() {
      this.loading = true
      try {
        const result = await knowledgeGraphApi.getGraphList()
        if (result.code === 200) {
          this.graphList = result.data || []
          if (this.graphList.length > 0) {
            // 加载完图谱列表后，再次检查URL参数
            this.checkUrlParams()
          }
        } else {
          this.$message.error(result.message || '获取图谱列表失败')
          // 如果API失败，使用默认数据
          this.loadDefaultData()
        }
      } catch (error) {
        console.error('获取图谱列表失败:', error)
        this.$message.error('获取图谱列表失败')
        // 如果API失败，使用默认数据
        this.loadDefaultData()
      } finally {
        this.loading = false
      }
    },
    
    // 加载默认数据（API失败时的备用方案）
    loadDefaultData() {
      this.graphList = [
        { id: 1, name: '党史知识图谱', domain: '党史知识图谱' },
        { id: 2, name: '党建理论图谱', domain: '党建理论图谱' },
        { id: 3, name: '政策法规图谱', domain: '政策法规图谱' }
      ]
      if (this.graphList.length > 0) {
        // 加载完默认数据后，检查URL参数
        this.checkUrlParams()
      }
    },
    
    // 图谱选择改变
    onGraphChange(graphId) {
      this.selectedGraphId = graphId
      const selectedGraph = this.graphList.find(g => g.id === graphId)
      if (selectedGraph) {
        this.selectedGraphName = selectedGraph.name
      }
    },
    
    // 加载默认图谱
    loadDefaultGraph() {
      if (this.graphList.length > 0) {
        this.onGraphChange(this.graphList[0].id)
      }
    },
    

   }
 }
</script>

<style lang="scss" scoped>
.knowledge-graph {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  
  .graph-container {
    flex: 1;
    padding: 20px;
    
    .graph-header {
      text-align: center;
      margin-bottom: 30px;
      
      h2 {
        color: #333;
        margin: 0 0 10px 0;
        font-size: 28px;
        font-weight: 600;
      }
      
      p {
        color: #666;
        font-size: 16px;
        margin: 0;
      }
    }
    
    .graph-selector {
      text-align: center;
      margin-bottom: 30px;
    }
    
    .kgbuilder-container {
      background: white;
      border-radius: 8px;
      box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
      min-height: 600px;
    }
    
    .empty-tip {
      text-align: center;
      padding: 60px 20px;
      background: white;
      border-radius: 8px;
      box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
    }
  }
}

// 响应式设计
@media (max-width: 768px) {
  .knowledge-graph {
    .graph-container {
      padding: 10px;
      
      .graph-header {
        h2 {
          font-size: 24px;
        }
        
        p {
          font-size: 14px;
        }
      }
      
      .kgbuilder-container {
        min-height: 500px;
      }
    }
  }
}
</style>
