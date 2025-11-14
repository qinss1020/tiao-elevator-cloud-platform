package com.tiaokeji.module.auth.vo;


import com.tiaokeji.module.auth.core.bo.LoginResultBo;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

@Data
@AutoMapper(target = LoginResultBo.class)
public class LoginResultVo {
    /**
     * 访问token
     */
    private String accessToken;

    /**
     * 刷新token
     */
    private String refreshToken;
}
