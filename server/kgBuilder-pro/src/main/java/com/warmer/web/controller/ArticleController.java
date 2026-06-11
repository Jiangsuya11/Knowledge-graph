package com.warmer.web.controller;

import com.warmer.web.entity.Article;
import com.warmer.web.service.ArticleService;
import com.warmer.web.result.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 文章控制器
 */
@RestController
@RequestMapping("/article")
@CrossOrigin(origins = "*")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    /**
     * 分页查询文章
     */
    @GetMapping("/page")
    public CommonResult<Map<String, Object>> getByPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) Integer status) {
        try {
            List<Article> articles = articleService.getByPageWithSearch(pageNum, pageSize, title, categoryId, status);
            int total = articleService.getCountWithSearch(title, categoryId, status);
            
            Map<String, Object> data = new HashMap<>();
            data.put("articles", articles);
            data.put("total", total);
            data.put("pageNum", pageNum);
            data.put("pageSize", pageSize);
            
            return CommonResult.success(data);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID获取文章
     */
    @GetMapping("/{id}")
    public CommonResult<Article> getById(@PathVariable Integer id) {
        try {
            Article article = articleService.getById(id);
            if (article != null) {
                // 增加浏览次数
                articleService.incrementViewCount(id);
                return CommonResult.success(article);
            } else {
                return CommonResult.failed("文章不存在");
            }
        } catch (Exception e) {
            return CommonResult.failed("获取失败：" + e.getMessage());
        }
    }

    /**
     * 新增文章
     */
    @PostMapping
    public CommonResult<String> save(@RequestBody Article article) {
        try {
            boolean success = articleService.save(article);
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
     * 更新文章
     */
    @PutMapping("/{id}")
    public CommonResult<String> update(@PathVariable Integer id, @RequestBody Article article) {
        try {
            article.setId(id);
            boolean success = articleService.update(article);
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
     * 删除文章
     */
    @DeleteMapping("/{id}")
    public CommonResult<String> delete(@PathVariable Integer id) {
        try {
            boolean success = articleService.deleteById(id);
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
     * 根据分类ID查询文章
     */
    @GetMapping("/category/{categoryId}")
    public CommonResult<List<Article>> getByCategoryId(@PathVariable Integer categoryId) {
        try {
            List<Article> articles = articleService.getByCategoryId(categoryId);
            return CommonResult.success(articles);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据状态查询文章
     */
    @GetMapping("/status/{status}")
    public CommonResult<List<Article>> getByStatus(@PathVariable Integer status) {
        try {
            List<Article> articles = articleService.getByStatus(status);
            return CommonResult.success(articles);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据标题搜索文章
     */
    @GetMapping("/search")
    public CommonResult<List<Article>> searchByTitle(@RequestParam String title) {
        try {
            List<Article> articles = articleService.searchByTitle(title);
            return CommonResult.success(articles);
        } catch (Exception e) {
            return CommonResult.failed("搜索失败：" + e.getMessage());
        }
    }

    /**
     * 根据作者查询文章
     */
    @GetMapping("/author/{author}")
    public CommonResult<List<Article>> getByAuthor(@PathVariable String author) {
        try {
            List<Article> articles = articleService.getByAuthor(author);
            return CommonResult.success(articles);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取热门文章
     */
    @GetMapping("/hot")
    public CommonResult<List<Article>> getHotArticles(
            @RequestParam(defaultValue = "10") int limit) {
        try {
            List<Article> articles = articleService.getHotArticles(limit);
            return CommonResult.success(articles);
        } catch (Exception e) {
            return CommonResult.failed("获取失败：" + e.getMessage());
        }
    }

    /**
     * 获取最新文章
     */
    @GetMapping("/latest")
    public CommonResult<List<Article>> getLatestArticles(
            @RequestParam(defaultValue = "10") int limit) {
        try {
            List<Article> articles = articleService.getLatestArticles(limit);
            return CommonResult.success(articles);
        } catch (Exception e) {
            return CommonResult.failed("获取失败：" + e.getMessage());
        }
    }

    /**
     * 发布文章
     */
    @PutMapping("/{id}/publish")
    public CommonResult<String> publish(@PathVariable Integer id) {
        try {
            boolean success = articleService.publish(id);
            if (success) {
                return CommonResult.successMsg("发布成功");
            } else {
                return CommonResult.failed("发布失败");
            }
        } catch (Exception e) {
            return CommonResult.failed("发布失败：" + e.getMessage());
        }
    }

    /**
     * 下架文章
     */
    @PutMapping("/{id}/unpublish")
    public CommonResult<String> unpublish(@PathVariable Integer id) {
        try {
            boolean success = articleService.unpublish(id);
            if (success) {
                return CommonResult.successMsg("下架成功");
            } else {
                return CommonResult.failed("下架失败");
            }
        } catch (Exception e) {
            return CommonResult.failed("下架失败：" + e.getMessage());
        }
    }

    /**
     * 根据分类和状态查询文章
     */
    @GetMapping("/category/{categoryId}/status/{status}")
    public CommonResult<List<Article>> getByCategoryAndStatus(
            @PathVariable Integer categoryId, 
            @PathVariable Integer status) {
        try {
            List<Article> articles = articleService.getByCategoryAndStatus(categoryId, status);
            return CommonResult.success(articles);
        } catch (Exception e) {
            return CommonResult.failed("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取文章总数
     */
    @GetMapping("/count")
    public CommonResult<Integer> getCount() {
        try {
            int count = articleService.getCount();
            return CommonResult.success(count);
        } catch (Exception e) {
            return CommonResult.failed("获取文章总数失败：" + e.getMessage());
        }
    }
}
