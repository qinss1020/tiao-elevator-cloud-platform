package com.tiaokeji.common.security.hander;

import com.tiaokeji.common.core.exception.BusinessErrorCode;
import com.tiaokeji.common.web.util.ResponseUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;


/**
 * 没有权限，返回403
 */
@Slf4j
@Component
public class JsonAccessDeniedHandler implements AccessDeniedHandler {
    @Override
    public void handle(HttpServletRequest request,
                       HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException {
        log.error(accessDeniedException.getMessage(), accessDeniedException);
        ResponseUtils.writeErrorCode(response, BusinessErrorCode.FORBIDDEN);
    }
}
