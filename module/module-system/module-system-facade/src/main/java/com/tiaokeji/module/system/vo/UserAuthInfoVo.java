package com.tiaokeji.module.system.vo;

import lombok.Data;

import java.util.List;


/**
 * 用户认证信息视图对象<br/>
 * 包括：用户名、显示名称、头像、角色列表和权限列表
 */
@Data
public class UserAuthInfoVo {

    /**
     * 用户名
     */
    private String username;


    /**
     * 显示名称
     */
    private String displayName;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 角色列表
     */
    private List<String> roles;

    /**
     * 权限列表
     */
    private List<String> permissions;
}
