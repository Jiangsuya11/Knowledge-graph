package com.warmer.web.exception;


import com.warmer.web.result.IResultEnum;

/**
 * 业务异常类
 */
public class BusinessException extends YedooException {

    private static final long serialVersionUID = 1L;

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(IResultEnum iResultEnum) {
        super(iResultEnum);
    }

    public BusinessException(IResultEnum iResultEnum, Throwable throwable) {
        super(iResultEnum, throwable);
    }

}
