package com.tiaokeji.module.auth.core.bo;

import lombok.Data;


/**
 * 统一登录响应对象
 */
@Data
public class LoginResultBo {

    /**
     * 访问token
     */
    private String accessToken;

    /**
     * 刷新token
     */
    private String refreshToken;
}
