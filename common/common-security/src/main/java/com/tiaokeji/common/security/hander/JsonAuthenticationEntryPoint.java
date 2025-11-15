package com.tiaokeji.common.security.hander;

import com.tiaokeji.common.core.exception.BusinessErrorCode;
import com.tiaokeji.common.web.util.ResponseUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;


/**
 * 未认证返回401
 */
@Slf4j
@Component
public class JsonAuthenticationEntryPoint implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        // 打印请求未授权的URL
        log.warn("Unauthorized request URL: {}", request.getRequestURI());
        ResponseUtils.writeErrorCode(response, BusinessErrorCode.UNAUTHORIZED);
    }
}
