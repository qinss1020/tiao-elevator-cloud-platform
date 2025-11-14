package com.tiaokeji.module.auth.core.bo;

/**
 * 图片验证码bo接口
 */
public interface CaptchaCodeBo {

    String getUuid();

    String getCaptchaCode();

}
