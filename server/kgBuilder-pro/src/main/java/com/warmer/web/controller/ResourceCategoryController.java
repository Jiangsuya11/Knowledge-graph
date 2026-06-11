package com.warmer.web.controller;

import com.warmer.web.entity.ResourceCategory;
import com.warmer.web.service.ResourceCategoryService;
import com.warmer.web.result.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 资源分类控制器
 */
@RestController
@RequestMapping("/category")
@CrossOrigin(origins = "*")
public class ResourceCategoryController {

    @Autowired
    private ResourceCategoryService resourceCategoryService;

    /**
     * 获取所有分类
     */
    @GetMapping("/all")
    public CommonResult<List<ResourceCategory>> getAll() {
        try {
            List<ResourceCategory> categories = resourceCategoryService.getAll();
            return CommonResult.success(categories);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取所有分类（包括禁用）
     */
    @GetMapping("/admin/all")
    public CommonResult<List<ResourceCategory>> getAllForAdmin() {
        try {
            List<ResourceCategory> categories = resourceCategoryService.getAllForAdmin();
            return CommonResult.success(categories);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取分类树结构
     */
    @GetMapping("/tree")
    public CommonResult<List<ResourceCategory>> getTree() {
        try {
            List<ResourceCategory> tree = resourceCategoryService.getTree();
            return CommonResult.success(tree);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 分页查询分类
     */
    @GetMapping("/page")
    public CommonResult<Map<String, Object>> getByPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        try {
            List<ResourceCategory> categories = resourceCategoryService.getByPage(pageNum, pageSize);
            int total = resourceCategoryService.getCount();
            
            Map<String, Object> data = new HashMap<>();
            data.put("categories", categories);
            data.put("total", total);
            data.put("pageNum", pageNum);
            data.put("pageSize", pageSize);
            
            return CommonResult.success(data);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 分页查询分类（带搜索条件）
     */
    @GetMapping("/page/search")
    public CommonResult<Map<String, Object>> getByPageWithSearch(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) Integer status) {
        try {
            List<ResourceCategory> categories = resourceCategoryService.getByPageWithSearch(pageNum, pageSize, name, type, status);
            int total = resourceCategoryService.getCountWithSearch(name, type, status);
            
            Map<String, Object> data = new HashMap<>();
            data.put("categories", categories);
            data.put("total", total);
            data.put("pageNum", pageNum);
            data.put("pageSize", pageSize);
            
            return CommonResult.success(data);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID获取分类
     */
    @GetMapping("/{id}")
    public CommonResult<ResourceCategory> getById(@PathVariable Integer id) {
        try {
            ResourceCategory category = resourceCategoryService.getById(id);
            if (category != null) {
                return CommonResult.success(category);
            } else {
                return CommonResult.failed("分类不存在");
            }
        } catch (Exception e) {
            return CommonResult.failed("获取失败：" + e.getMessage());
        }
    }

    /**
     * 新增分类
     */
    @PostMapping
    public CommonResult<String> save(@RequestBody ResourceCategory category) {
        try {
            boolean success = resourceCategoryService.save(category);
            if (success) {
                return CommonResult.successMsg("新增成功");
            } else {
                return CommonResult.failed("新增失败");
            }
        } catch (Exception e) {
            return CommonResult.failed("新增失败：" + e.getMessage());
        }
    }

    /**
     * 更新分类
     */
    @PutMapping("/{id}")
    public CommonResult<String> update(@PathVariable Integer id, @RequestBody ResourceCategory category) {
        try {
            category.setId(id);
            boolean success = resourceCategoryService.update(category);
            if (success) {
                return CommonResult.successMsg("更新成功");
            } else {
                return CommonResult.failed("更新失败");
            }
        } catch (Exception e) {
            return CommonResult.failed("更新失败：" + e.getMessage());
        }
    }

    /**
     * 删除分类
     */
    @DeleteMapping("/{id}")
    public CommonResult<String> delete(@PathVariable Integer id) {
        try {
            // 检查是否有子分类
            if (resourceCategoryService.hasChildren(id)) {
                return CommonResult.failed("该分类下有子分类，无法删除");
            }
            
            boolean success = resourceCategoryService.deleteById(id);
            if (success) {
                return CommonResult.successMsg("删除成功");
            } else {
                return CommonResult.failed("删除失败");
            }
        } catch (Exception e) {
            return CommonResult.failed("删除失败：" + e.getMessage());
        }
    }

    /**
     * 根据父级ID查询子分类
     */
    @GetMapping("/parent/{parentId}")
    public CommonResult<List<ResourceCategory>> getByParentId(@PathVariable Integer parentId) {
        try {
            List<ResourceCategory> categories = resourceCategoryService.getByParentId(parentId);
            return CommonResult.success(categories);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据类型查询分类
     */
    @GetMapping("/type/{type}")
    public CommonResult<List<ResourceCategory>> getByType(@PathVariable String type) {
        try {
            List<ResourceCategory> categories = resourceCategoryService.getByType(type);
            return CommonResult.success(categories);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据状态查询分类
     */
    @GetMapping("/status/{status}")
    public CommonResult<List<ResourceCategory>> getByStatus(@PathVariable Integer status) {
        try {
            List<ResourceCategory> categories = resourceCategoryService.getByStatus(status);
            return CommonResult.success(categories);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 启用分类
     */
    @PutMapping("/{id}/enable")
    public CommonResult<String> enable(@PathVariable Integer id) {
        try {
            boolean success = resourceCategoryService.enable(id);
            if (success) {
                return CommonResult.successMsg("启用成功");
            } else {
                return CommonResult.failed("启用失败");
            }
        } catch (Exception e) {
            return CommonResult.failed("启用失败：" + e.getMessage());
        }
    }

    /**
     * 禁用分类
     */
    @PutMapping("/{id}/disable")
    public CommonResult<String> disable(@PathVariable Integer id) {
        try {
            boolean success = resourceCategoryService.disable(id);
            if (success) {
                return CommonResult.successMsg("禁用成功");
            } else {
                return CommonResult.failed("禁用失败");
            }
        } catch (Exception e) {
            return CommonResult.failed("禁用失败：" + e.getMessage());
        }
    }

    /**
     * 更新分类排序
     */
    @PutMapping("/{id}/sort")
    public CommonResult<String> updateSortOrder(
            @PathVariable Integer id, 
            @RequestParam Integer sortOrder) {
        try {
            boolean success = resourceCategoryService.updateSortOrder(id, sortOrder);
            if (success) {
                return CommonResult.successMsg("排序更新成功");
            } else {
                return CommonResult.failed("排序更新失败");
            }
        } catch (Exception e) {
            return CommonResult.failed("排序更新失败：" + e.getMessage());
        }
    }

    /**
     * 获取分类路径
     */
    @GetMapping("/{id}/path")
    public CommonResult<List<ResourceCategory>> getCategoryPath(@PathVariable Integer categoryId) {
        try {
            List<ResourceCategory> path = resourceCategoryService.getCategoryPath(categoryId);
            return CommonResult.success(path);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取子分类树
     */
    @GetMapping("/{id}/subtree")
    public CommonResult<List<ResourceCategory>> getSubCategoryTree(@PathVariable Integer parentId) {
        try {
            List<ResourceCategory> tree = resourceCategoryService.getSubCategoryTree(parentId);
            return CommonResult.success(tree);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 检查分类是否有子分类
     */
    @GetMapping("/{id}/has-children")
    public CommonResult<Map<String, Object>> hasChildren(@PathVariable Integer id) {
        try {
            boolean hasChildren = resourceCategoryService.hasChildren(id);
            Map<String, Object> data = new HashMap<>();
            data.put("hasChildren", hasChildren);
            data.put("message", hasChildren ? "该分类下有子分类" : "该分类下无子分类");
            return CommonResult.success(data);
        } catch (Exception e) {
            return CommonResult.failed("检查失败：" + e.getMessage());
        }
    }

    /**
     * 获取分类总数
     */
    @GetMapping("/count")
    public CommonResult<Integer> getCount() {
        try {
            int count = resourceCategoryService.getCount();
            return CommonResult.success(count);
        } catch (Exception e) {
            return CommonResult.failed("获取分类总数失败：" + e.getMessage());
        }
    }
}
