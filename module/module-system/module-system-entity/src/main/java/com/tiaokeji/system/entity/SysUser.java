package com.tiaokeji.system.entity;


import com.tiaokeji.common.jpa.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Comment;

/**
 * 系统用户账户表实体类
 */
@Data
@Entity
@Table(name = "sys_user")
@EqualsAndHashCode(callSuper = true)
public class SysUser extends BaseEntity {

    /**
     * 显示名称,可重复
     */
    @Comment("用于显示的用户名称,可重复")
    @Column(nullable = false)
    private String displayName;

    /**
     * 用户名、登录账号。全局唯一
     */
    @Comment("用户名、登录账号。全局唯一")
    @Column(unique = true, nullable = false)
    private String username;

    /**
     * 用户密码
     */
    @Comment("用户密码")
    @Column(nullable = false)
    private String password;

    /**
     * 用户手机号
     */
    @Comment("用户手机号")
    @Column(nullable = false)
    private String phoneNumber;

    /**
     * 上次登录时间
     */
    @Comment("上次登录时间")
    private String lastLoginTime;

    /**
     * 关联的组织机构
     */
    @Comment("关联的组织机构")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "org_id")
    private SysOrganization organization;


}
