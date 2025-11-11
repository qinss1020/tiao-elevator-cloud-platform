package com.tiaokeji.system.entity;

import com.tiaokeji.common.jpa.domain.BaseEntity;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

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
    private Long owner;

    /**
     * 企业id
     */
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
    private String unifiedSocialCreditIdentifier;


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
