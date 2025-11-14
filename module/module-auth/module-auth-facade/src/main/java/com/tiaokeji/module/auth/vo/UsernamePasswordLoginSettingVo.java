package com.tiaokeji.module.auth.vo;


import org.mapstruct.Mapper;

/**
 * 账号密码登录设置
 */
@Mapper
public class UsernamePasswordLoginSettingVo {

    private Boolean enableCaptcha;
    private Boolean enableSmsCode;

}
