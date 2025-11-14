package com.tiaokeji.module.auth.core.bo;

import com.tiaokeji.module.auth.core.LoginType;
import lombok.Data;

import java.util.Map;

/**
 * 统一登录请求对象
 */
public interface LoginRequestBo {


    String getUuid();
    LoginType getLoginType();


}