package com.warmer.web.enums;

/**
 * 登录结果枚举
 */
public enum LoginResult {
    SUCCESS("登录成功"),
    USER_NOT_FOUND("用户不存在"),
    PASSWORD_ERROR("密码错误"),
    USER_DISABLED("用户已被禁用"),
    INVALID_PARAMS("用户名或密码不能为空");

    private final String message;

    LoginResult(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
