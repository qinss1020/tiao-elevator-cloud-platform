package com.tiaokeji.module.auth.dto;


import com.tiaokeji.module.auth.bo.UsernamePasswordLoginRequestBo;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户名密码登录参数
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = UsernamePasswordLoginRequestBo.class)
public class UsernamePasswordLoginParamsDto  extends  LoginParamsDto{


    /**
     * 登录用户名
     */
    private String username;

    /**
     * 登录密码
     */
    private String password;

    /**
     * 验证码
     */
    private String captcha;

    /**
     * 短信验证码
     */
    private String smsCode;

}
