package com.warmer.web.controller;

import com.warmer.web.entity.Banner;
import com.warmer.web.service.BannerService;
import com.warmer.web.result.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 轮播图控制器
 */
@RestController
@RequestMapping("/banner")
@CrossOrigin(origins = "*")
public class BannerController {

    @Autowired
    private BannerService bannerService;

    /**
     * 获取所有启用的轮播图
     */
    @GetMapping("/enabled")
    public CommonResult<List<Banner>> getAllEnabled() {
        try {
            List<Banner> banners = bannerService.getAllEnabled();
            return CommonResult.success(banners);
        } catch (Exception e) {
            return CommonResult.failed("获取失败：" + e.getMessage());
        }
    }

    /**
     * 分页查询轮播图
     */
    @GetMapping("/page")
    public CommonResult<Map<String, Object>> getByPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Integer status) {
        try {
            List<Banner> banners = bannerService.getByPageWithSearch(pageNum, pageSize, title, status);
            int total = bannerService.getCountWithSearch(title, status);
            
            Map<String, Object> data = new HashMap<>();
            data.put("banners", banners);
            data.put("total", total);
            data.put("pageNum", pageNum);
            data.put("pageSize", pageSize);
            
            return CommonResult.success(data);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID获取轮播图
     */
    @GetMapping("/{id}")
    public CommonResult<Banner> getById(@PathVariable Integer id) {
        try {
            Banner banner = bannerService.getById(id);
            if (banner != null) {
                return CommonResult.success(banner);
            } else {
                return CommonResult.failed("轮播图不存在");
            }
        } catch (Exception e) {
            return CommonResult.failed("获取失败：" + e.getMessage());
        }
    }

    /**
     * 新增轮播图
     */
    @PostMapping
    public CommonResult<String> save(@RequestBody Banner banner) {
        try {
            boolean success = bannerService.save(banner);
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
     * 更新轮播图
     */
    @PutMapping("/{id}")
    public CommonResult<String> update(@PathVariable Integer id, @RequestBody Banner banner) {
        try {
            banner.setId(id);
            boolean success = bannerService.update(banner);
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
     * 删除轮播图
     */
    @DeleteMapping("/{id}")
    public CommonResult<String> delete(@PathVariable Integer id) {
        try {
            boolean success = bannerService.deleteById(id);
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
     * 更新轮播图状态
     */
    @PutMapping("/{id}/status")
    public CommonResult<String> updateStatus(
            @PathVariable Integer id, 
            @RequestParam Integer status) {
        try {
            boolean success = bannerService.updateStatus(id, status);
            if (success) {
                return CommonResult.successMsg("状态更新成功");
            } else {
                return CommonResult.failed("状态更新失败");
            }
        } catch (Exception e) {
            return CommonResult.failed("状态更新失败：" + e.getMessage());
        }
    }

    /**
     * 更新轮播图排序
     */
    @PutMapping("/{id}/sort")
    public CommonResult<String> updateSortOrder(
            @PathVariable Integer id, 
            @RequestParam Integer sortOrder) {
        try {
            boolean success = bannerService.updateSortOrder(id, sortOrder);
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
     * 根据状态查询轮播图
     */
    @GetMapping("/status/{status}")
    public CommonResult<List<Banner>> getByStatus(@PathVariable Integer status) {
        try {
            List<Banner> banners = bannerService.getByStatus(status);
            return CommonResult.success(banners);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取轮播图总数
     */
    @GetMapping("/count")
    public CommonResult<Integer> getCount() {
        try {
            int count = bannerService.getCount();
            return CommonResult.success(count);
        } catch (Exception e) {
            return CommonResult.failed("获取轮播图总数失败：" + e.getMessage());
        }
    }
}
