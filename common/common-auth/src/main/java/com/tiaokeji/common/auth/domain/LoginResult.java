package com.tiaokeji.common.auth.domain;

import lombok.Data;


/**
 * 统一登录响应对象
 */
@Data
public class LoginResult {

    /**
     * 访问token
     */
    private String accessToken;

    /**
     * 刷新token
     */
    private String refreshToken;
}
