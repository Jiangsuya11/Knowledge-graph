package com.warmer.web.controller;

import com.warmer.web.result.CommonResult;
import com.warmer.web.result.CommonResultCode;
import com.warmer.web.entity.Video;
import com.warmer.web.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 视频控制器
 */
@RestController
@RequestMapping("/video")
public class VideoController {

    @Autowired
    private VideoService videoService;

    /**
     * 新增视频
     */
    @PostMapping
    public CommonResult<String> add(@RequestBody Video video) {
        try {
            boolean result = videoService.insert(video);
            if (result) {
                return CommonResult.successMsg("视频添加成功");
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "视频添加失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "视频添加失败：" + e.getMessage());
        }
    }

    /**
     * 更新视频
     */
    @PutMapping("/{id}")
    public CommonResult<String> update(@PathVariable Integer id, @RequestBody Video video) {
        try {
            video.setId(id);
            boolean result = videoService.update(video);
            if (result) {
                return CommonResult.successMsg("视频更新成功");
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "视频更新失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "视频更新失败：" + e.getMessage());
        }
    }

    /**
     * 删除视频
     */
    @DeleteMapping("/{id}")
    public CommonResult<String> delete(@PathVariable Integer id) {
        try {
            boolean result = videoService.deleteById(id);
            if (result) {
                return CommonResult.successMsg("视频删除成功");
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "视频删除失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "视频删除失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID查询视频
     */
    @GetMapping("/{id}")
    public CommonResult<Video> getById(@PathVariable Integer id) {
        try {
            Video video = videoService.getById(id);
            if (video != null) {
                // 增加播放次数
                videoService.incrementViewCount(id);
                return CommonResult.success(video);
            } else {
                return CommonResult.failed("视频不存在");
            }
        } catch (Exception e) {
            return CommonResult.failed("查询视频失败：" + e.getMessage());
        }
    }

    /**
     * 分页查询视频
     */
    @GetMapping("/page")
    public CommonResult<Map<String, Object>> getByPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) Integer status) {
        try {
            List<Video> videos = videoService.getByPageWithSearch(pageNum, pageSize, title, categoryId, status);
            int total = videoService.getCountWithSearch(title, categoryId, status);
            
            Map<String, Object> data = new HashMap<>();
            data.put("videos", videos);
            data.put("total", total);
            data.put("pageNum", pageNum);
            data.put("pageSize", pageSize);
            
            return CommonResult.success(data);
        } catch (Exception e) {
            return CommonResult.failed("查询视频列表失败：" + e.getMessage());
        }
    }

    /**
     * 查询最新视频
     */
    @GetMapping("/latest")
    public CommonResult<List<Video>> getLatestVideos(@RequestParam(defaultValue = "6") int limit) {
        try {
            List<Video> videos = videoService.getLatestVideos(limit);
            return CommonResult.success(videos);
        } catch (Exception e) {
            return CommonResult.failed("查询最新视频失败：" + e.getMessage());
        }
    }

    /**
     * 查询热门视频
     */
    @GetMapping("/hot")
    public CommonResult<List<Video>> getHotVideos(@RequestParam(defaultValue = "6") int limit) {
        try {
            List<Video> videos = videoService.getHotVideos(limit);
            return CommonResult.success(videos);
        } catch (Exception e) {
            return CommonResult.failed("查询热门视频失败：" + e.getMessage());
        }
    }

    /**
     * 根据分类查询视频
     */
    @GetMapping("/category/{categoryId}")
    public CommonResult<List<Video>> getByCategory(@PathVariable Integer categoryId) {
        try {
            List<Video> videos = videoService.getByCategoryId(categoryId);
            return CommonResult.success(videos);
        } catch (Exception e) {
            return CommonResult.failed("查询分类视频失败：" + e.getMessage());
        }
    }

    /**
     * 获取视频总数
     */
    @GetMapping("/count")
    public CommonResult<Integer> getCount() {
        try {
            int count = videoService.getCount();
            return CommonResult.success(count);
        } catch (Exception e) {
            return CommonResult.failed("获取视频总数失败：" + e.getMessage());
        }
    }
}
