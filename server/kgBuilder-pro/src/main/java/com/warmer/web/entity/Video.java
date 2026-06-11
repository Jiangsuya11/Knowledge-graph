package com.warmer.web.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 视频实体类
 */
@Data
public class Video implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 视频标题
     */
    private String title;

    /**
     * 视频描述
     */
    private String description;

    /**
     * 视频链接
     */
    private String videoUrl;

    /**
     * 封面图片
     */
    private String coverImage;

    /**
     * 视频时长(秒)
     */
    private Integer duration;

    /**
     * 分类ID
     */
    private Integer categoryId;

    /**
     * 作者
     */
    private String author;

    /**
     * 播放次数
     */
    private Integer viewCount;

    /**
     * 状态：0禁用，1启用
     */
    private Integer status;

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
