package com.warmer.web.dao;

import com.warmer.web.entity.Banner;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 轮播图数据访问接口
 */
@Mapper
public interface BannerDao {

    /**
     * 根据主键删除
     */
    int deleteByPrimaryKey(Integer id);

    /**
     * 插入记录
     */
    int insert(Banner record);

    /**
     * 根据主键查询
     */
    Banner selectByPrimaryKey(Integer id);

    /**
     * 根据主键更新
     */
    int updateByPrimaryKey(Banner record);

    /**
     * 查询所有启用的轮播图
     */
    List<Banner> selectAllEnabled();

    /**
     * 分页查询轮播图
     */
    List<Banner> selectByPage(@Param("offset") int offset, @Param("limit") int limit);

    /**
     * 分页查询轮播图（带搜索条件）
     */
    List<Banner> selectByPageWithSearch(@Param("offset") int offset, @Param("limit") int limit, 
                                       @Param("title") String title, @Param("status") Integer status);

    /**
     * 查询总数
     */
    int selectCount();

    /**
     * 查询总数（带搜索条件）
     */
    int selectCountWithSearch(@Param("title") String title, @Param("status") Integer status);

    /**
     * 根据状态查询
     */
    List<Banner> selectByStatus(Integer status);

    /**
     * 根据排序查询
     */
    List<Banner> selectBySortOrder();

    /**
     * 更新状态
     */
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);

    /**
     * 更新排序
     */
    int updateSortOrder(@Param("id") Integer id, @Param("sortOrder") Integer sortOrder);
}
