package com.warmer.web.service;

import com.warmer.web.entity.User;
import com.warmer.web.model.LoginResponse;

import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     * 根据主键删除用户
     */
    boolean deleteById(Integer id);

    /**
     * 新增用户
     */
    boolean save(User user);

    /**
     * 根据主键查询用户
     */
    User getById(Integer id);

    /**
     * 更新用户
     */
    boolean update(User user);

    /**
     * 根据用户名查询用户
     */
    User getByUsername(String username);

    /**
     * 根据邮箱查询用户
     */
    User getByEmail(String email);

    /**
     * 根据手机号查询用户
     */
    User getByPhone(String phone);

    /**
     * 根据角色查询用户
     */
    List<User> getByRole(String role);

    /**
     * 根据状态查询用户
     */
    List<User> getByStatus(Integer status);

    /**
     * 分页查询用户
     */
    List<User> getByPage(int pageNum, int pageSize);

    /**
     * 带筛选条件的分页查询用户
     */
    List<User> getByPageWithSearch(int pageNum, int pageSize, String username, String email, String role, Integer status);

    /**
     * 查询用户总数
     */
    int getCount();

    /**
     * 带筛选条件查询用户总数
     */
    int getCountWithSearch(String username, String email, String role, Integer status);

    /**
     * 更新最后登录时间
     */
    boolean updateLastLoginTime(Integer id);

    /**
     * 检查用户名是否存在
     */
    boolean checkUsernameExists(String username);

    /**
     * 检查邮箱是否存在
     */
    boolean checkEmailExists(String email);

    /**
     * 用户登录
     */
    LoginResponse login(String username, String password);

    /**
     * 用户注册
     */
    boolean register(User user);

    /**
     * 启用用户
     */
    boolean enable(Integer id);

    /**
     * 禁用用户
     */
    boolean disable(Integer id);

    /**
     * 修改密码
     */
    boolean changePassword(Integer id, String oldPassword, String newPassword);

    /**
     * 重置密码
     */
    boolean resetPassword(Integer id, String newPassword);
}
