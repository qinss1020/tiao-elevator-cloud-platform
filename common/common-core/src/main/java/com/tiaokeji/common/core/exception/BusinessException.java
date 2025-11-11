package com.tiaokeji.common.core.exception;

import lombok.Getter;

@Getter
public class BusinessException extends GlobalException {


    private final Integer code;
    private final String message;

    public BusinessException(BusinessErrorCode errorCode) {
        super(errorCode.getMessage());
        this.message = errorCode.getMessage();
        this.code = errorCode.getCode();
    }


    public BusinessException(BusinessErrorCode errorCode, Throwable cause) {
        super(cause);
        this.code = errorCode.getCode();
        this.message = errorCode.getMessage();
    }
}
