package com.warmer.web.model;

import com.warmer.web.entity.User;
import com.warmer.web.enums.LoginResult;

/**
 * 登录响应对象
 */
public class LoginResponse {
    private LoginResult result;
    private User user;
    private String message;

    public LoginResponse(LoginResult result) {
        this.result = result;
        this.message = result.getMessage();
    }

    public LoginResponse(LoginResult result, User user) {
        this.result = result;
        this.user = user;
        this.message = result.getMessage();
    }

    public LoginResponse(LoginResult result, String message) {
        this.result = result;
        this.message = message;
    }

    public LoginResult getResult() {
        return result;
    }

    public void setResult(LoginResult result) {
        this.result = result;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return result == LoginResult.SUCCESS;
    }
}
