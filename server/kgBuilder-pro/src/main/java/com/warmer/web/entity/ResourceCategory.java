package com.warmer.web.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 资源分类实体类
 */
@Data
public class ResourceCategory implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 分类名称
     */
    private String name;

    /**
     * 父分类ID
     */
    private Integer parentId;

    /**
     * 分类类型：article/video
     */
    private String type;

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

    /**
     * 子分类列表（非数据库字段，用于显示）
     */
    private List<ResourceCategory> children;

    /**
     * 父分类名称（非数据库字段，用于显示）
     */
    private String parentName;
}
