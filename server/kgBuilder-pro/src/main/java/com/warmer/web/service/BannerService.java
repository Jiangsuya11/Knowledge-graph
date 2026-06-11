package com.warmer.web.service;

import com.warmer.web.entity.Banner;

import java.util.List;

/**
 * 轮播图服务接口
 */
public interface BannerService {

    /**
     * 根据主键删除轮播图
     */
    boolean deleteById(Integer id);

    /**
     * 新增轮播图
     */
    boolean save(Banner banner);

    /**
     * 根据主键查询轮播图
     */
    Banner getById(Integer id);

    /**
     * 更新轮播图
     */
    boolean update(Banner banner);

    /**
     * 查询所有启用的轮播图
     */
    List<Banner> getAllEnabled();

    /**
     * 分页查询轮播图
     */
    List<Banner> getByPage(int pageNum, int pageSize);

    /**
     * 分页查询轮播图（带搜索条件）
     */
    List<Banner> getByPageWithSearch(int pageNum, int pageSize, String title, Integer status);

    /**
     * 查询轮播图总数
     */
    int getCount();

    /**
     * 查询轮播图总数（带搜索条件）
     */
    int getCountWithSearch(String title, Integer status);

    /**
     * 根据状态查询轮播图
     */
    List<Banner> getByStatus(Integer status);

    /**
     * 根据排序查询轮播图
     */
    List<Banner> getBySortOrder();

    /**
     * 启用/禁用轮播图
     */
    boolean updateStatus(Integer id, Integer status);

    /**
     * 更新轮播图排序
     */
    boolean updateSortOrder(Integer id, Integer sortOrder);
}
