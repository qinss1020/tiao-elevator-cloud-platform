package com.tiaokeji.module.auth.factory;

import com.tiaokeji.module.auth.core.LoginStrategy;
import com.tiaokeji.module.auth.core.LoginType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 登录策略工厂
 */
@Component
public class LoginStrategyFactory {

    private final Map<LoginType, LoginStrategy<?>> strategyMap;

    @Autowired
    public LoginStrategyFactory(List<LoginStrategy<?>> strategies) {
        this.strategyMap = strategies.stream()
                .collect(Collectors.toMap(LoginStrategy::getLoginType, strategy -> strategy));
    }

    /**
     * 获取登录策略
     */
    public LoginStrategy<?> getStrategy(LoginType loginType) {
        LoginStrategy<?> strategy = strategyMap.get(loginType);
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported login type: " + loginType.getCode());
        }
        return strategy;
    }

    /**
     * 获取登录策略
     */
    public LoginStrategy<?> getStrategy(String loginTypeCode) {
        return getStrategy(LoginType.fromCode(loginTypeCode));
    }
}