package com.warmer.web.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 轮播图实体类
 */
@Data
public class Banner implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 轮播图标题
     */
    private String title;

    /**
     * 图片链接
     */
    private String imageUrl;

    /**
     * 跳转链接
     */
    private String linkUrl;

    /**
     * 排序
     */
    private Integer sortOrder;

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
}
