package com.tiaokeji.common.security.exception;

import org.springframework.security.core.AuthenticationException;

/**
 * 客户端找不到异常
 */
public class ClientNotFoundException extends AuthenticationException {
    public ClientNotFoundException(String msg) {
        super(msg);
    }

    public ClientNotFoundException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
