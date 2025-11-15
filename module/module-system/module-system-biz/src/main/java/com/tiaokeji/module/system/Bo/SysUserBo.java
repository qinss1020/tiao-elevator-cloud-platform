package com.tiaokeji.module.system.Bo;

import com.tiaokeji.system.entity.SysUser;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 系统用户 业务对象
 */
@Data
@AutoMapper(target = SysUser.class)
public class SysUserBo {

    /**
     * 用户ID
     */
    private Long id;

    /**
     * 显示名称,可重复
     */
    private String displayName;

    /**
     * 用户名、登录账号。全局唯一
     */

    private String username;

    /**
     * 用户密码
     */
    private String password;

    /**
     * 用户手机号
     */
    private String phoneNumber;

    /**
     * 上次登录时间
     */
    private String lastLoginTime;

}
