package com.warmer.web.service.impl;

import com.warmer.web.dao.CommentDao;
import com.warmer.web.entity.Comment;
import com.warmer.web.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 评论服务实现类
 */
@Service
public class CommentServiceImpl implements CommentService {
    
    @Autowired
    private CommentDao commentDao;
    
    @Override
    public boolean add(Comment comment) {
        comment.setCreateTime(new Date());
        comment.setUpdateTime(new Date());
        comment.setStatus(1); // 默认启用
        return commentDao.insert(comment) > 0;
    }
    
    @Override
    public boolean update(Comment comment) {
        comment.setUpdateTime(new Date());
        return commentDao.updateByPrimaryKey(comment) > 0;
    }
    
    @Override
    public boolean deleteById(Integer id) {
        return commentDao.deleteByPrimaryKey(id) > 0;
    }
    
    @Override
    public Comment getById(Integer id) {
        return commentDao.selectByPrimaryKey(id);
    }
    
    @Override
    public List<Comment> getByPage(int pageNum, int pageSize) {
        int offset = (pageNum - 1) * pageSize;
        return commentDao.selectByPage(offset, pageSize);
    }
    
    @Override
    public int getCount() {
        return commentDao.selectCount();
    }
    
    @Override
    public List<Comment> getByResource(String resourceType, Integer resourceId) {
        return commentDao.selectByResource(resourceType, resourceId);
    }
    
    @Override
    public int getCountByResource(String resourceType, Integer resourceId) {
        return commentDao.selectCountByResource(resourceType, resourceId);
    }
    
    @Override
    public List<Comment> getByPageWithSearch(int pageNum, int pageSize, String content, String resourceType, Integer status) {
        int offset = (pageNum - 1) * pageSize;
        return commentDao.selectByPageWithSearch(offset, pageSize, content, resourceType, status);
    }
    
    @Override
    public int getCountWithSearch(String content, String resourceType, Integer status) {
        return commentDao.selectCountWithSearch(content, resourceType, status);
    }
    
    @Override
    public boolean enable(Integer id) {
        return commentDao.updateStatus(id, 1) > 0;
    }
    
    @Override
    public boolean disable(Integer id) {
        return commentDao.updateStatus(id, 0) > 0;
    }
}
