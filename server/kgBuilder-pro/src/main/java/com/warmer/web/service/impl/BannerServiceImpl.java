package com.warmer.web.service.impl;

import com.warmer.web.dao.BannerDao;
import com.warmer.web.entity.Banner;
import com.warmer.web.service.BannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 轮播图服务实现类
 */
@Service
public class BannerServiceImpl implements BannerService {

    @Autowired
    private BannerDao bannerDao;

    @Override
    public boolean deleteById(Integer id) {
        if (id == null) {
            return false;
        }
        return bannerDao.deleteByPrimaryKey(id) > 0;
    }

    @Override
    public boolean save(Banner banner) {
        if (banner == null) {
            return false;
        }
        
        // 设置默认值
        if (banner.getStatus() == null) {
            banner.setStatus(1);
        }
        if (banner.getSortOrder() == null) {
            banner.setSortOrder(0);
        }
        if (banner.getCreateTime() == null) {
            banner.setCreateTime(new Date());
        }
        if (banner.getUpdateTime() == null) {
            banner.setUpdateTime(new Date());
        }
        
        return bannerDao.insert(banner) > 0;
    }

    @Override
    public Banner getById(Integer id) {
        if (id == null) {
            return null;
        }
        return bannerDao.selectByPrimaryKey(id);
    }

    @Override
    public boolean update(Banner banner) {
        if (banner == null || banner.getId() == null) {
            return false;
        }
        
        // 设置更新时间
        banner.setUpdateTime(new Date());
        
        return bannerDao.updateByPrimaryKey(banner) > 0;
    }

    @Override
    public List<Banner> getAllEnabled() {
        return bannerDao.selectAllEnabled();
    }

    @Override
    public List<Banner> getByPage(int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        
        int offset = (pageNum - 1) * pageSize;
        return bannerDao.selectByPage(offset, pageSize);
    }

    @Override
    public int getCount() {
        return bannerDao.selectCount();
    }

    @Override
    public List<Banner> getByPageWithSearch(int pageNum, int pageSize, String title, Integer status) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        
        int offset = (pageNum - 1) * pageSize;
        return bannerDao.selectByPageWithSearch(offset, pageSize, title, status);
    }

    @Override
    public int getCountWithSearch(String title, Integer status) {
        return bannerDao.selectCountWithSearch(title, status);
    }

    @Override
    public List<Banner> getByStatus(Integer status) {
        if (status == null) {
            return null;
        }
        return bannerDao.selectByStatus(status);
    }

    @Override
    public List<Banner> getBySortOrder() {
        return bannerDao.selectBySortOrder();
    }

    @Override
    public boolean updateStatus(Integer id, Integer status) {
        if (id == null || status == null) {
            return false;
        }
        
        return bannerDao.updateStatus(id, status) > 0;
    }

    @Override
    public boolean updateSortOrder(Integer id, Integer sortOrder) {
        if (id == null || sortOrder == null) {
            return false;
        }
        
        return bannerDao.updateSortOrder(id, sortOrder) > 0;
    }
}
