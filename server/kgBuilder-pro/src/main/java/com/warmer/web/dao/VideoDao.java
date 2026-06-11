package com.warmer.web.dao;

import com.warmer.web.entity.Video;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 视频DAO接口
 */
@Mapper
public interface VideoDao {

    /**
     * 根据主键删除
     */
    int deleteByPrimaryKey(Integer id);

    /**
     * 插入记录
     */
    int insert(Video video);

    /**
     * 根据主键查询
     */
    Video selectByPrimaryKey(Integer id);

    /**
     * 根据主键更新
     */
    int updateByPrimaryKey(Video video);

    /**
     * 分页查询视频
     */
    List<Video> selectByPage(@Param("offset") int offset, @Param("limit") int limit);

    /**
     * 分页查询视频（带搜索条件）
     */
    List<Video> selectByPageWithSearch(@Param("offset") int offset, @Param("limit") int limit, 
                                      @Param("title") String title, @Param("categoryId") Integer categoryId, 
                                      @Param("status") Integer status);

    /**
     * 查询总数
     */
    int selectCount();

    /**
     * 查询总数（带搜索条件）
     */
    int selectCountWithSearch(@Param("title") String title, @Param("categoryId") Integer categoryId, 
                             @Param("status") Integer status);

    /**
     * 根据分类ID查询
     */
    List<Video> selectByCategoryId(Integer categoryId);

    /**
     * 根据状态查询
     */
    List<Video> selectByStatus(Integer status);

    /**
     * 根据标题搜索
     */
    List<Video> selectByTitle(String title);

    /**
     * 根据作者查询
     */
    List<Video> selectByAuthor(String author);

    /**
     * 增加播放次数
     */
    int incrementViewCount(Integer id);

    /**
     * 查询热门视频
     */
    List<Video> selectHotVideos(@Param("limit") int limit);

    /**
     * 查询最新视频
     */
    List<Video> selectLatestVideos(@Param("limit") int limit);
}
