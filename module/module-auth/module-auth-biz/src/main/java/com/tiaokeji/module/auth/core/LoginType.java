package com.tiaokeji.module.auth.core;

import lombok.Getter;

/**
 * 登录类型枚举
 */
@Getter
public enum LoginType {
    /**
     * 用户名密码登录
     */
    USERNAME_PASSWORD("username_password", "用户名密码登录"),

    /**
     * OAuth2登录
     */
    OAUTH2("oauth2", "OAuth2登录"),

    /**
     * 授权码登录
     */
    AUTHORIZATION_CODE("authorization_code", "授权码登录"),

    /**
     * 手机号登录
     */
    PHONE("phone", "手机号登录"),

    /**
     * 扫码登录
     */
    QR_CODE("qr_code", "扫码登录");

    private final String code;
    private final String description;

    LoginType(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public static LoginType fromCode(String code) {
        for (LoginType type : values()) {
            if (type.code.equals(code)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown login type: " + code);
    }
}