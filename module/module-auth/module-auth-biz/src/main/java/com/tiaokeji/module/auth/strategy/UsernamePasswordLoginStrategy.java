package com.tiaokeji.module.auth.strategy;


import com.tiaokeji.common.core.exception.AuthenticationErrorCode;
import com.tiaokeji.common.core.exception.AuthenticationException;
import com.tiaokeji.common.security.core.LoginUserSession;
import com.tiaokeji.module.auth.bo.UsernamePasswordLoginRequestBo;
import com.tiaokeji.module.auth.core.LoginStrategy;
import com.tiaokeji.module.auth.core.LoginType;
import com.tiaokeji.module.system.Bo.SysUserBo;
import com.tiaokeji.module.system.service.SysUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * 账号密码登录策略实现类
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class UsernamePasswordLoginStrategy implements LoginStrategy<UsernamePasswordLoginRequestBo> {

    /**
     * 密码编码器
     */
    private final PasswordEncoder passwordEncoder;

    /**
     * 用户服务
     */
    private final SysUserService sysUserService;


    /**
     * 支持的登录类型
     */
    @Override
    public LoginType getLoginType() {
        return LoginType.USERNAME_PASSWORD;
    }

    /**
     * 执行登录
     *
     * @param request 登录请求
     * @return 登录结果
     */
    @Override
    public LoginUserSession login(UsernamePasswordLoginRequestBo request) {

        SysUserBo sysUserBo = sysUserService.queryUserByUserNameOrPhone(request.getUsername());
        // 校验用户存在且密码匹配
        if (sysUserBo == null ||
                !passwordEncoder.matches(request.getPassword(), sysUserBo.getPassword())) {
            throw new AuthenticationException(AuthenticationErrorCode.INVALID_USERNAME_OR_PASSWORD);
        }
        // 创建登录用户会话对象
        return LoginUserSession.builder()
                .userId(sysUserBo.getId())
                .username(sysUserBo.getUsername())
                .displayName(sysUserBo.getDisplayName())
                .disabled(false)
                .build();
    }

    /**
     * 验证登录参数
     *
     * @param request 登录请求
     */
    @Override
    public void validateRequest(UsernamePasswordLoginRequestBo request) {

    }
}
