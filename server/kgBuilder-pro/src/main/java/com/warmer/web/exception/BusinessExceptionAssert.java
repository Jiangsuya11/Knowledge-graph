package com.warmer.web.exception;


import com.warmer.web.result.IResultEnum;

/**
  * 业务异常断言
 */
public interface BusinessExceptionAssert extends IResultEnum, Assert {

    @Override
    default YedooException newException() {
        return new BusinessException(this);
    }

}
