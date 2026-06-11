package com.warmer.web.service;

import com.warmer.web.entity.Video;

import java.util.List;

/**
 * 视频服务接口
 */
public interface VideoService {

    /**
     * 根据主键删除
     */
    boolean deleteById(Integer id);

    /**
     * 插入视频
     */
    boolean insert(Video video);

    /**
     * 根据主键查询
     */
    Video getById(Integer id);

    /**
     * 更新视频
     */
    boolean update(Video video);

    /**
     * 分页查询视频
     */
    List<Video> getByPage(int pageNum, int pageSize);

    /**
     * 分页查询视频（带搜索条件）
     */
    List<Video> getByPageWithSearch(int pageNum, int pageSize, String title, Integer categoryId, Integer status);

    /**
     * 查询视频总数
     */
    int getCount();

    /**
     * 查询视频总数（带搜索条件）
     */
    int getCountWithSearch(String title, Integer categoryId, Integer status);

    /**
     * 根据分类ID查询视频
     */
    List<Video> getByCategoryId(Integer categoryId);

    /**
     * 根据状态查询视频
     */
    List<Video> getByStatus(Integer status);

    /**
     * 根据标题搜索视频
     */
    List<Video> getByTitle(String title);

    /**
     * 根据作者查询视频
     */
    List<Video> getByAuthor(String author);

    /**
     * 增加播放次数
     */
    boolean incrementViewCount(Integer id);

    /**
     * 查询热门视频
     */
    List<Video> getHotVideos(int limit);

    /**
     * 查询最新视频
     */
    List<Video> getLatestVideos(int limit);
}
