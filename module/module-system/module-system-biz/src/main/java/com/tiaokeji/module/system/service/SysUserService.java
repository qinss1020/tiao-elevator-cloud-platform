package com.tiaokeji.module.system.service;

import com.tiaokeji.module.system.Bo.SysUserBo;

/**
 * 用户服务
 *
 * @author tiaokeji
 */
public interface SysUserService {

    /**
     * 通过用户名或手机号查询用户信息
     *
     * @param usernameOrPhone 用户名或手机号
     * @return 用户信息
     */
    SysUserBo queryUserByUserNameOrPhone(String usernameOrPhone);


    /**
     * 通过用户ID查询用户信息
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    SysUserBo queryUserByUserId(Long userId);

    /**
     * 创建一个简单用户.
     * 用于手机号登录时, 如果用户不存在则创建一个简单用户。此途径创建的用户信息不完整，仅包含手机号等必要信息。
     * 缺少：用户名、密码、头像等信息，后续可通过完善资料接口补全。
     * 该用户如果不重置密码，后续只能通过短信验证码登录。
     *
     * @param phone 手机号
     * @return 用户信息
     */
    SysUserBo createSimpleUser(String phone);




}
