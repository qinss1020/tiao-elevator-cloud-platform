package com.tiaokeji.common.security.filter;

import com.tiaokeji.common.security.config.properties.SecurityProperties;
import com.tiaokeji.common.security.context.ClientContextHolder;
import com.tiaokeji.common.security.domain.AuthClient;
import com.tiaokeji.common.security.service.AuthClientServiceAdapter;
import jakarta.annotation.Nonnull;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import static com.tiaokeji.common.security.config.properties.SecurityProperties.ClientSecurityProperties;

@Component
public class ClientValidationFilter extends OncePerRequestFilter {

    private final AuthClientServiceAdapter authClientService;
    private final ClientSecurityProperties clientProperties;

    public ClientValidationFilter(AuthClientServiceAdapter authClientService, SecurityProperties securityProperties) {
        this.authClientService = authClientService;
        this.clientProperties = securityProperties.getClientAuth();
    }

    @Override
    protected void doFilterInternal(@Nonnull HttpServletRequest request,
                                    @Nonnull HttpServletResponse response,
                                    @Nonnull FilterChain filterChain)
            throws ServletException, IOException {

        if (clientProperties.isEnabled()) {
            String clientKey = request.getHeader(clientProperties.getHeader());
            if (clientKey == null || clientKey.isBlank()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, clientProperties.getHeader());
                return;
            }

            try {
                AuthClient client = authClientService.loadClientByKey(clientKey);
                ClientContextHolder.set(client); // 存入 ThreadLocal
                filterChain.doFilter(request, response);
            } finally {
                ClientContextHolder.clear();
            }
        }
        filterChain.doFilter(request, response);
    }
}
