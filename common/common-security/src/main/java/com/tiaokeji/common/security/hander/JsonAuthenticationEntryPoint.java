package com.tiaokeji.common.security.hander;

import com.tiaokeji.common.core.exception.BusinessErrorCode;
import com.tiaokeji.common.web.util.ResponseUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JsonAuthenticationEntryPoint implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        ResponseUtils.writeErrorCode(response, BusinessErrorCode.UNAUTHORIZED);
    }
}
