package com.warmer.web.dao;

import com.warmer.web.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 文章数据访问接口
 */
@Mapper
public interface ArticleDao {

    /**
     * 根据主键删除
     */
    int deleteByPrimaryKey(Integer id);

    /**
     * 插入记录
     */
    int insert(Article record);

    /**
     * 根据主键查询
     */
    Article selectByPrimaryKey(Integer id);

    /**
     * 根据主键更新
     */
    int updateByPrimaryKey(Article record);

    /**
     * 分页查询文章
     */
    List<Article> selectByPage(@Param("offset") int offset, @Param("limit") int limit);

    /**
     * 分页查询文章（带搜索条件）
     */
    List<Article> selectByPageWithSearch(@Param("offset") int offset, @Param("limit") int limit, 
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
    List<Article> selectByCategoryId(Integer categoryId);

    /**
     * 根据状态查询
     */
    List<Article> selectByStatus(Integer status);

    /**
     * 根据标题搜索
     */
    List<Article> selectByTitle(@Param("title") String title);

    /**
     * 根据作者查询
     */
    List<Article> selectByAuthor(String author);

    /**
     * 增加浏览次数
     */
    int incrementViewCount(Integer id);

    /**
     * 查询热门文章
     */
    List<Article> selectHotArticles(@Param("limit") int limit);

    /**
     * 查询最新文章
     */
    List<Article> selectLatestArticles(@Param("limit") int limit);
}
