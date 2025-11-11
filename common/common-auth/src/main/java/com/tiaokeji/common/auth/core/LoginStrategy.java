package com.tiaokeji.common.auth.core;


import com.tiaokeji.common.auth.domain.LoginRequest;
import com.tiaokeji.common.auth.domain.LoginResult;

/**
 * 登录策略接口
 */
public interface LoginStrategy {

    /**
     * 支持的登录类型
     */
    LoginType getLoginType();

    /**
     * 执行登录
     * @param request 登录请求
     * @return 登录结果
     */
    LoginResult login(LoginRequest request);

    /**
     * 验证登录参数
     * @param request 登录请求
     */
    void validateRequest(LoginRequest request);
}