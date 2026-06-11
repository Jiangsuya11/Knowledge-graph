package com.warmer.web.service;

import com.warmer.web.entity.Article;

import java.util.List;

/**
 * 文章服务接口
 */
public interface ArticleService {

    /**
     * 根据主键删除文章
     */
    boolean deleteById(Integer id);

    /**
     * 新增文章
     */
    boolean save(Article article);

    /**
     * 根据主键查询文章
     */
    Article getById(Integer id);

    /**
     * 更新文章
     */
    boolean update(Article article);

    /**
     * 分页查询文章
     */
    List<Article> getByPage(int pageNum, int pageSize);

    /**
     * 分页查询文章（带搜索条件）
     */
    List<Article> getByPageWithSearch(int pageNum, int pageSize, String title, Integer categoryId, Integer status);

    /**
     * 查询文章总数
     */
    int getCount();

    /**
     * 查询文章总数（带搜索条件）
     */
    int getCountWithSearch(String title, Integer categoryId, Integer status);

    /**
     * 根据分类ID查询文章
     */
    List<Article> getByCategoryId(Integer categoryId);

    /**
     * 根据状态查询文章
     */
    List<Article> getByStatus(Integer status);

    /**
     * 根据标题搜索文章
     */
    List<Article> searchByTitle(String title);

    /**
     * 根据作者查询文章
     */
    List<Article> getByAuthor(String author);

    /**
     * 增加浏览次数
     */
    boolean incrementViewCount(Integer id);

    /**
     * 查询热门文章
     */
    List<Article> getHotArticles(int limit);

    /**
     * 查询最新文章
     */
    List<Article> getLatestArticles(int limit);

    /**
     * 发布文章
     */
    boolean publish(Integer id);

    /**
     * 下架文章
     */
    boolean unpublish(Integer id);

    /**
     * 根据分类和状态查询文章
     */
    List<Article> getByCategoryAndStatus(Integer categoryId, Integer status);
}
