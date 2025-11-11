package com.tiaokeji.common.auth.domain;

import com.tiaokeji.common.auth.core.LoginType;
import lombok.Data;

import java.util.Map;

/**
 * 统一登录请求对象
 */
@Data
public class LoginRequest {
    /**
     * 登录类型
     */
    private String loginType;

    /**
     * 扩展参数，不同登录类型的特定参数
     */
    private Map<String, Object> params;

    /**
     * 获取登录类型枚举
     */
    public LoginType getLoginTypeEnum() {
        return LoginType.fromCode(loginType);
    }
}