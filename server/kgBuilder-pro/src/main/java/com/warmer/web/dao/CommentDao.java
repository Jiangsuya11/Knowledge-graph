package com.warmer.web.dao;

import com.warmer.web.entity.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 评论DAO接口
 */
@Mapper
public interface CommentDao {
    
    /**
     * 插入评论
     */
    int insert(Comment comment);
    
    /**
     * 根据ID更新评论
     */
    int updateByPrimaryKey(Comment comment);
    
    /**
     * 根据ID删除评论
     */
    int deleteByPrimaryKey(Integer id);
    
    /**
     * 根据ID查询评论
     */
    Comment selectByPrimaryKey(Integer id);
    
    /**
     * 分页查询评论列表
     */
    List<Comment> selectByPage(@Param("offset") int offset, @Param("limit") int limit);
    
    /**
     * 查询评论总数
     */
    int selectCount();
    
    /**
     * 根据资源类型和ID查询评论
     */
    List<Comment> selectByResource(@Param("resourceType") String resourceType, @Param("resourceId") Integer resourceId);
    
    /**
     * 根据资源类型和ID查询评论数量
     */
    int selectCountByResource(@Param("resourceType") String resourceType, @Param("resourceId") Integer resourceId);
    
    /**
     * 分页查询评论（带搜索）
     */
    List<Comment> selectByPageWithSearch(
        @Param("offset") int offset, 
        @Param("limit") int limit,
        @Param("content") String content,
        @Param("resourceType") String resourceType,
        @Param("status") Integer status
    );
    
    /**
     * 查询评论总数（带搜索）
     */
    int selectCountWithSearch(
        @Param("content") String content,
        @Param("resourceType") String resourceType,
        @Param("status") Integer status
    );
    
    /**
     * 更新评论状态
     */
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
}
