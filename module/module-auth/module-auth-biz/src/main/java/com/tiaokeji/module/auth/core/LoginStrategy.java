package com.tiaokeji.module.auth.core;


import com.tiaokeji.common.core.exception.AuthenticationErrorCode;
import com.tiaokeji.common.core.exception.AuthenticationException;
import com.tiaokeji.common.security.core.LoginUserSession;
import com.tiaokeji.module.auth.core.bo.LoginRequestBo;
import com.tiaokeji.module.auth.core.bo.LoginResultBo;
import org.apache.commons.lang3.StringUtils;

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
     *
     * @param request 登录请求
     * @return 登录结果
     */
    LoginUserSession login(T request);

    default void validateBeforeLogin(T request) {
        if (StringUtils.isBlank(request.getUuid())) {
            throw new AuthenticationException(AuthenticationErrorCode.UNKNOWN_LOGIN_ERROR);
        }
        if (request.getLoginType() == null) {
            throw new AuthenticationException(AuthenticationErrorCode.UNKNOWN_LOGIN_TYPE);
        }
    }

    ;

    /**
     * 验证登录参数
     *
     * @param request 登录请求
     */
    void validateRequest(T request);
}