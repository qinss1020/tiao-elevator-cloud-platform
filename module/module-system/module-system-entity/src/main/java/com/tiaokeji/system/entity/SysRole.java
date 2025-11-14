package com.tiaokeji.system.entity;

import com.tiaokeji.common.jpa.domain.BaseEntity;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 角色实体类
 */
@Data
@Entity
@EqualsAndHashCode(callSuper = true)
public class SysRole extends BaseEntity {
}
