package com.tiaokeji.module.auth.dto;

import com.tiaokeji.module.auth.core.LoginType;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public abstract class LoginParamsDto {

    private String uuid;


    private LoginType loginType;
}
