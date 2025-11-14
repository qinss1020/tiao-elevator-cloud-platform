package com.tiaokeji.module.auth.bo;

import com.tiaokeji.module.auth.core.LoginType;
import com.tiaokeji.module.auth.core.bo.CaptchaCodeBo;
import com.tiaokeji.module.auth.core.bo.LoginRequestBo;
import com.tiaokeji.module.auth.core.bo.SmsCodeBo;
import lombok.*;

/**
 * 用户名和密码登录的业务数据参数
 */
@Data
public class UsernamePasswordLoginRequestBo implements LoginRequestBo, SmsCodeBo, CaptchaCodeBo {

    private String uuid;
    private String username;
    private String password;
    private String smsCode;
    private String captchaCode;
    private LoginType loginType;

}
