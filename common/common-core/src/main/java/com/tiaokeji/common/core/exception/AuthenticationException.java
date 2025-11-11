package com.tiaokeji.common.core.exception;

import lombok.Getter;

@Getter
public class AuthenticationException  extends GlobalException {


    private final Integer code;
    private final String message;

    public AuthenticationException(AuthenticationErrorCode errorCode) {
        super(errorCode.getMessage());
        this.message = errorCode.getMessage();
        this.code = errorCode.getCode();
    }


    public AuthenticationException(AuthenticationErrorCode errorCode, Throwable cause) {
        super(cause);
        this.code = errorCode.getCode();
        this.message = errorCode.getMessage();
    }
}
