package com.tiaokeji.common.security.util;

import com.tiaokeji.common.core.exception.BusinessErrorCode;
import com.tiaokeji.common.core.exception.BusinessException;
import com.tiaokeji.common.security.core.LoginUserSession;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


/**
 * 安全工具类，用于在静态环境获取用户身份信息
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class SecurityUtils {


    public static Long getUserId(){
        return getLoginUserSession().getUserId();
    }

    /**
     * 获取用户
     **/
    public static LoginUserSession getLoginUserSession() {
        try {
            return (LoginUserSession) getAuthentication().getPrincipal();
        } catch (Exception e) {
            throw new BusinessException(BusinessErrorCode.UNAUTHORIZED);
        }
    }

    public static Long getDeptId() {
        return getLoginUserSession().getDepartmentId();
    }

    /**
     * 获取Authentication
     */
    public static Authentication getAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

}
