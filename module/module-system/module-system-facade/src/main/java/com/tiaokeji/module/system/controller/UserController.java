package com.tiaokeji.module.system.controller;

import com.tiaokeji.module.system.vo.UserAuthInfoVo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/system/user")
public class UserController {


    @GetMapping("/auth-info")
    public UserAuthInfoVo userAuthInfo(){
        return new UserAuthInfoVo();
    }

}
