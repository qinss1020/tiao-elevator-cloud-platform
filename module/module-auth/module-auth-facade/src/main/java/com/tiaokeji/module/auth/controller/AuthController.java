package com.tiaokeji.module.auth.controller;

import com.tiaokeji.common.web.wrapper.ApiResponse;
import com.tiaokeji.module.auth.dto.UsernamePasswordLoginParamsDto;
import com.tiaokeji.module.auth.facade.AuthFacadeService;
import com.tiaokeji.module.auth.vo.LoginResultVo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 认证服务 http接口
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthFacadeService authFacadeService;

    /**
     * 用户名和密码登录
     *
     * @param loginParamsDto 登录参数
     * @return 返回登陆结果
     */
    @PostMapping("/login")
    public LoginResultVo usernameLogin(@Validated @RequestBody UsernamePasswordLoginParamsDto loginParamsDto) {
        return authFacadeService.login(loginParamsDto);
    }


}
