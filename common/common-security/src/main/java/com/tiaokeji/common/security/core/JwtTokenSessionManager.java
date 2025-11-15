package com.tiaokeji.common.security.core;

import cn.hutool.core.lang.UUID;
import com.tiaokeji.common.security.config.properties.SecurityProperties;
import com.tiaokeji.common.security.context.ClientContextHolder;
import com.tiaokeji.common.security.domain.AuthClient;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static com.tiaokeji.common.security.config.properties.SecurityProperties.*;

@Component
@Slf4j
public class JwtTokenSessionManager {

    private final JWTProperties jwtProperties;

    private final SecretKey accessTokenSecretKey;
    private final SecretKey refreshTokenSecretKey;
    private final Boolean refreshTokenEnabled;
    private final Long accessTokenValidityMs;
    private final Long refreshTokenValidityMs;
    private final ValueOperations<String, LoginUserSession> sessionOps;
    private final HashOperations<String, String, LoginUserSession> hashOps;


    public JwtTokenSessionManager(
            SecurityProperties securityProperties,
            RedisTemplate<String, LoginUserSession> redisTemplate
    ) {
        this.jwtProperties = securityProperties.getJwt();
        sessionOps = redisTemplate.opsForValue();
        hashOps = redisTemplate.opsForHash();
        accessTokenSecretKey = Keys.hmacShaKeyFor(securityProperties.getJwt().getAccessTokenSecret().getBytes(StandardCharsets.UTF_8));
        refreshTokenSecretKey = Keys.hmacShaKeyFor(securityProperties.getJwt().getRefreshTokenSecret().getBytes(StandardCharsets.UTF_8));
        refreshTokenEnabled = securityProperties.getJwt().getEnableRefreshToken();
        accessTokenValidityMs = securityProperties.getJwt().getAccessExpireMs();
        refreshTokenValidityMs = securityProperties.getJwt().getRefreshExpireMs();
    }

    /**
     * 保存登录用户会话到 Redis
     * 用于登录成功后保存会话信息，会将JwtToken和sessionId写入到session中
     *
     * @param session 会话信息
     * @return 保存后的会话信息
     */
    public LoginUserSession loginSession(LoginUserSession session) {
        session.setLoginClient(ClientContextHolder.get());
        return session
                .setSessionId(generateId()) // 生成唯一的 sessionId
                .apply(this::generateLoginTokens) // 生成 JWT 令牌
                .apply(this::persistSession); // 持久化会话信息到 Redis
    }


    public LoginUserSession getSessionFromAccessToken(HttpServletRequest request) {
        // 获取请求中的 AccessToken
        String accessToken = getAccessTokenFromRequest(request);
        if (accessToken == null) {
            return null;
        }
        // 解析 AccessToken 获取 sessionId
        Jws<Claims> accessTokenClaims;
        try {
            accessTokenClaims = Jwts.parser()
                    .verifyWith(accessTokenSecretKey)
                    .build()
                    .parseSignedClaims(accessToken);
        } catch (JwtException e) {
            return null;
        }
        String sessionId = accessTokenClaims.getPayload().getSubject();
        Long userId = Long.valueOf(accessTokenClaims.getPayload().get("userId", String.class));
        String clientKey = accessTokenClaims.getPayload().get("clientKey", String.class);
        // 从 Redis 中获取会话信息
        String redisKey = generateSessionRedisKey(userId, clientKey, sessionId);
        return sessionOps.get(redisKey);
    }


//    /**
//     * 滑动刷新会话有效时间
//     * @param request HTTP请求
//     * @return 刷新后的会话信息
//     */
//    public LoginUserSession refreshSlidingSession(HttpServletRequest request) {
//        // 获取请求中的 AccessToken
//        String accessToken = getAccessTokenFromRequest(request);
//        if (accessToken == null) {
//            return null;
//        }
//        // 解析 AccessToken 获取 sessionId
//        Jws<Claims> accessTokenClaims;
//        try {
//            accessTokenClaims = Jwts.parser()
//                    .verifyWith(accessTokenSecretKey)
//                    .build()
//                    .parseSignedClaims(accessToken);
//        } catch (JwtException e) {
//            log.warn("Failed to parse access token: {}", e.getMessage());
//            return null;
//        }
//        String sessionId = accessTokenClaims.getPayload().getSubject();
//        Long userId = Long.valueOf(accessTokenClaims.getPayload().get("userId", String.class));
//        String clientKey = accessTokenClaims.getPayload().get("clientKey", String.class);
//        // 从 Redis 中获取会话信息
//        String redisKey = generateSessionRedisKey(userId, clientKey, sessionId);
//        LoginUserSession session = sessionOps.get(redisKey);
//        if (session != null) {
//            // 刷新会话过期时间
//            persistSession(session);
//        }
//        return session;
//    }

    /**
     * 持久化会话信息到 Redis
     *
     * @param session 会话信息
     * @return 持久化后的会话信息
     */
    private LoginUserSession persistSession(LoginUserSession session) {
        long accessTokenValidityMs = this.accessTokenValidityMs;
        long refreshTokenValidityMs = this.refreshTokenValidityMs;
        if (session.getLoginClient() != null) {
            // 根据客户端配置覆盖默认的token过期时间设置
            accessTokenValidityMs = session.getLoginClient().getAccessTokenExpireMs();
            refreshTokenValidityMs = session.getLoginClient().getRefreshTokenExpireMs();
        }
        // 生成 Redis Key
        String clientKey = session.getLoginClient() != null ? session.getLoginClient().getClientKey() : "default";
        String redisKey = generateSessionRedisKey(session.getUserId(), clientKey, session.getSessionId());
        // 计算过期时间
        long expireTime = refreshTokenEnabled ? refreshTokenValidityMs : accessTokenValidityMs;
        session.setSessionExpireTimestamp(System.currentTimeMillis() + expireTime);
        // 保存到 Redis
        sessionOps.set(redisKey, session, expireTime, TimeUnit.MILLISECONDS);
        return session;
    }


    /**
     * 生成登录令牌和刷新令牌
     *
     * @param session 生成令牌的会话信息
     */
    private synchronized LoginUserSession generateLoginTokens(LoginUserSession session) {
        // 准备token配置参数
        boolean refreshTokenEnabled = this.refreshTokenEnabled;
        SecretKey accessTokenSecretKey = this.accessTokenSecretKey;
        SecretKey refreshTokenSecretKey = this.refreshTokenSecretKey;
        AuthClient loginClient = session.getLoginClient();
        if (loginClient != null) {
            // 根据客户端配置覆盖默认的token设置
            refreshTokenEnabled = loginClient.getEnableRefreshToken();
            accessTokenSecretKey = Keys.hmacShaKeyFor(loginClient.getAccessTokenSecret().getBytes(StandardCharsets.UTF_8));
            refreshTokenSecretKey = Keys.hmacShaKeyFor(loginClient.getRefreshTokenSecret().getBytes(StandardCharsets.UTF_8));
        }

        // 生成 AccessToken
        var accessTokenId = generateId();
        String accessToken = Jwts.builder()
                .id(accessTokenId) // JWT ID
                .subject(session.getSessionId()) // 主题：sessionId
                .claim("userId", String.valueOf(session.getUserId())) // 用户ID
                .claim("clientKey", session.getLoginClient() != null ? session.getLoginClient().getClientKey() : "default") // 客户端标识
                .claim(jwtProperties.getTokenTypeClaim(), jwtProperties.getAccessType()) // 令牌类型：access
                .issuedAt(new Date()) // 签发时间
                .signWith(accessTokenSecretKey)
                .compact();
        session.setAccessTokenId(accessTokenId);
        session.setAccessToken(accessToken);

        if (!refreshTokenEnabled) {
            return session;
        }
        // 生成 RefreshToken
        var refreshTokenId = generateId();
        String refreshToken = Jwts.builder()
                .id(refreshTokenId)
                .subject(session.getSessionId())
                .claim(jwtProperties.getTokenTypeClaim(), jwtProperties.getRefreshType())
                .issuedAt(new Date())
                .signWith(refreshTokenSecretKey)
                .compact();
        session.setRefreshTokenId(refreshTokenId);
        session.setRefreshToken(refreshToken);
        return session;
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
    private static String generateSessionRedisKey(Long userId, String clientKey, String sessionId) {
        if (userId == null || clientKey == null || sessionId == null) {
            throw new IllegalArgumentException("userId, clientKey, sessionId must not be null");
        }
        return String.join(":", REDIS_KEY_PREFIX, String.valueOf(userId), safe(clientKey), safe(sessionId));
    }

    private String generateId() {
        return UUID.fastUUID().toString()
                .replaceAll("-", "")
                .toLowerCase();
    }


    /**
     * 获取请求中的访问令牌。
     * 获取请求头中的认证头信息，并按照访问令牌前缀提取访问令牌字符串。
     *
     * @param request HTTP请求
     * @return 访问令牌字符串
     */
    private String getAccessTokenFromRequest(HttpServletRequest request) {
        String authHeader = request.getHeader(jwtProperties.getHeader());
        if (authHeader != null && authHeader.startsWith(jwtProperties.getAccessTokenPrefix())) {
            return authHeader.substring(jwtProperties.getAccessTokenPrefix().length()).trim();
        }
        return null;
    }


    /**
     * 获取请求中的刷新令牌。
     * 获取请求头中的认证头信息，并按照刷新令牌前缀提取刷新令牌字符串。
     *
     * @param request HTTP请求
     * @return 刷新令牌字符串
     */
    private String getRefreshTokenFromRequest(HttpServletRequest request) {
        String refreshHeader = request.getHeader(jwtProperties.getHeader());
        if (refreshHeader != null && refreshHeader.startsWith(jwtProperties.getRefreshTokenPrefix())) {
            return refreshHeader.substring(jwtProperties.getRefreshTokenPrefix().length()).trim();
        }
        return null;
    }

    /**
     * 用于单token刷新会话有效时间
     * @param session 会话信息
     */
    public void refreshSession(LoginUserSession session) {
        boolean refreshTokenEnabled = this.refreshTokenEnabled;
        long accessTokenValidityMs = this.accessTokenValidityMs;
        if (session.getLoginClient() != null) {
            // 根据客户端配置覆盖默认的token过期时间设置
            refreshTokenEnabled = session.getLoginClient().getEnableRefreshToken();
            accessTokenValidityMs = session.getLoginClient().getAccessTokenExpireMs();
        }
        // 启用刷新令牌则不进行滑动刷新
        if (refreshTokenEnabled) {
            return;
        }

        // 计算过期时间
        Long sessionExpireTimestamp = session.getSessionExpireTimestamp();
        long now = System.currentTimeMillis();
        // 计算剩余时间
        long remainingTime = sessionExpireTimestamp - now;
        // 如果剩余时间小于总过期时间的一半，则刷新会话过期时间
        if (remainingTime < accessTokenValidityMs / 2) {
            session.setSessionExpireTimestamp(now + accessTokenValidityMs);
        }

        persistSession(session);
    }
}