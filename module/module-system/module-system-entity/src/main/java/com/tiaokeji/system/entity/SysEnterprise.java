package com.tiaokeji.system.entity;

import com.tiaokeji.common.jpa.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Comment;

import java.util.Set;

/**
 * sys_enterprise 企业表实体类
 */
@Data
@Entity
@EqualsAndHashCode(callSuper = true)
public class SysEnterprise extends BaseEntity {

    /**
     * 企业所有者
     */
    @Comment("企业所有者")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_user_id", nullable = false)
    private SysUser ownerUserId;

    /**
     * 企业编码,唯一,不为空，长度100,不允许修改
     */
    @Comment("企业编码编号")
    @Column(length = 100, nullable = false, unique = true)
    private String enterpriseCode;

    /**
     * 企业
     */
    private String enterpriseName;


    /**
     * 组织机构代码
     */
    private String organizationCode;


    /**
     * 统一社会信用代码
     */
    @Comment("统一社会信用代码")
    private String unifiedSocialCreditIdentifier;

    /**
     * 注册地址
     */
    @Comment("注册地址")
    private String address;


    /**
     * 所在省级行政区
     */
    private String Province;
    /**
     * 所在地级行政区
     */
    private String Prefecture;

    /**
     * 所在区县级行政区
     */
    private String County;

    private Set<SysApplication> applications;


}
