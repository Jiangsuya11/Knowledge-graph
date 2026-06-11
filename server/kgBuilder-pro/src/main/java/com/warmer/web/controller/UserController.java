package com.warmer.web.controller;

import com.warmer.web.entity.User;
import com.warmer.web.model.LoginResponse;
import com.warmer.web.result.CommonResult;
import com.warmer.web.result.CommonResultCode;
import com.warmer.web.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public CommonResult<User> login(@RequestBody Map<String, String> loginForm) {
        try {
            String username = loginForm.get("username");
            String password = loginForm.get("password");
            
            if (username == null || password == null) {
                return CommonResult.failed(CommonResultCode.ERROR, "用户名和密码不能为空");
            }
            
            LoginResponse loginResponse = userService.login(username, password);
            if (loginResponse.isSuccess()) {
                return CommonResult.success(loginResponse.getUser());
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, loginResponse.getMessage());
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "登录失败：" + e.getMessage());
        }
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public CommonResult<Boolean> register(@RequestBody User user) {
        try {
            boolean success = userService.register(user);
            if (success) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "注册失败，用户名或邮箱已存在");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "注册失败：" + e.getMessage());
        }
    }

    /**
     * 分页查询用户
     */
    @GetMapping("/page")
    public CommonResult<Map<String, Object>> getByPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) Integer status) {
        try {
            List<User> users = userService.getByPageWithSearch(pageNum, pageSize, username, email, role, status);
            int total = userService.getCountWithSearch(username, email, role, status);
            
            Map<String, Object> data = new HashMap<>();
            data.put("users", users);
            data.put("total", total);
            data.put("pageNum", pageNum);
            data.put("pageSize", pageSize);
            
            return CommonResult.success(data);
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID获取用户
     */
    @GetMapping("/{id}")
    public CommonResult<User> getById(@PathVariable Integer id) {
        try {
            User user = userService.getById(id);
            if (user != null) {
                return CommonResult.success(user);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "用户不存在");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "获取失败：" + e.getMessage());
        }
    }

    /**
     * 新增用户
     */
    @PostMapping
    public CommonResult<Boolean> save(@RequestBody User user) {
        try {
            boolean success = userService.save(user);
            if (success) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "新增失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "新增失败：" + e.getMessage());
        }
    }

    /**
     * 更新用户
     */
    @PutMapping("/{id}")
    public CommonResult<Boolean> update(@PathVariable Integer id, @RequestBody User user) {
        try {
            user.setId(id);
            boolean success = userService.update(user);
            if (success) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "更新失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "更新失败：" + e.getMessage());
        }
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public CommonResult<Boolean> delete(@PathVariable Integer id) {
        try {
            boolean success = userService.deleteById(id);
            if (success) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "删除失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "删除失败：" + e.getMessage());
        }
    }

    /**
     * 根据用户名查询用户
     */
    @GetMapping("/username/{username}")
    public CommonResult<User> getByUsername(@PathVariable String username) {
        try {
            User user = userService.getByUsername(username);
            if (user != null) {
                return CommonResult.success(user);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "用户不存在");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据邮箱查询用户
     */
    @GetMapping("/email/{email}")
    public CommonResult<User> getByEmail(@PathVariable String email) {
        try {
            User user = userService.getByEmail(email);
            if (user != null) {
                return CommonResult.success(user);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "用户不存在");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据角色查询用户
     */
    @GetMapping("/role/{role}")
    public CommonResult<List<User>> getByRole(@PathVariable String role) {
        try {
            List<User> users = userService.getByRole(role);
            return CommonResult.success(users);
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据状态查询用户
     */
    @GetMapping("/status/{status}")
    public CommonResult<List<User>> getByStatus(@PathVariable Integer status) {
        try {
            List<User> users = userService.getByStatus(status);
            return CommonResult.success(users);
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "查询失败：" + e.getMessage());
        }
    }

    /**
     * 启用用户
     */
    @PutMapping("/{id}/enable")
    public CommonResult<Boolean> enable(@PathVariable Integer id) {
        try {
            boolean success = userService.enable(id);
            if (success) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "启用失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "启用失败：" + e.getMessage());
        }
    }

    /**
     * 禁用用户
     */
    @PutMapping("/{id}/disable")
    public CommonResult<Boolean> disable(@PathVariable Integer id) {
        try {
            boolean success = userService.disable(id);
            if (success) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "禁用失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "禁用失败：" + e.getMessage());
        }
    }

    /**
     * 修改密码
     */
    @PutMapping("/{id}/password")
    public CommonResult<Boolean> changePassword(
            @PathVariable Integer id, 
            @RequestBody Map<String, String> passwordForm) {
        try {
            String oldPassword = passwordForm.get("oldPassword");
            String newPassword = passwordForm.get("newPassword");
            
            if (oldPassword == null || newPassword == null) {
                return CommonResult.failed(CommonResultCode.ERROR, "旧密码和新密码不能为空");
            }
            
            boolean success = userService.changePassword(id, oldPassword, newPassword);
            if (success) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "密码修改失败，旧密码错误");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "密码修改失败：" + e.getMessage());
        }
    }

    /**
     * 重置密码
     */
    @PutMapping("/{id}/reset-password")
    public CommonResult<Boolean> resetPassword(
            @PathVariable Integer id, 
            @RequestBody Map<String, String> passwordForm) {
        try {
            String newPassword = passwordForm.get("newPassword");
            
            if (newPassword == null) {
                return CommonResult.failed(CommonResultCode.ERROR, "新密码不能为空");
            }
            
            boolean success = userService.resetPassword(id, newPassword);
            if (success) {
                return CommonResult.success(true);
            } else {
                return CommonResult.failed(CommonResultCode.ERROR, "密码重置失败");
            }
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "密码重置失败：" + e.getMessage());
        }
    }

    /**
     * 检查用户名是否存在
     */
    @GetMapping("/check-username/{username}")
    public CommonResult<Boolean> checkUsernameExists(@PathVariable String username) {
        try {
            boolean exists = userService.checkUsernameExists(username);
            return CommonResult.success(exists);
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "检查失败：" + e.getMessage());
        }
    }

    /**
     * 检查邮箱是否存在
     */
    @GetMapping("/check-email/{email}")
    public CommonResult<Boolean> checkEmailExists(@PathVariable String email) {
        try {
            boolean exists = userService.checkEmailExists(email);
            return CommonResult.success(exists);
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "检查失败：" + e.getMessage());
        }
    }

    /**
     * 获取用户总数
     */
    @GetMapping("/count")
    public CommonResult<Integer> getCount() {
        try {
            int count = userService.getCount();
            return CommonResult.success(count);
        } catch (Exception e) {
            return CommonResult.failed(CommonResultCode.ERROR, "获取用户总数失败：" + e.getMessage());
        }
    }
}
