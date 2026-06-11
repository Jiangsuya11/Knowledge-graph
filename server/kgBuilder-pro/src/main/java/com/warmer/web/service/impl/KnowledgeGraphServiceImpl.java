package com.warmer.web.service.impl;

import com.warmer.base.util.DateUtil;
import com.warmer.web.dao.KnowledgeGraphDao;
import com.warmer.web.entity.KgDomain;
import com.warmer.web.entity.KgNodeDetail;
import com.warmer.web.entity.KgNodeDetailFile;
import com.warmer.web.service.KnowledgeGraphService;
import com.warmer.web.service.KgGraphService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class KnowledgeGraphServiceImpl implements KnowledgeGraphService {

    @Autowired
    KnowledgeGraphDao knowledgeGraphDao;
    
    @Autowired
    KgGraphService kgGraphService;
    @Override
    public List<KgDomain> getDomains() {
        return knowledgeGraphDao.getDomains();
    }
    
    @Override
    public List<KgDomain> getAllDomains() {
        return knowledgeGraphDao.getAllDomains();
    }

    @Override
    public List<KgDomain> getRecommendDomainList() {
        return knowledgeGraphDao.getRecommendDomainList();
    }

    @Override
    public List<KgDomain> getDomainList(String domainName,Integer type,Integer commend) {
        return knowledgeGraphDao.getDomainList(domainName,type,commend);
    }

    @Override
    public Integer saveDomain(KgDomain map) {
        // 设置默认值
        if (map.getNodeCount() == null) {
            map.setNodeCount(0);
        }
        if (map.getShipCount() == null) {
            map.setShipCount(0);
        }
        if (map.getCreateUser() == null || map.getCreateUser().trim().isEmpty()) {
            map.setCreateUser("admin");
        }
        if (map.getCommend() == null) {
            map.setCommend(0);
        }
        if (map.getStatus() == null) {
            map.setStatus(1);
        }
        
        map.setCreateTime(DateUtil.getDateNow());
        map.setModifyTime(DateUtil.getDateNow());
        knowledgeGraphDao.saveDomain(map);
        return map.getId();
    }

    @Override
    public Integer quickCreateDomain(String domain,Integer type) {
        KgDomain item = new KgDomain();
        item.setName(domain);
        item.setNodeCount(0);
        item.setShipCount(0);
        item.setCreateUser("tc");
        item.setCommend(0);
        item.setType(type);
        item.setStatus(1);
       return  saveDomain(item);
    }

    @Override
    public void updateDomain(KgDomain map) {
        // 设置默认值
        if (map.getNodeCount() == null) {
            map.setNodeCount(0);
        }
        if (map.getShipCount() == null) {
            map.setShipCount(0);
        }
        if (map.getCreateUser() == null || map.getCreateUser().trim().isEmpty()) {
            map.setCreateUser("admin");
        }
        if (map.getCommend() == null) {
            map.setCommend(0);
        }
        if (map.getStatus() == null) {
            map.setStatus(1);
        }
        
        map.setModifyTime(DateUtil.getDateNow());
        knowledgeGraphDao.updateDomain(map);
    }
    
    @Override
    public void updateStatus(Integer id, Integer status) {
        knowledgeGraphDao.updateStatus(id, status);
    }

    @Override
    public void deleteDomain(Integer id) {
        // 先获取图谱信息，用于删除Neo4j中的数据
        KgDomain domain = knowledgeGraphDao.selectById(id);
        if (domain != null) {
            // 删除Neo4j中的图谱数据（节点和关系）
            try {
                kgGraphService.deleteKGDomain(domain.getName());
            } catch (Exception e) {
                // 记录日志，但不阻止删除
                System.err.println("删除Neo4j数据失败：" + e.getMessage());
            }
            
            // 删除MySQL中相关的所有数据
            try {
                // 删除节点文件数据
                knowledgeGraphDao.deleteDomainNodeFiles(id);
                // 删除节点详情数据
                knowledgeGraphDao.deleteDomainNodeDetails(id);
                // 删除节点数据
                knowledgeGraphDao.deleteDomainNodes(id);
            } catch (Exception e) {
                // 记录日志，但不阻止删除
                System.err.println("删除MySQL相关数据失败：" + e.getMessage());
            }
        }
        
        // 最后删除图谱主记录
        knowledgeGraphDao.deleteDomain(id);
    }

    @Override
    public List<KgDomain> getDomainByName(String domainName) {
        return knowledgeGraphDao.getDomainByName(domainName);
    }

    @Override
    public List<KgDomain> getDomainById(Integer domainId) {
        return knowledgeGraphDao.getDomainById(domainId);
    }

    @Override
    public KgDomain selectById(Integer domainId) {
        return knowledgeGraphDao.selectById(domainId);
    }

    @Override
    public void saveNodeImage(List<Map<String, Object>> mapList) {
        knowledgeGraphDao.saveNodeImage(mapList);
    }

    @Override
    public void saveNodeContent(Map<String, Object> map) {
        knowledgeGraphDao.saveNodeContent(map);
    }

    @Override
    public void updateNodeContent(Map<String, Object> map) {
        knowledgeGraphDao.updateNodeContent(map);
    }

    @Override
    public List<KgNodeDetailFile> getNodeImageList(Integer domainId, Integer nodeId) {
        return knowledgeGraphDao.getNodeImageList(domainId,nodeId);
    }

    @Override
    public List<KgNodeDetail> getNodeContent(Integer domainId, Integer nodeId) {
        return knowledgeGraphDao.getNodeContent(domainId,nodeId);
    }

    @Override
    public void deleteNodeImage(Integer domainId, Integer nodeId) {
        knowledgeGraphDao.deleteNodeImage(domainId,nodeId);
    }

    @Override
    public Integer getDomainCount() {
        return knowledgeGraphDao.getDomainCount();
    }

    @Override
    public Map<String, Object> getGraphData(String domain) {
        try {
            // 获取图谱的节点和关系数据
            List<Map<String, Object>> nodes = knowledgeGraphDao.getNodesByDomain(domain);
            List<Map<String, Object>> links = knowledgeGraphDao.getLinksByDomain(domain);
            
            Map<String, Object> result = new HashMap<>();
            result.put("nodes", nodes);
            result.put("links", links);
            return result;
        } catch (Exception e) {
            throw new RuntimeException("获取图谱数据失败：" + e.getMessage());
        }
    }

    @Override
    public Map<String, Object> searchNodes(String domain, String keyword) {
        try {
            // 搜索指定领域中的节点
            List<Map<String, Object>> nodes = knowledgeGraphDao.searchNodesByDomain(domain, keyword);
            List<Map<String, Object>> links = knowledgeGraphDao.getLinksByDomain(domain);
            
            Map<String, Object> result = new HashMap<>();
            result.put("nodes", nodes);
            result.put("links", links);
            return result;
        } catch (Exception e) {
            throw new RuntimeException("搜索节点失败：" + e.getMessage());
        }
    }

    @Override
    public Map<String, Object> getUserGraphData(String domain) {
        try {
            // 获取用户端可见的图谱数据（只包含启用的节点和关系）
            List<Map<String, Object>> nodes = knowledgeGraphDao.getEnabledNodesByDomain(domain);
            List<Map<String, Object>> links = knowledgeGraphDao.getEnabledLinksByDomain(domain);
            
            Map<String, Object> result = new HashMap<>();
            result.put("nodes", nodes);
            result.put("links", links);
            return result;
        } catch (Exception e) {
            throw new RuntimeException("获取用户端图谱数据失败：" + e.getMessage());
        }
    }
}
