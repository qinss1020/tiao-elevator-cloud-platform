package com.tiaokeji.common.security.config;


import com.tiaokeji.common.security.config.properties.SecurityProperties;
import com.tiaokeji.common.security.filter.JwtAuthenticationFilter;
import com.tiaokeji.common.security.hander.JsonAccessDeniedHandler;
import com.tiaokeji.common.security.hander.JsonAuthenticationEntryPoint;
import com.tiaokeji.common.security.service.AuthClientServiceAdapter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Slf4j
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(SecurityProperties.class)
public class SecurityConfig {

    private final SecurityProperties securityProperties;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final JsonAccessDeniedHandler accessDeniedHandler;
    private final JsonAuthenticationEntryPoint authenticationEntryPoint;


    @Bean
    @ConditionalOnMissingBean(AuthClientServiceAdapter.class)
    public AuthClientServiceAdapter defaultNullAuthClientServiceAdapter() {
        log.warn("========================================================");
        log.warn("==    未实现AuthClientServiceAdapter接口获取客户端配置    ==");
        log.warn("========================================================");
        return clientKey -> null;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    /**
     * 由于 Spring Security 创建 AuthenticationManager 对象时，没声明 @Bean 注解，导致无法被注入
     * 通过覆写父类的该方法，添加 @Bean 注解，解决该问题
     */
    @Bean
    public AuthenticationManager authenticationManagerBean(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        commonSetup(http);
        permitAll(http);
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        // 异常处理
        http.exceptionHandling(ex -> ex
                .authenticationEntryPoint(authenticationEntryPoint)
                .accessDeniedHandler(accessDeniedHandler)
        );
        return http.build();
    }


    private void commonSetup(HttpSecurity http) throws Exception {
        http
                .formLogin(AbstractHttpConfigurer::disable) // 禁用表单登录
                .anonymous(AbstractHttpConfigurer::disable) // 禁用匿名用户
                .httpBasic(AbstractHttpConfigurer::disable) // 禁用httpBasic认证
                .csrf(AbstractHttpConfigurer::disable) // 禁用CSRF保护
                .sessionManagement(AbstractHttpConfigurer::disable) // 禁用session管理
                .logout(AbstractHttpConfigurer::disable) // 禁用登出功能
                .requestCache(AbstractHttpConfigurer::disable) // 禁用请求缓存
        ;
    }

    private void permitAll(HttpSecurity http) throws Exception {
        http                // 注解标记允许匿名访问的url
                .authorizeHttpRequests((requests) -> {
                    securityProperties.getPermitUrls().forEach(url -> requests.requestMatchers(url).permitAll());
                    // 对于登录login 注册register 验证码captchaImage 允许匿名访问
                    requests
                            .requestMatchers("/auth/login", "/auth/register", "/auth/captchaImage", "/error").permitAll()
                            // 静态资源，可匿名访问
                            .requestMatchers(HttpMethod.GET, "/", "/*.html", "/**.html", "/**.css", "/**.js", "/profile/**").permitAll()
                            .requestMatchers("/swagger-ui.html", "/v3/api-docs/**", "/swagger-ui/**", "/druid/**").permitAll()
                            // 除上面外的所有请求全部需要鉴权认证
                            .anyRequest().authenticated();
                });
    }

}

/*
Will secure any request with filters:

DisableEncodeUrlFilter,
WebAsyncManagerIntegrationFilter,
SecurityContextHolderFilter,
HeaderWriterFilter,
CsrfFilter,
LogoutFilter,
UsernamePasswordAuthenticationFilter,
DefaultResourcesFilter,
DefaultLoginPageGeneratingFilter,
DefaultLogoutPageGeneratingFilter,
BasicAuthenticationFilter,
RequestCacheAwareFilter,
SecurityContextHolderAwareRequestFilter,
AnonymousAuthenticationFilter,
ExceptionTranslationFilter,
AuthorizationFilter


Will secure any request with filters:

WebAsyncManagerIntegrationFilter,
SecurityContextHolderFilter,
HeaderWriterFilter,
SecurityContextHolderAwareRequestFilter,
ExceptionTranslationFilter,
AuthorizationFilter
 */