package com.warmer.web.service.impl;

import com.warmer.web.dao.ArticleDao;
import com.warmer.web.entity.Article;
import com.warmer.web.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 文章服务实现类
 */
@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleDao articleDao;

    @Override
    public boolean deleteById(Integer id) {
        if (id == null) {
            return false;
        }
        return articleDao.deleteByPrimaryKey(id) > 0;
    }

    @Override
    public boolean save(Article article) {
        if (article == null) {
            return false;
        }
        
        // 设置默认值
        if (article.getStatus() == null) {
            article.setStatus(0); // 默认草稿状态
        }
        if (article.getViewCount() == null) {
            article.setViewCount(0);
        }
        if (article.getCreateTime() == null) {
            article.setCreateTime(new Date());
        }
        if (article.getUpdateTime() == null) {
            article.setUpdateTime(new Date());
        }
        
        return articleDao.insert(article) > 0;
    }

    @Override
    public Article getById(Integer id) {
        if (id == null) {
            return null;
        }
        return articleDao.selectByPrimaryKey(id);
    }

    @Override
    public boolean update(Article article) {
        if (article == null || article.getId() == null) {
            return false;
        }
        
        // 设置更新时间
        article.setUpdateTime(new Date());
        
        return articleDao.updateByPrimaryKey(article) > 0;
    }

    @Override
    public List<Article> getByPage(int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        
        int offset = (pageNum - 1) * pageSize;
        return articleDao.selectByPage(offset, pageSize);
    }

    @Override
    public List<Article> getByPageWithSearch(int pageNum, int pageSize, String title, Integer categoryId, Integer status) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        
        int offset = (pageNum - 1) * pageSize;
        return articleDao.selectByPageWithSearch(offset, pageSize, title, categoryId, status);
    }

    @Override
    public int getCount() {
        return articleDao.selectCount();
    }

    @Override
    public int getCountWithSearch(String title, Integer categoryId, Integer status) {
        return articleDao.selectCountWithSearch(title, categoryId, status);
    }

    @Override
    public List<Article> getByCategoryId(Integer categoryId) {
        if (categoryId == null) {
            return null;
        }
        return articleDao.selectByCategoryId(categoryId);
    }

    @Override
    public List<Article> getByStatus(Integer status) {
        if (status == null) {
            return null;
        }
        return articleDao.selectByStatus(status);
    }

    @Override
    public List<Article> searchByTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            return null;
        }
        return articleDao.selectByTitle(title.trim());
    }

    @Override
    public List<Article> getByAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            return null;
        }
        return articleDao.selectByAuthor(author.trim());
    }

    @Override
    public boolean incrementViewCount(Integer id) {
        if (id == null) {
            return false;
        }
        return articleDao.incrementViewCount(id) > 0;
    }

    @Override
    public List<Article> getHotArticles(int limit) {
        if (limit < 1) {
            limit = 10;
        }
        return articleDao.selectHotArticles(limit);
    }

    @Override
    public List<Article> getLatestArticles(int limit) {
        if (limit < 1) {
            limit = 10;
        }
        return articleDao.selectLatestArticles(limit);
    }

    @Override
    public boolean publish(Integer id) {
        if (id == null) {
            return false;
        }
        
        Article article = new Article();
        article.setId(id);
        article.setStatus(1); // 发布状态
        article.setPublishTime(new Date());
        article.setUpdateTime(new Date());
        
        return articleDao.updateByPrimaryKey(article) > 0;
    }

    @Override
    public boolean unpublish(Integer id) {
        if (id == null) {
            return false;
        }
        
        Article article = new Article();
        article.setId(id);
        article.setStatus(0); // 草稿状态
        article.setUpdateTime(new Date());
        
        return articleDao.updateByPrimaryKey(article) > 0;
    }

    @Override
    public List<Article> getByCategoryAndStatus(Integer categoryId, Integer status) {
        if (categoryId == null || status == null) {
            return null;
        }
        
        // 先根据状态查询，再过滤分类
        List<Article> articles = articleDao.selectByStatus(status);
        if (articles == null) {
            return null;
        }
        
        // 过滤分类
        return articles.stream()
                .filter(article -> categoryId.equals(article.getCategoryId()))
                .collect(java.util.stream.Collectors.toList());
    }
}
