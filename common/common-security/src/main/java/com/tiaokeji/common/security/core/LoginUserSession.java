package com.tiaokeji.common.security.core;

import com.tiaokeji.common.security.domain.AuthClient;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/**
 * 登录用户会话信息（存入 Redis）
 * <p>
 * 用于：
 * - 鉴权时加载 SecurityContext
 * - 控制登录状态
 * - 滑动过期
 * - 多端登录策略
 */
@Getter(AccessLevel.PUBLIC)
@Setter(AccessLevel.PACKAGE)
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginUserSession implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 会话id（与JWT绑定）
     */
    private String sessionId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 显示名称
     */
    private String displayName;

    /**
     * 角色集
     */
    private Set<String> roles;

    /**
     * 权限集
     */
    private Set<String> permissions;

    /**
     * 资源ACL权限：例如 { "menu:xxx": ["read", "update"] }
     */
    private Map<String, Set<String>> aclPermissions;

    /**
     * 数据权限作用域
     */
    private Set<String> scopes;

    /**
     * 部门ID列表
     */
    private Long departmentId;

    /**
     * 登录时间
     */
    private LocalDateTime loginTime;

    /**
     * 最后活跃时间（用于滑动过期）
     */
    private LocalDateTime lastActiveTime;

    /**
     * 登录UA
     */
    private String userAgent;

    /**
     * 登录IP
     */
    private String loginIpAddress;

    /**
     * 登录客户端信息
     */
    private AuthClient loginClient;

    /**
     * 是否个人账户
     */
    private Boolean personalAccount;

    /**
     * 当前企业ID
     */
    private String currentEnterprise;

    /**
     * 所属企业ID列表
     */
    private Set<String> enterprises;

    /**
     * 会话是否被禁用（被踢下线、冻结等）
     */
    private boolean disabled;

    /**
     * 扩展属性（如租户ID、地域、设备号等）
     */
    private Map<String, Object> attributes;

    private String accessToken;
    private String accessTokenId;

    private String refreshToken;
    private String refreshTokenId;

    private Long sessionExpireTimestamp;


    /**
     * 应用函数对当前对象进行处理，并返回处理结果
     * @param function 处理函数
     * @return 处理结果
     */
    protected LoginUserSession apply(Function<LoginUserSession, LoginUserSession> function) {
        return function.apply(this);
    }
}
