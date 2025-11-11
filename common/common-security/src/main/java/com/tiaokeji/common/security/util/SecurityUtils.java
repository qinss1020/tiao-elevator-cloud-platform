package com.tiaokeji.common.security.util;

import com.tiaokeji.common.security.core.LoginUserSession;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;


/**
 * 安全工具类，用于在静态环境获取用户身份信息
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class SecurityUtils {


    public static Long getUserId(){
        return getLoginUserSession().getUserId();
    }

    public static LoginUserSession getLoginUserSession(){
        return null;
    }

    public static Long getDeptId() {
        return getLoginUserSession().getDepartmentId();
    }
}
