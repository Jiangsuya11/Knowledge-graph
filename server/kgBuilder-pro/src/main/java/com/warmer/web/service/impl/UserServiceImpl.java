package com.warmer.web.service.impl;

import com.warmer.web.dao.UserDao;
import com.warmer.web.entity.User;
import com.warmer.web.model.LoginResponse;
import com.warmer.web.enums.LoginResult;
import com.warmer.web.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Override
    public boolean deleteById(Integer id) {
        if (id == null) {
            return false;
        }
        return userDao.deleteByPrimaryKey(id) > 0;
    }

    @Override
    public boolean save(User user) {
        if (user == null) {
            return false;
        }
        
        // 设置默认值
        if (user.getRole() == null) {
            user.setRole("user");
        }
        if (user.getStatus() == null) {
            user.setStatus(1);
        }
        if (user.getCreateTime() == null) {
            user.setCreateTime(new Date());
        }
        if (user.getUpdateTime() == null) {
            user.setUpdateTime(new Date());
        }
        
        return userDao.insert(user) > 0;
    }

    @Override
    public User getById(Integer id) {
        if (id == null) {
            return null;
        }
        return userDao.selectByPrimaryKey(id);
    }

    @Override
    public boolean update(User user) {
        if (user == null || user.getId() == null) {
            return false;
        }
        
        // 设置更新时间
        user.setUpdateTime(new Date());
        
        return userDao.updateByPrimaryKey(user) > 0;
    }

    @Override
    public User getByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return null;
        }
        return userDao.selectByUsername(username.trim());
    }

    @Override
    public User getByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return null;
        }
        return userDao.selectByEmail(email.trim());
    }

    @Override
    public User getByPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return null;
        }
        return userDao.selectByPhone(phone.trim());
    }

    @Override
    public List<User> getByRole(String role) {
        if (role == null || role.trim().isEmpty()) {
            return null;
        }
        return userDao.selectByRole(role.trim());
    }

    @Override
    public List<User> getByStatus(Integer status) {
        if (status == null) {
            return null;
        }
        return userDao.selectByStatus(status);
    }

    @Override
    public List<User> getByPage(int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        
        int offset = (pageNum - 1) * pageSize;
        return userDao.selectByPage(offset, pageSize);
    }

    @Override
    public List<User> getByPageWithSearch(int pageNum, int pageSize, String username, String email, String role, Integer status) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }
        
        int offset = (pageNum - 1) * pageSize;
        return userDao.selectByPageWithSearch(offset, pageSize, username, email, role, status);
    }

    @Override
    public int getCount() {
        return userDao.selectCount();
    }

    @Override
    public int getCountWithSearch(String username, String email, String role, Integer status) {
        return userDao.selectCountWithSearch(username, email, role, status);
    }

    @Override
    public boolean updateLastLoginTime(Integer id) {
        if (id == null) {
            return false;
        }
        return userDao.updateLastLoginTime(id) > 0;
    }

    @Override
    public boolean checkUsernameExists(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        return userDao.checkUsernameExists(username.trim()) > 0;
    }

    @Override
    public boolean checkEmailExists(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return userDao.checkEmailExists(email.trim()) > 0;
    }

    @Override
    public LoginResponse login(String username, String password) {
        if (username == null || password == null) {
            return new LoginResponse(LoginResult.INVALID_PARAMS);
        }
        
        User user = userDao.selectByUsername(username.trim());
        if (user == null) {
            return new LoginResponse(LoginResult.USER_NOT_FOUND);
        }
        
        // 检查用户状态：只有启用状态的用户才能登录
        if (user.getStatus() == null || user.getStatus() != 1) {
            return new LoginResponse(LoginResult.USER_DISABLED);
        }
        
        // 简单的密码验证（实际项目中应该使用加密）
        if (password.equals(user.getPassword())) {
            // 更新最后登录时间
            updateLastLoginTime(user.getId());
            return new LoginResponse(LoginResult.SUCCESS, user);
        }
        
        return new LoginResponse(LoginResult.PASSWORD_ERROR);
    }

    @Override
    public boolean register(User user) {
        if (user == null) {
            return false;
        }
        
        // 检查用户名是否已存在
        if (checkUsernameExists(user.getUsername())) {
            return false;
        }
        
        // 检查邮箱是否已存在
        if (user.getEmail() != null && checkEmailExists(user.getEmail())) {
            return false;
        }
        
        return save(user);
    }

    @Override
    public boolean enable(Integer id) {
        if (id == null) {
            return false;
        }
        
        User user = new User();
        user.setId(id);
        user.setStatus(1);
        user.setUpdateTime(new Date());
        
        return userDao.updateByPrimaryKey(user) > 0;
    }

    @Override
    public boolean disable(Integer id) {
        if (id == null) {
            return false;
        }
        
        User user = new User();
        user.setId(id);
        user.setStatus(0);
        user.setUpdateTime(new Date());
        
        return userDao.updateByPrimaryKey(user) > 0;
    }

    @Override
    public boolean changePassword(Integer id, String oldPassword, String newPassword) {
        if (id == null || oldPassword == null || newPassword == null) {
            return false;
        }
        
        User user = userDao.selectByPrimaryKey(id);
        if (user == null) {
            return false;
        }
        
        // 验证旧密码
        if (!oldPassword.equals(user.getPassword())) {
            return false;
        }
        
        // 更新新密码
        User updateUser = new User();
        updateUser.setId(id);
        updateUser.setPassword(newPassword);
        updateUser.setUpdateTime(new Date());
        
        return userDao.updateByPrimaryKey(updateUser) > 0;
    }

    @Override
    public boolean resetPassword(Integer id, String newPassword) {
        if (id == null || newPassword == null) {
            return false;
        }
        
        User user = new User();
        user.setId(id);
        user.setPassword(newPassword);
        user.setUpdateTime(new Date());
        
        return userDao.updateByPrimaryKey(user) > 0;
    }
}
