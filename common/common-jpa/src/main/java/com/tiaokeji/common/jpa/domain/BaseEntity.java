package com.tiaokeji.common.jpa.domain;

import com.tiaokeji.common.security.util.SecurityUtils;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;
import java.time.LocalDateTime;


@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 自动创建时间
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // 自动更新时间
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // 逻辑删除
    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;

    // 乐观锁
    @Version
    private Integer version;

    // 审计字段：创建人、更新人、创建部门
    @CreatedBy
    @Column(name = "created_by", updatable = false)
    private Long createdBy;

    @LastModifiedBy
    @Column(name = "updated_by")
    private Long updatedBy;

    @Column(name = "dept_id", updatable = false)
    private Long deptId;

    // ----------------- JPA 生命周期回调 -----------------
    /**
     * 在保存之前自动填充创建人和创建部门
     */
    @PrePersist
    public void prePersist() {
        if (this.createdBy == null) this.createdBy = SecurityUtils.getUserId();
        if (this.deptId == null) this.deptId = SecurityUtils.getDeptId();
    }

    /**
     * 在更新之前自动填充更新人
     */
    @PreUpdate
    public void preUpdate() {
        this.updatedBy = SecurityUtils.getUserId();
    }

}
