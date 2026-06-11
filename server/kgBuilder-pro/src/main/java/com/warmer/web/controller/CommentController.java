package com.warmer.web.controller;

import com.warmer.web.entity.Comment;
import com.warmer.web.result.CommonResult;
import com.warmer.web.result.CommonResultCode;
import com.warmer.web.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 评论控制器
 */
@RestController
@RequestMapping("/comment")
public class CommentController {
    
    @Autowired
    private CommentService commentService;
    
    /**
     * 添加评论
     */
    @PostMapping("/add")
    public CommonResult<Boolean> add(@RequestBody Comment comment) {
        try {
            boolean result = commentService.add(comment);
            if (result) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "评论发布失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "评论发布失败：" + e.getMessage());
        }
    }
    
    /**
     * 更新评论
     */
    @PostMapping("/update")
    public CommonResult<Boolean> update(@RequestBody Comment comment) {
        try {
            boolean result = commentService.update(comment);
            if (result) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "评论更新失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "评论更新失败：" + e.getMessage());
        }
    }
    
    /**
     * 删除评论
     */
    @PostMapping("/delete/{id}")
    public CommonResult<Boolean> delete(@PathVariable Integer id) {
        try {
            boolean result = commentService.deleteById(id);
            if (result) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "评论删除失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "评论删除失败：" + e.getMessage());
        }
    }
    
    /**
     * 根据ID查询评论
     */
    @GetMapping("/{id}")
    public CommonResult<Comment> getById(@PathVariable Integer id) {
        try {
            Comment comment = commentService.getById(id);
            if (comment != null) {
                return CommonResult.success(comment);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "评论不存在");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "查询评论失败：" + e.getMessage());
        }
    }
    
    /**
     * 分页查询评论
     */
    @GetMapping("/page")
    public CommonResult<Map<String, Object>> getByPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        try {
            List<Comment> comments = commentService.getByPage(pageNum, pageSize);
            int total = commentService.getCount();
            
            Map<String, Object> result = new HashMap<>();
            result.put("comments", comments);
            result.put("total", total);
            result.put("pageNum", pageNum);
            result.put("pageSize", pageSize);
            
            return CommonResult.success(result);
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "查询评论列表失败：" + e.getMessage());
        }
    }
    
    /**
     * 根据资源查询评论
     */
    @GetMapping("/resource")
    public CommonResult<List<Comment>> getByResource(
            @RequestParam String resourceType,
            @RequestParam Integer resourceId) {
        try {
            List<Comment> comments = commentService.getByResource(resourceType, resourceId);
            return CommonResult.success(comments);
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "查询评论失败：" + e.getMessage());
        }
    }
    
    /**
     * 分页查询评论（带搜索）
     */
    @GetMapping("/admin/page")
    public CommonResult<Map<String, Object>> getByPageWithSearch(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String content,
            @RequestParam(required = false) String resourceType,
            @RequestParam(required = false) Integer status) {
        try {
            List<Comment> comments = commentService.getByPageWithSearch(pageNum, pageSize, content, resourceType, status);
            int total = commentService.getCountWithSearch(content, resourceType, status);
            
            Map<String, Object> result = new HashMap<>();
            result.put("comments", comments);
            result.put("total", total);
            result.put("pageNum", pageNum);
            result.put("pageSize", pageSize);
            
            return CommonResult.success(result);
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "查询评论列表失败：" + e.getMessage());
        }
    }
    
    /**
     * 启用评论
     */
    @PostMapping("/admin/enable/{id}")
    public CommonResult<Boolean> enable(@PathVariable Integer id) {
        try {
            boolean result = commentService.enable(id);
            if (result) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "评论启用失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "评论启用失败：" + e.getMessage());
        }
    }
    
    /**
     * 禁用评论
     */
    @PostMapping("/admin/disable/{id}")
    public CommonResult<Boolean> disable(@PathVariable Integer id) {
        try {
            boolean result = commentService.disable(id);
            if (result) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "评论禁用失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "评论禁用失败：" + e.getMessage());
        }
    }

    /**
     * 获取评论总数
     */
    @GetMapping("/count")
    public CommonResult<Integer> getCount() {
        try {
            int count = commentService.getCount();
            return CommonResult.success(count);
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "获取评论总数失败：" + e.getMessage());
        }
    }
}
