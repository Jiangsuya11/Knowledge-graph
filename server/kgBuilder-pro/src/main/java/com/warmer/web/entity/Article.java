package com.warmer.web.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 文章实体类
 */
@Data
public class Article implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 文章标题
     */
    private String title;

    /**
     * 文章内容
     */
    private String content;

    /**
     * 文章摘要
     */
    private String summary;

    /**
     * 分类ID
     */
    private Integer categoryId;

    /**
     * 作者
     */
    private String author;

    /**
     * 封面图片
     */
    private String coverImage;

    /**
     * 浏览次数
     */
    private Integer viewCount;

    /**
     * 状态：0草稿，1发布
     */
    private Integer status;

    /**
     * 发布时间
     */
    private Date publishTime;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 分类名称（非数据库字段，用于显示）
     */
    private String categoryName;
}
