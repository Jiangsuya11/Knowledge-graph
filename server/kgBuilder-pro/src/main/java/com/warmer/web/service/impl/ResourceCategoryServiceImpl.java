package com.warmer.web.service.impl;

import com.warmer.web.dao.ResourceCategoryDao;
import com.warmer.web.entity.ResourceCategory;
import com.warmer.web.service.ResourceCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 资源分类服务实现类
 */
@Service
public class ResourceCategoryServiceImpl implements ResourceCategoryService {

    @Autowired
    private ResourceCategoryDao resourceCategoryDao;

    @Override
    public boolean deleteById(Integer id) {
        if (id == null) {
            return false;
        }
        
        // 检查是否有子分类
        if (hasChildren(id)) {
            return false;
        }
        
        return resourceCategoryDao.deleteByPrimaryKey(id) > 0;
    }

    @Override
    public boolean save(ResourceCategory category) {
        if (category == null) {
            return false;
        }
        
        // 设置默认值
        if (category.getStatus() == null) {
            category.setStatus(1);
        }
        if (category.getSortOrder() == null) {
            category.setSortOrder(0);
        }
        if (category.getCreateTime() == null) {
            category.setCreateTime(new Date());
        }
        if (category.getUpdateTime() == null) {
            category.setUpdateTime(new Date());
        }
        
        return resourceCategoryDao.insert(category) > 0;
    }

    @Override
    public ResourceCategory getById(Integer id) {
        if (id == null) {
            return null;
        }
        return resourceCategoryDao.selectByPrimaryKey(id);
    }

    @Override
    public boolean update(ResourceCategory category) {
        if (category == null || category.getId() == null) {
            return false;
        }
        
        // 设置更新时间
        category.setUpdateTime(new Date());
        
        return resourceCategoryDao.updateByPrimaryKey(category) > 0;
    }

    @Override
    public List<ResourceCategory> getByParentId(Integer parentId) {
        if (parentId == null) {
            return null;
        }
        return resourceCategoryDao.selectByParentId(parentId);
    }

    @Override
    public List<ResourceCategory> getByType(String type) {
        if (type == null || type.trim().isEmpty()) {
            return null;
        }
        return resourceCategoryDao.selectByType(type.trim());
    }

    @Override
    public List<ResourceCategory> getAll() {
        return resourceCategoryDao.selectAll();
    }

    @Override
    public List<ResourceCategory> getAllForAdmin() {
        return resourceCategoryDao.selectAllForAdmin();
    }

    @Override
    public List<ResourceCategory> getByPage(int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        
        int offset = (pageNum - 1) * pageSize;
        return resourceCategoryDao.selectByPage(offset, pageSize);
    }

    @Override
    public List<ResourceCategory> getTree() {
        return resourceCategoryDao.selectTree();
    }

    @Override
    public List<ResourceCategory> getByStatus(Integer status) {
        if (status == null) {
            return null;
        }
        return resourceCategoryDao.selectByStatus(status);
    }

    @Override
    public int getCount() {
        return resourceCategoryDao.selectCount();
    }

    @Override
    public List<ResourceCategory> getByPageWithSearch(int pageNum, int pageSize, String name, String type, Integer status) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        
        int offset = (pageNum - 1) * pageSize;
        return resourceCategoryDao.selectByPageWithSearch(offset, pageSize, name, type, status);
    }

    @Override
    public int getCountWithSearch(String name, String type, Integer status) {
        return resourceCategoryDao.selectCountWithSearch(name, type, status);
    }

    @Override
    public boolean hasChildren(Integer id) {
        if (id == null) {
            return false;
        }
        return resourceCategoryDao.checkHasChildren(id) > 0;
    }

    @Override
    public boolean updateSortOrder(Integer id, Integer sortOrder) {
        if (id == null || sortOrder == null) {
            return false;
        }
        return resourceCategoryDao.updateSortOrder(id, sortOrder) > 0;
    }

    @Override
    public boolean enable(Integer id) {
        if (id == null) {
            return false;
        }
        
        return resourceCategoryDao.updateStatus(id, 1) > 0;
    }

    @Override
    public boolean disable(Integer id) {
        if (id == null) {
            return false;
        }
        
        return resourceCategoryDao.updateStatus(id, 0) > 0;
    }

    @Override
    public List<ResourceCategory> getCategoryPath(Integer categoryId) {
        if (categoryId == null) {
            return new ArrayList<>();
        }
        
        List<ResourceCategory> path = new ArrayList<>();
        ResourceCategory current = getById(categoryId);
        
        while (current != null) {
            path.add(0, current); // 添加到开头，保持从根到叶的顺序
            if (current.getParentId() != null && current.getParentId() > 0) {
                current = getById(current.getParentId());
            } else {
                break;
            }
        }
        
        return path;
    }

    @Override
    public List<ResourceCategory> getSubCategoryTree(Integer parentId) {
        if (parentId == null) {
            return new ArrayList<>();
        }
        
        List<ResourceCategory> categories = getByParentId(parentId);
        if (categories == null || categories.isEmpty()) {
            return new ArrayList<>();
        }
        
        // 递归构建子分类树
        for (ResourceCategory category : categories) {
            List<ResourceCategory> children = getSubCategoryTree(category.getId());
            if (!children.isEmpty()) {
                category.setChildren(children);
            }
        }
        
        return categories;
    }
}
