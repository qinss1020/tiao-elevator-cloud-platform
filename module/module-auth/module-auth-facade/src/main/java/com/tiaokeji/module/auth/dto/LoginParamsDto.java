package com.tiaokeji.module.auth.dto;

import com.tiaokeji.module.auth.core.LoginType;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public abstract class LoginParamsDto {

    @NotBlank(message = "非法登录请求")
    private String uuid;

    @NotBlank(message = "非法登录请求")
    private LoginType loginType;
}
