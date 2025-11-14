package com.tiaokeji.module.system.service.impl;

import com.tiaokeji.common.core.util.MapstructUtils;
import com.tiaokeji.module.system.Bo.SysUserBo;
import com.tiaokeji.module.system.service.SysUserService;
import com.tiaokeji.system.entity.SysUser;
import com.tiaokeji.system.repository.SysUserRepository;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Slf4j
@Service
@RequiredArgsConstructor
public class SysUserServiceImpl implements SysUserService {

    private final SysUserRepository sysUserRepository;

    /**
     * 通过用户名或手机号查询用户信息
     *
     * @param usernameOrPhone 用户名或手机号
     * @return 用户信息。如果不存在则返回 null
     */
    @Nullable
    @Override
    public SysUserBo queryUserByUserNameOrPhone(@Nonnull String usernameOrPhone) {
        Optional<SysUser> sysUser = sysUserRepository.findByUsernameOrPhoneNumber(usernameOrPhone);
        return sysUser.map(user -> MapstructUtils.convert(user, SysUserBo.class)).orElse(null);
    }

    /**
     * 通过用户ID查询用户信息
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    @Override
    public SysUserBo queryUserByUserId(Long userId) {
        Optional<SysUser> sysUser = sysUserRepository.findById(userId);
        return sysUser.map(user -> MapstructUtils.convert(user, SysUserBo.class)).orElse(null);
    }

    /**
     * 创建一个简单用户.
     * 用于手机号登录时, 如果用户不存在则创建一个简单用户。此途径创建的用户信息不完整，仅包含手机号等必要信息。
     * 缺少：用户名、密码、头像等信息，后续可通过完善资料接口补全。
     * 该用户如果不重置密码，后续只能通过短信验证码登录。
     *
     * @param phone 手机号
     * @return 用户信息
     */
    @Override
    public SysUserBo createSimpleUser(String phone) {
        return null;
    }
}
