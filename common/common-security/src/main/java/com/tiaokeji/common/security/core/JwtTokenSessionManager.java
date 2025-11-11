package com.tiaokeji.common.security.core;

import cn.hutool.core.lang.UUID;
import com.tiaokeji.common.security.config.properties.SecurityProperties;
import com.tiaokeji.common.security.context.ClientContextHolder;
import com.tiaokeji.common.security.domain.AuthClient;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.Map;

import static com.tiaokeji.common.security.config.properties.SecurityProperties.*;

@Component
@Slf4j
public class JwtTokenSessionManager {

    private final JWTProperties jwtProperties;

    private final SecretKey accessTokenSecretKey;
    private final SecretKey refreshTokenSecretKey;
    private final ValueOperations<String, LoginUserSession> sessionOps;


    public JwtTokenSessionManager(
            SecurityProperties securityProperties,
            RedisTemplate<String, LoginUserSession> redisTemplate
    ) {
        this.jwtProperties = securityProperties.getJwt();
        sessionOps = redisTemplate.opsForValue();
        accessTokenSecretKey = Keys.hmacShaKeyFor(securityProperties.getJwt().getAccessTokenSecret().getBytes(StandardCharsets.UTF_8));
        refreshTokenSecretKey = Keys.hmacShaKeyFor(securityProperties.getJwt().getRefreshTokenSecret().getBytes(StandardCharsets.UTF_8));
    }


    /**
     * 构造生成AccessToken并注册到redis
     *
     * @param session 会话信息
     * @return accessToken
     */
    public synchronized String generateAccessTokenFromUserId(LoginUserSession session) {
        Date expiryDate = new Date(System.currentTimeMillis() + jwtProperties.getAccessExpireMs());
        return Jwts.builder()
                .subject(session.getSessionId())
                .claim(jwtProperties.getTokenTypeClaim(), jwtProperties.getAccessType())
                .issuedAt(new Date())
                .expiration(expiryDate)
                .signWith(accessTokenSecretKey)
                .compact();
    }


    /**
     * 构造生成RefreshToken并注册到redis
     *
     * @param session 会话信息
     * @return 会话信息
     */
    public synchronized String generateRefreshTokenFromUserId(LoginUserSession session) {

        // 准备token所需数据
        AuthClient authClient = ClientContextHolder.get();
        String jwtId = UUID.fastUUID().toString().toLowerCase().replaceAll("-", "");
        String sessionId = session.getSessionId();
        Date expiryDate = new Date(System.currentTimeMillis() + jwtProperties.getRefreshExpireMs());

        // 构建 jwtToken
        String refreshToken = Jwts.builder()
                .id(jwtId) // jwt Id    采用UUID
                .subject(sessionId) // 主题，保存用户会话id
                .issuedAt(new Date()) // 签发时间
                .claim(jwtProperties.getTokenTypeClaim(), jwtProperties.getRefreshType()) //表示这是刷新token
                .signWith(refreshTokenSecretKey) // 密码
                .compact();

        // 给会话设置 accessToken的id
        session.setAccessTokenId(jwtId);

        // 将会话保存到redis

        Map<Long, Map<String, List<LoginUserSession>>> map;

        return refreshToken;
    }


    public String generateAccessTokenFromLoginUserSession(LoginUserSession loginUserSession) {
        AuthClient authClient = ClientContextHolder.get();

        return "";
    }


    private static final String REDIS_KEY_PREFIX = "login:session";

    private static String safe(String str) {
        if (str == null) throw new IllegalArgumentException("str must not be null");
        return str.replace(":", "_");
    }

    /**
     * 生成 Redis 保存 session 的 Key
     * 格式：login:session:{userId}:{clientKey}:{sessionId}
     */
    public static String generateSessionRedisKey(Long userId, String clientKey, String sessionId) {
        if (userId == null || clientKey == null || sessionId == null) {
            throw new IllegalArgumentException("userId, clientKey, sessionId must not be null");
        }
        return String.join(":", REDIS_KEY_PREFIX, String.valueOf(userId), safe(clientKey), safe(sessionId));
    }


}