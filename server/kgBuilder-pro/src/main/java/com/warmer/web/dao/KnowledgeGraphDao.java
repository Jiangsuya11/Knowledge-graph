package com.warmer.web.dao;

import com.warmer.web.entity.KgDomain;
import com.warmer.web.entity.KgNodeDetail;
import com.warmer.web.entity.KgNodeDetailFile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface KnowledgeGraphDao {
	List<KgDomain> getDomains();
	List<KgDomain> getAllDomains();
	List<KgDomain> getRecommendDomainList();
	List<KgDomain> getDomainList(@Param("domainName")String domainName, @Param("type")Integer type,@Param("commend")Integer commend);
	void saveDomain(KgDomain map);
	void updateDomain(KgDomain map);
	void updateStatus(@Param("id") Integer id, @Param("status") Integer status);
	void deleteDomain(@Param("id") Integer id);
	
	/**
	 * 删除图谱相关的节点数据
	 */
	void deleteDomainNodes(@Param("domainId") Integer domainId);
	
	/**
	 * 删除图谱相关的节点详情数据
	 */
	void deleteDomainNodeDetails(@Param("domainId") Integer domainId);
	
	/**
	 * 删除图谱相关的节点文件数据
	 */
	void deleteDomainNodeFiles(@Param("domainId") Integer domainId);
	List<KgDomain> getDomainByName(@Param("domainName") String domainName);
	List<KgDomain> getDomainById(@Param("domainId")Integer domainId);
	KgDomain selectById(@Param("domainId")Integer domainId);

	void saveNodeImage(@Param("maplist") List<Map<String, Object>> mapList);
	void saveNodeContent(@Param("params") Map<String, Object> map);
	void updateNodeContent(@Param("params") Map<String, Object> map);
	List<KgNodeDetailFile> getNodeImageList(@Param("domainId") Integer domainId, @Param("nodeId") Integer nodeId);
	List<KgNodeDetail> getNodeContent(@Param("domainId") Integer domainId, @Param("nodeId") Integer nodeId);
	void deleteNodeImage(@Param("domainId") Integer domainId,@Param("nodeId") Integer nodeId);
	
	/**
	 * 获取知识图谱总数
	 */
	Integer getDomainCount();
	
	/**
	 * 根据领域获取节点列表
	 */
	List<Map<String, Object>> getNodesByDomain(@Param("domain") String domain);
	
	/**
	 * 根据领域获取关系列表
	 */
	List<Map<String, Object>> getLinksByDomain(@Param("domain") String domain);
	
	/**
	 * 在指定领域中搜索节点
	 */
	List<Map<String, Object>> searchNodesByDomain(@Param("domain") String domain, @Param("keyword") String keyword);
	
	/**
	 * 根据领域获取启用的节点列表
	 */
	List<Map<String, Object>> getEnabledNodesByDomain(@Param("domain") String domain);
	
	/**
	 * 根据领域获取启用的关系列表
	 */
	List<Map<String, Object>> getEnabledLinksByDomain(@Param("domain") String domain);
}
