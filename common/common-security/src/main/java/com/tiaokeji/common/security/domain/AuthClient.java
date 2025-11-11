package com.tiaokeji.common.security.domain;

import jakarta.annotation.Nonnull;
import lombok.Builder;
import lombok.Getter;

import java.util.Set;

/**
 * 登录客户端，记录了请求来源是什么客户端
 */
@Builder
@Getter
public class AuthClient {


    /**
     * 客户端名称
     */
    @Nonnull
    private String clientName;

    /**
     * 客户端key
     */
    @Nonnull
    private String ClientKey;

    /**
     * 客户端设备类型：Web、PcClient、MiniProgram、MobileApplication、External
     */
    @Nonnull
    private String deviceType;


    /**
     * 允许的登录类型
     */
    @Nonnull
    private Set<String> loginType;


    /**
     * 是否开启刷新token
     */
    @Nonnull
    private Boolean enableRefreshToken;

    /**
     * 访问token密钥
     */
    @Nonnull
    private String accessTokenSecret;

    /**
     * 刷新token密钥
     */
    @Nonnull
    private String refreshTokenSecret;

    /**
     * 访问token过期时间，单位：ms
     */
    @Nonnull
    private Long accessTokenExpireMs;

    /**
     * 刷新token过期时间，单位：ms
     */
    @Nonnull
    private Long refreshTokenExpireMs;

    /**
     * 允许多处登录
     */
    @Nonnull
    private Boolean allowMultipleLogin;

    /**
     * 是否启用
     */
    @Nonnull
    private Boolean enabled;              // 是否启用

    /**
     * 允许访问的来源。默认留空为不限制来源
     */
    private String allowedOrigins;        // 允许访问的来源域名/IP

}
