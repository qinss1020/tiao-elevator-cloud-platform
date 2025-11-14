package com.tiaokeji.common.core.exception;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AuthenticationErrorCode implements ErrorCode {
    /**
     * 认证/授权 异常结果
     */
    CLIENT_NOT_FOUND(100001, "客户不存在"),
    INVALID_USERNAME_OR_PASSWORD(100002, "用户名或密码错误"),
    INVALID_CAPTCHA(100003, "验证码错误"),
    ACCOUNT_LOCKED(100004, "账户已锁定"),
    ACCOUNT_DISABLED(100005, "账户已禁用"),
    CLIENT_DISABLED(100006, "客户端已禁用"),
    UNKNOWN_LOGIN_TYPE(100404, "未知登录方式"),
    UNKNOWN_LOGIN_ERROR(100999, "未知登录错误");

    private final Integer code;
    private final String message;
}
