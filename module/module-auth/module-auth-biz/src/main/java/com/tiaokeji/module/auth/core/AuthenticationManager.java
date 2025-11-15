package com.tiaokeji.module.auth.core;


import com.tiaokeji.common.core.exception.AuthenticationErrorCode;
import com.tiaokeji.common.core.exception.AuthenticationException;
import com.tiaokeji.common.security.core.JwtTokenSessionManager;
import com.tiaokeji.common.security.core.LoginUserSession;
import com.tiaokeji.module.auth.core.bo.LoginRequestBo;
import com.tiaokeji.module.auth.core.bo.LoginResultBo;
import com.tiaokeji.module.auth.factory.LoginStrategyFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 身份认证管理器
 */
@Component
@RequiredArgsConstructor
public class AuthenticationManager {

    private final LoginStrategyFactory loginStrategyFactory;
    private final JwtTokenSessionManager jwtTokenSessionManager;


    @SuppressWarnings("all")
    public LoginResultBo authentication(LoginRequestBo loginRequest) throws AuthenticationException {

        LoginStrategy strategy;
        try {
            strategy = loginStrategyFactory.getStrategy(loginRequest.getLoginType());
        } catch (Exception e) {
            throw new AuthenticationException(AuthenticationErrorCode.UNKNOWN_LOGIN_TYPE, e);
        }
        strategy.validateBeforeLogin(loginRequest);
        strategy.validateRequest(loginRequest);
        return generateLoginResult(strategy.login(loginRequest));

    }


    private LoginResultBo generateLoginResult(LoginUserSession userSession) {
        userSession = jwtTokenSessionManager.loginSession(userSession);
        return new LoginResultBo()
                .setAccessToken(userSession.getAccessToken())
                .setRefreshToken(userSession.getRefreshToken());
    }


}
