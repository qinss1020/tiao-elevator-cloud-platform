package com.tiaokeji.system.entity;

import com.tiaokeji.common.jpa.domain.BaseEntity;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 组织机构表 sys_organization
 * 各个组织根节点是企业，公司->部门->团队->个人
 */

@Data
@Entity
@EqualsAndHashCode(callSuper = true)
public class SysOrganization  extends BaseEntity {

    /**
     * 组织名称
     */
    private String orgName;

    /**
     * 组织类型（1公司 2部门 3团队）
     */
    private String orgType;

    /**
     * 上级组织ID
     */
    private Long parentId;

    /**
     * 负责人用户ID
     */
    private Long leaderUserId;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 组织状态（0正常 1停用）
     */
    private String status;

}
