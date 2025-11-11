package com.tiaokeji.system.entity;


import com.tiaokeji.common.jpa.domain.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * 系统用户账户表实体类
 */
@Entity
@Table(name = "sys_user")
public class SysUser extends BaseEntity {
}
