package com.warmer.web.service;


import com.warmer.web.entity.KgDomain;
import com.warmer.web.entity.KgNodeDetail;
import com.warmer.web.entity.KgNodeDetailFile;

import java.util.List;
import java.util.Map;

public interface KnowledgeGraphService {
	List<KgDomain> getDomains();
	List<KgDomain> getAllDomains();
	List<KgDomain> getRecommendDomainList();
	List<KgDomain> getDomainList(String domainName,Integer type,Integer commend);
	Integer saveDomain(KgDomain map);
	Integer quickCreateDomain(String domain,Integer type);
	void updateDomain(KgDomain map);
	void updateStatus(Integer id, Integer status);
	void deleteDomain(Integer id);
	List<KgDomain> getDomainByName(String domainName);
	List<KgDomain> getDomainById(Integer domainId);
	KgDomain selectById(Integer domainId);
	void saveNodeImage(List<Map<String, Object>> mapList);
	void saveNodeContent(Map<String, Object> map);
	void updateNodeContent(Map<String, Object> map);
	List<KgNodeDetailFile> getNodeImageList(Integer domainId, Integer nodeId);
	List<KgNodeDetail> getNodeContent(Integer domainId, Integer nodeId);
	void deleteNodeImage(Integer domainId,Integer nodeId);
	
	/**
	 * 获取知识图谱总数
	 */
	Integer getDomainCount();
	
	/**
	 * 获取图谱数据（节点和关系）
	 */
	Map<String, Object> getGraphData(String domain);
	
	/**
	 * 搜索节点
	 */
	Map<String, Object> searchNodes(String domain, String keyword);
	
	/**
	 * 获取用户端图谱数据
	 */
	Map<String, Object> getUserGraphData(String domain);
}
