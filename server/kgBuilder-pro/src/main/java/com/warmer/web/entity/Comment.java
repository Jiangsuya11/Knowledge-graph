package com.warmer.web.entity;

import java.util.Date;

/**
 * 评论实体类
 */
public class Comment {
    private Integer id;
    private String content;
    private Integer userId;
    private String userNickname;
    private String resourceType; // article, video
    private Integer resourceId;
    private Integer status; // 0: 禁用, 1: 启用
    private Date createTime;
    private Date updateTime;
    
    // 关联字段
    private String resourceTitle; // 文章或视频标题
    
    public Comment() {}
    
    public Comment(String content, Integer userId, String userNickname, String resourceType, Integer resourceId) {
        this.content = content;
        this.userId = userId;
        this.userNickname = userNickname;
        this.resourceType = resourceType;
        this.resourceId = resourceId;
        this.status = 1;
        this.createTime = new Date();
        this.updateTime = new Date();
    }
    
    // Getters and Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public Integer getUserId() {
        return userId;
    }
    
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
    
    public String getUserNickname() {
        return userNickname;
    }
    
    public void setUserNickname(String userNickname) {
        this.userNickname = userNickname;
    }
    
    public String getResourceType() {
        return resourceType;
    }
    
    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }
    
    public Integer getResourceId() {
        return resourceId;
    }
    
    public void setResourceId(Integer resourceId) {
        this.resourceId = resourceId;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
    public Date getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    
    public Date getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    
    public String getResourceTitle() {
        return resourceTitle;
    }
    
    public void setResourceTitle(String resourceTitle) {
        this.resourceTitle = resourceTitle;
    }
}
