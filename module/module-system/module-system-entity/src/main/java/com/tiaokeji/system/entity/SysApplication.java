package com.tiaokeji.system.entity;

import com.tiaokeji.common.jpa.domain.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * 系统应用
 */
@Entity
@Table(name = "sys_application")
public class SysApplication extends BaseEntity {

    /**
     * 应用名称
     */
    private String appName;

    /**
     * 应用编码
     */
    private String appCode;

    /**
     * 应用密钥
     */
    private String appSecret;

    /**
     * 应用类型
     */
    private String appType;

    /**
     * 应用状态：0-禁用，1-启用
     */
    private String appStatus;

    /**
     * 应用描述
     */
    private String appDescription;

    /**
     * 必须依赖其他应用才能运行，多个逗号分隔
     */
    private String appDependence;


}
