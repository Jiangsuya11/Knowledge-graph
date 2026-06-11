package com.warmer.web.service;

import com.warmer.web.entity.ResourceCategory;

import java.util.List;

/**
 * 资源分类服务接口
 */
public interface ResourceCategoryService {

    /**
     * 根据主键删除分类
     */
    boolean deleteById(Integer id);

    /**
     * 新增分类
     */
    boolean save(ResourceCategory category);

    /**
     * 根据主键查询分类
     */
    ResourceCategory getById(Integer id);

    /**
     * 更新分类
     */
    boolean update(ResourceCategory category);

    /**
     * 根据父分类ID查询
     */
    List<ResourceCategory> getByParentId(Integer parentId);

    /**
     * 根据类型查询分类
     */
    List<ResourceCategory> getByType(String type);

    /**
     * 查询所有分类
     */
    List<ResourceCategory> getAll();

    /**
     * 查询所有分类（包括禁用）
     */
    List<ResourceCategory> getAllForAdmin();

    /**
     * 分页查询分类
     */
    List<ResourceCategory> getByPage(int pageNum, int pageSize);

    /**
     * 查询树形结构
     */
    List<ResourceCategory> getTree();

    /**
     * 根据状态查询分类
     */
    List<ResourceCategory> getByStatus(Integer status);

    /**
     * 查询分类总数
     */
    int getCount();

    /**
     * 分页查询分类（带搜索条件）
     */
    List<ResourceCategory> getByPageWithSearch(int pageNum, int pageSize, String name, String type, Integer status);

    /**
     * 查询分类总数（带搜索条件）
     */
    int getCountWithSearch(String name, String type, Integer status);

    /**
     * 检查是否有子分类
     */
    boolean hasChildren(Integer id);

    /**
     * 更新排序
     */
    boolean updateSortOrder(Integer id, Integer sortOrder);

    /**
     * 启用分类
     */
    boolean enable(Integer id);

    /**
     * 禁用分类
     */
    boolean disable(Integer id);

    /**
     * 获取分类路径
     */
    List<ResourceCategory> getCategoryPath(Integer categoryId);

    /**
     * 获取子分类树
     */
    List<ResourceCategory> getSubCategoryTree(Integer parentId);
}
