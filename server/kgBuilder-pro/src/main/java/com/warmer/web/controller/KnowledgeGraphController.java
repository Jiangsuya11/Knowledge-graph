package com.warmer.web.controller;

import com.warmer.web.result.CommonResult;
import com.warmer.web.entity.KgDomain;
import com.warmer.web.service.KnowledgeGraphService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 知识图谱控制器
 */
@RestController
@RequestMapping("/kg")
public class KnowledgeGraphController {

    @Autowired
    private KnowledgeGraphService knowledgeGraphService;

    /**
     * 获取知识图谱总数
     */
    @GetMapping("/count")
    public CommonResult<Integer> getCount() {
        try {
            Integer count = knowledgeGraphService.getDomainCount();
            return CommonResult.success(count);
        } catch (Exception e) {
            return CommonResult.failed("获取知识图谱总数失败：" + e.getMessage());
        }
    }

    /**
     * 获取所有启用的知识图谱
     */
    @GetMapping("/list")
    public CommonResult<List<KgDomain>> getGraphList() {
        try {
            List<KgDomain> graphs = knowledgeGraphService.getDomains();
            return CommonResult.success(graphs);
        } catch (Exception e) {
            return CommonResult.failed("获取知识图谱列表失败：" + e.getMessage());
        }
    }

    /**
     * 分页查询知识图谱
     */
    @GetMapping("/page")
    public CommonResult<Map<String, Object>> getByPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer type,
            @RequestParam(required = false) Integer status) {
        try {
            // 获取所有图谱，然后进行筛选和分页
            List<KgDomain> allGraphs = knowledgeGraphService.getAllDomains();
            List<KgDomain> filteredGraphs = new ArrayList<>();
            
            // 根据搜索条件筛选
            for (KgDomain graph : allGraphs) {
                boolean match = true;
                
                // 名称筛选
                if (name != null && !name.trim().isEmpty()) {
                    if (!graph.getName().toLowerCase().contains(name.toLowerCase())) {
                        match = false;
                    }
                }
                
                // 状态筛选
                if (status != null) {
                    if (!status.equals(graph.getStatus())) {
                        match = false;
                    }
                }
                
                if (match) {
                    filteredGraphs.add(graph);
                }
            }
            
            // 计算分页
            int total = filteredGraphs.size();
            int startIndex = (pageNum - 1) * pageSize;
            int endIndex = Math.min(startIndex + pageSize, total);
            
            List<KgDomain> pagedGraphs = filteredGraphs.subList(startIndex, endIndex);
            
            Map<String, Object> result = new HashMap<>();
            result.put("graphs", pagedGraphs);
            result.put("total", total);
            result.put("pageNum", pageNum);
            result.put("pageSize", pageSize);
            
            return CommonResult.success(result);
        } catch (Exception e) {
            return CommonResult.failed("分页查询知识图谱失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID获取知识图谱
     */
    @GetMapping("/{id}")
    public CommonResult<KgDomain> getById(@PathVariable Integer id) {
        try {
            KgDomain graph = knowledgeGraphService.selectById(id);
            if (graph != null) {
                return CommonResult.success(graph);
            } else {
                return CommonResult.failed("知识图谱不存在");
            }
        } catch (Exception e) {
            return CommonResult.failed("获取知识图谱失败：" + e.getMessage());
        }
    }

    /**
     * 创建知识图谱
     */
    @PostMapping
    public CommonResult<Integer> create(@RequestBody KgDomain graph) {
        try {
            Integer id = knowledgeGraphService.saveDomain(graph);
            return CommonResult.success(id);
        } catch (Exception e) {
            return CommonResult.failed("创建知识图谱失败：" + e.getMessage());
        }
    }

    /**
     * 更新知识图谱
     */
    @PutMapping("/{id}")
    public CommonResult<Boolean> update(@PathVariable Integer id, @RequestBody KgDomain graph) {
        try {
            graph.setId(id);
            knowledgeGraphService.updateDomain(graph);
            return CommonResult.success(true);
        } catch (Exception e) {
            return CommonResult.failed("更新知识图谱失败：" + e.getMessage());
        }
    }

    /**
     * 删除知识图谱
     */
    @DeleteMapping("/{id}")
    public CommonResult<Boolean> delete(@PathVariable Integer id) {
        try {
            knowledgeGraphService.deleteDomain(id);
            return CommonResult.success(true);
        } catch (Exception e) {
            return CommonResult.failed("删除知识图谱失败：" + e.getMessage());
        }
    }

    /**
     * 切换知识图谱状态
     */
    @PutMapping("/{id}/status")
    public CommonResult<Boolean> toggleStatus(@PathVariable Integer id, @RequestParam Integer status) {
        try {
            knowledgeGraphService.updateStatus(id, status);
            return CommonResult.success(true);
        } catch (Exception e) {
            return CommonResult.failed("切换状态失败：" + e.getMessage());
        }
    }

    /**
     * 获取推荐知识图谱
     */
    @GetMapping("/recommend")
    public CommonResult<List<KgDomain>> getRecommendGraphs() {
        try {
            List<KgDomain> graphs = knowledgeGraphService.getRecommendDomainList();
            return CommonResult.success(graphs);
        } catch (Exception e) {
            return CommonResult.failed("获取推荐知识图谱失败：" + e.getMessage());
        }
    }

    /**
     * 获取图谱数据（节点和关系）
     */
    @PostMapping("/graph")
    public CommonResult<Map<String, Object>> getGraphData(@RequestBody Map<String, String> request) {
        try {
            String domain = request.get("domain");
            if (domain == null || domain.trim().isEmpty()) {
                return CommonResult.failed("领域参数不能为空");
            }
            
            Map<String, Object> graphData = knowledgeGraphService.getGraphData(domain);
            return CommonResult.success(graphData);
        } catch (Exception e) {
            return CommonResult.failed("获取图谱数据失败：" + e.getMessage());
        }
    }

    /**
     * 搜索节点
     */
    @PostMapping("/search")
    public CommonResult<Map<String, Object>> searchNodes(@RequestBody Map<String, String> request) {
        try {
            String domain = request.get("domain");
            String keyword = request.get("keyword");
            
            if (domain == null || domain.trim().isEmpty()) {
                return CommonResult.failed("领域参数不能为空");
            }
            if (keyword == null || keyword.trim().isEmpty()) {
                return CommonResult.failed("搜索关键词不能为空");
            }
            
            Map<String, Object> searchResult = knowledgeGraphService.searchNodes(domain, keyword);
            return CommonResult.success(searchResult);
        } catch (Exception e) {
            return CommonResult.failed("搜索节点失败：" + e.getMessage());
        }
    }

    /**
     * 获取用户端图谱数据
     */
    @PostMapping("/user/graph")
    public CommonResult<Map<String, Object>> getUserGraphData(@RequestBody Map<String, String> request) {
        try {
            String domain = request.get("domain");
            if (domain == null || domain.trim().isEmpty()) {
                return CommonResult.failed("领域参数不能为空");
            }
            
            Map<String, Object> graphData = knowledgeGraphService.getUserGraphData(domain);
            return CommonResult.success(graphData);
        } catch (Exception e) {
            return CommonResult.failed("获取用户端图谱数据失败：" + e.getMessage());
        }
    }
}
