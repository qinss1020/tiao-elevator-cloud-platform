package com.tiaokeji.common.auth.manager;


import cn.hutool.core.exceptions.ExceptionUtil;
import com.tiaokeji.common.auth.core.LoginStrategy;
import com.tiaokeji.common.auth.core.LoginType;
import com.tiaokeji.common.auth.domain.LoginRequest;
import com.tiaokeji.common.auth.domain.LoginResult;
import com.tiaokeji.common.auth.factory.LoginStrategyFactory;
import com.tiaokeji.common.core.exception.AuthenticationErrorCode;
import com.tiaokeji.common.core.exception.AuthenticationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 身份认证管理器
 */
@Component
@RequiredArgsConstructor
public class AuthenticationManager {

    private final LoginStrategyFactory loginStrategyFactory;


    public LoginResult authentication(LoginRequest loginRequest) throws AuthenticationException {

        LoginStrategy strategy;
        try {
            strategy = loginStrategyFactory.getStrategy(loginRequest.getLoginType());
        } catch (Exception e) {
            throw new AuthenticationException(AuthenticationErrorCode.UNKNOWN_LOGIN_TYPE, e);
        }

        strategy.validateRequest(loginRequest);
        return strategy.login(loginRequest);


    }


}
