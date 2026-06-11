package com.warmer.web.service.impl;

import com.warmer.web.dao.VideoDao;
import com.warmer.web.entity.Video;
import com.warmer.web.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 视频服务实现类
 */
@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    private VideoDao videoDao;

    @Override
    public boolean deleteById(Integer id) {
        return videoDao.deleteByPrimaryKey(id) > 0;
    }

    @Override
    public boolean insert(Video video) {
        video.setCreateTime(new Date());
        video.setUpdateTime(new Date());
        if (video.getViewCount() == null) {
            video.setViewCount(0);
        }
        if (video.getStatus() == null) {
            video.setStatus(1);
        }
        return videoDao.insert(video) > 0;
    }

    @Override
    public Video getById(Integer id) {
        return videoDao.selectByPrimaryKey(id);
    }

    @Override
    public boolean update(Video video) {
        video.setUpdateTime(new Date());
        return videoDao.updateByPrimaryKey(video) > 0;
    }

    @Override
    public List<Video> getByPage(int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        
        int offset = (pageNum - 1) * pageSize;
        return videoDao.selectByPage(offset, pageSize);
    }

    @Override
    public List<Video> getByPageWithSearch(int pageNum, int pageSize, String title, Integer categoryId, Integer status) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        
        int offset = (pageNum - 1) * pageSize;
        return videoDao.selectByPageWithSearch(offset, pageSize, title, categoryId, status);
    }

    @Override
    public int getCount() {
        return videoDao.selectCount();
    }

    @Override
    public int getCountWithSearch(String title, Integer categoryId, Integer status) {
        return videoDao.selectCountWithSearch(title, categoryId, status);
    }

    @Override
    public List<Video> getByCategoryId(Integer categoryId) {
        return videoDao.selectByCategoryId(categoryId);
    }

    @Override
    public List<Video> getByStatus(Integer status) {
        return videoDao.selectByStatus(status);
    }

    @Override
    public List<Video> getByTitle(String title) {
        return videoDao.selectByTitle(title);
    }

    @Override
    public List<Video> getByAuthor(String author) {
        return videoDao.selectByAuthor(author);
    }

    @Override
    public boolean incrementViewCount(Integer id) {
        return videoDao.incrementViewCount(id) > 0;
    }

    @Override
    public List<Video> getHotVideos(int limit) {
        return videoDao.selectHotVideos(limit);
    }

    @Override
    public List<Video> getLatestVideos(int limit) {
        return videoDao.selectLatestVideos(limit);
    }
}
