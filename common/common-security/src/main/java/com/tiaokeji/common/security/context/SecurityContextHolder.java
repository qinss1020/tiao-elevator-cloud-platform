package com.tiaokeji.common.security.context;


import com.tiaokeji.common.security.domain.AuthClient;
import org.springframework.security.core.context.SecurityContext;

public class SecurityContextHolder {


    private static final ThreadLocal<AuthClient> CLIENT_CONTEXT = new ThreadLocal<>();

    private static final ThreadLocal<SecurityContext> SECURITY_CONTEXT = new ThreadLocal<>();



}
