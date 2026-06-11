package com.warmer.web.service;

import com.warmer.web.entity.Comment;
import java.util.List;

/**
 * 评论服务接口
 */
public interface CommentService {
    
    /**
     * 添加评论
     */
    boolean add(Comment comment);
    
    /**
     * 更新评论
     */
    boolean update(Comment comment);
    
    /**
     * 删除评论
     */
    boolean deleteById(Integer id);
    
    /**
     * 根据ID查询评论
     */
    Comment getById(Integer id);
    
    /**
     * 分页查询评论
     */
    List<Comment> getByPage(int pageNum, int pageSize);
    
    /**
     * 查询评论总数
     */
    int getCount();
    
    /**
     * 根据资源类型和ID查询评论
     */
    List<Comment> getByResource(String resourceType, Integer resourceId);
    
    /**
     * 根据资源类型和ID查询评论数量
     */
    int getCountByResource(String resourceType, Integer resourceId);
    
    /**
     * 分页查询评论（带搜索）
     */
    List<Comment> getByPageWithSearch(int pageNum, int pageSize, String content, String resourceType, Integer status);
    
    /**
     * 查询评论总数（带搜索）
     */
    int getCountWithSearch(String content, String resourceType, Integer status);
    
    /**
     * 启用评论
     */
    boolean enable(Integer id);
    
    /**
     * 禁用评论
     */
    boolean disable(Integer id);
}
