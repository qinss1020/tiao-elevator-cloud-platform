package com.tiaokeji.common.security.filter;

import com.tiaokeji.common.security.core.JwtTokenSessionManager;
import com.tiaokeji.common.security.core.LoginUserSession;
import com.tiaokeji.common.security.util.SecurityUtils;
import jakarta.annotation.Nonnull;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenSessionManager jwtTokenSessionManager;

    /**
     * Same contract as for {@code doFilter}, but guaranteed to be
     * just invoked once per request within a single request thread.
     * See {@link #shouldNotFilterAsyncDispatch()} for details.
     * <p>Provides HttpServletRequest and HttpServletResponse arguments instead of the
     * default ServletRequest and ServletResponse ones.
     *
     * @param request
     * @param response
     * @param filterChain
     */
    @Override
    protected void doFilterInternal(
            @Nonnull HttpServletRequest request,
            @Nonnull HttpServletResponse response,
            @Nonnull FilterChain filterChain
    ) throws ServletException, IOException {

        //JWT 认证逻辑
        LoginUserSession session = jwtTokenSessionManager.getSessionFromAccessToken(request);
        if (ObjectUtils.isNotEmpty(session) && ObjectUtils.isEmpty(SecurityUtils.getAuthentication())) {
            jwtTokenSessionManager.refreshSession(session);
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(session, null, null);
            authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }





        filterChain.doFilter(request, response);
    }
}
