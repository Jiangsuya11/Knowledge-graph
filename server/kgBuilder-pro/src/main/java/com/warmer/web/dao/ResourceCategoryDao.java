package com.warmer.web.dao;

import com.warmer.web.entity.ResourceCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 资源分类数据访问接口
 */
@Mapper
public interface ResourceCategoryDao {

    /**
     * 根据主键删除
     */
    int deleteByPrimaryKey(Integer id);

    /**
     * 插入记录
     */
    int insert(ResourceCategory record);

    /**
     * 根据主键查询
     */
    ResourceCategory selectByPrimaryKey(Integer id);

    /**
     * 根据主键更新
     */
    int updateByPrimaryKey(ResourceCategory record);

    /**
     * 根据父分类ID查询
     */
    List<ResourceCategory> selectByParentId(Integer parentId);

    /**
     * 根据类型查询
     */
    List<ResourceCategory> selectByType(String type);

    /**
     * 查询所有分类
     */
    List<ResourceCategory> selectAll();

    /**
     * 查询所有分类（包括禁用）
     */
    List<ResourceCategory> selectAllForAdmin();

    /**
     * 查询树形结构
     */
    List<ResourceCategory> selectTree();

    /**
     * 根据状态查询
     */
    List<ResourceCategory> selectByStatus(Integer status);

    /**
     * 查询分类总数
     */
    int selectCount();

    /**
     * 检查是否有子分类
     */
    int checkHasChildren(Integer id);

    /**
     * 更新排序
     */
    int updateSortOrder(@Param("id") Integer id, @Param("sortOrder") Integer sortOrder);

    /**
     * 更新状态
     */
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);

    /**
     * 分页查询分类
     */
    List<ResourceCategory> selectByPage(@Param("offset") int offset, @Param("pageSize") int pageSize);

    /**
     * 分页查询分类（带搜索条件）
     */
    List<ResourceCategory> selectByPageWithSearch(@Param("offset") int offset, @Param("pageSize") int pageSize, 
                                                 @Param("name") String name, @Param("type") String type, @Param("status") Integer status);

    /**
     * 查询分类总数（带搜索条件）
     */
    int selectCountWithSearch(@Param("name") String name, @Param("type") String type, @Param("status") Integer status);
}
