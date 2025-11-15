package com.tiaokeji.common.security.config.properties;


import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Collections;
import java.util.List;

import static com.tiaokeji.common.security.config.properties.SecurityProperties.PREFIX;


/**
 * 安全相关配置
 */
@Getter
@Setter
@ConfigurationProperties(prefix = PREFIX)
public class SecurityProperties {
    final static String PREFIX = "security";


    /**
     * 排除路径
     */
    private List<String> permitUrls = Collections.emptyList();

    /**
     * 客户端认证
     */
    private ClientSecurityProperties clientAuth;

    /**
     * jwt配置
     */
    private JWTProperties jwt;


    @Getter
    @Setter
    public static class ClientSecurityProperties {

        /**
         * 是否开启客户端认证
         */
        private boolean enabled = false;

        /**
         * 携带客户端key的头
         */
        private String header = "X-Auth-Client";
    }


    @Getter
    @Setter
    public static class JWTProperties {


        /**
         * 是否开启刷新token
         */
        private Boolean enableRefreshToken = false;

        /**
         * 是否允许多处登录
         */
        private Boolean allowMultiLogin = true;


        /**
         * token加密key
         */
        private String accessTokenSecret = "e3Wb0VZs6xPzEwO3a3+vOeBqfphsoPe4C/8zD7i4LJo=";
        private String refreshTokenSecret = "e3Wb0VZs6xPzEwO3a3+vOeBqfphsoPe4C/8zD7i4LJo=";


        /**
         * 访问token过期时间，默认：15分钟
         */
        private long accessExpireMs = 15 * 60 * 1000;

        /**
         * 刷新token过期时间，默认：7天
         */
        private long refreshExpireMs = 7 * 24 * 60 * 60 * 1000;


        /**
         * accessToken 前缀，默认：Bearer
         */
        private String accessTokenPrefix = "Bearer";

        /**
         * refreshToken 前缀，默认：Refresh
         */
        private String refreshTokenPrefix = "Refresh";

        /**
         * token请求头的key
         */
        private String header = "Authorization";


        /**
         * token类型声明的claim名称
         */
        private String tokenTypeClaim = "type";

        /**
         * 访问token的类型标识符
         */
        private String accessType = "access";

        /**
         * 刷新token的类型标识符
         */
        private String refreshType = "refresh";
    }

}
