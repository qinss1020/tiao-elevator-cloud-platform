package com.tiaokeji.module.auth.core;


import com.tiaokeji.module.auth.core.bo.LoginRequestBo;
import com.tiaokeji.module.auth.core.bo.LoginResultBo;

/**
 * 登录策略接口
 */
public interface LoginStrategy<T extends LoginRequestBo> {

    /**
     * 支持的登录类型
     */
    LoginType getLoginType();

    /**
     * 执行登录
     * @param request 登录请求
     * @return 登录结果
     */
    LoginUserSession login(T request);

    /**
     * 验证登录参数
     * @param request 登录请求
     */
    void validateRequest(T request);
}