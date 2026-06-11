package com.warmer.web.dao;

import com.warmer.web.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户数据访问接口
 */
@Mapper
public interface UserDao {

    /**
     * 根据主键删除
     */
    int deleteByPrimaryKey(Integer id);

    /**
     * 插入记录
     */
    int insert(User record);

    /**
     * 根据主键查询
     */
    User selectByPrimaryKey(Integer id);

    /**
     * 根据主键更新
     */
    int updateByPrimaryKey(User record);

    /**
     * 根据用户名查询
     */
    User selectByUsername(String username);

    /**
     * 根据邮箱查询
     */
    User selectByEmail(String email);

    /**
     * 根据手机号查询
     */
    User selectByPhone(String phone);

    /**
     * 根据角色查询
     */
    List<User> selectByRole(String role);

    /**
     * 根据状态查询
     */
    List<User> selectByStatus(Integer status);

    /**
     * 分页查询用户
     */
    List<User> selectByPage(@Param("offset") int offset, @Param("limit") int limit);

    /**
     * 带筛选条件的分页查询用户
     */
    List<User> selectByPageWithSearch(@Param("offset") int offset, @Param("limit") int limit,
                                    @Param("username") String username, @Param("email") String email,
                                    @Param("role") String role, @Param("status") Integer status);

    /**
     * 查询用户总数
     */
    int selectCount();

    /**
     * 带筛选条件查询用户总数
     */
    int selectCountWithSearch(@Param("username") String username, @Param("email") String email,
                             @Param("role") String role, @Param("status") Integer status);

    /**
     * 更新最后登录时间
     */
    int updateLastLoginTime(Integer id);

    /**
     * 检查用户名是否存在
     */
    int checkUsernameExists(String username);

    /**
     * 检查邮箱是否存在
     */
    int checkEmailExists(String email);
}
