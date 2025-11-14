package com.tiaokeji.common.core.util;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;


@Slf4j
@Component
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ApplicationContextHolder implements ApplicationContextAware {

    @Getter(AccessLevel.PUBLIC)
    private static ApplicationContext applicationContext;

    /**
     * @param applicationContext 应用上下文
     * @throws BeansException -
     */
    @Override
    public void setApplicationContext(@NonNull ApplicationContext applicationContext) throws BeansException {
        ApplicationContextHolder.applicationContext = applicationContext;
        log.info("ApplicationContextHolder initialization is complete!");
    }
}
