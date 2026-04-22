package com.hb0730.boot.admin.security.config;

import com.hb0730.boot.admin.base.util.PasswordUtil;
import com.hb0730.boot.admin.security.filter.JwtTokenAuthenticationFilter;
import com.hb0730.boot.admin.security.handler.TokenAccessDeniedHandler;
import com.hb0730.boot.admin.security.handler.TokenAuthenticationEntryPoint;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.core.GrantedAuthorityDefaults;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.CorsFilter;

/**
 * Spring Security 配置
 *
 * @author <a href="mailto:huangbing0730@gmail">hb0730</a>
 * @date 2023/1/11
 */
@Configuration
// web 支持
@EnableWebSecurity
// 对注解
//  @PreAuthorize, @PostAuthorize, @PreFilte
@EnableMethodSecurity
@RequiredArgsConstructor
public class WebSecurityConfiguration {
    private final UserDetailsService userDetailsService;
    private final CorsFilter corsFilter;
    private final JwtTokenAuthenticationFilter tokenAuthenticationFilter;
    private final TokenAccessDeniedHandler tokenAccessDeniedHandler;
    private final TokenAuthenticationEntryPoint authenticationEntryPoint;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .exceptionHandling()
                .authenticationEntryPoint(authenticationEntryPoint)
                .accessDeniedHandler(tokenAccessDeniedHandler)
                .and()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .authorizeRequests()
                // ✅ 适用于 Spring Security 5 的 `antMatchers()` 语法
                .antMatchers("/swagger-ui.html").permitAll()
                .antMatchers("/swagger-resources/**").permitAll()
                .antMatchers("/webjars/**").permitAll()
                .antMatchers("/*/api-docs/**").permitAll()
                .antMatchers("/*.html", "/*/*.html", "/*/*.css", "/*/*.js", "/webSocket/**").permitAll()
                .antMatchers("/api/auth/**", "/auth/**", "/favicon.ico").permitAll()
                .antMatchers("/avatar/**", "/file/**").permitAll()
                .antMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                .anyRequest().authenticated()
                .and()
                .addFilterBefore(corsFilter, CorsFilter.class)
                .addFilterBefore(tokenAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
//    @Bean
//    public AuthenticationManager authenticationManager(ObjectPostProcessor<Object> builder) throws Exception {
//        return new AuthenticationManagerBuilder(builder)
//            .authenticationProvider(new CaptchaAuthenticationProvider(captchaUserDetailsService, captchaService))
//            .authenticationProvider(new OpenIdAuthenticationProvider(openIdDetailsService))
//            .build();
//    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationManagerBuilder builder) throws Exception {
//        return builder
//            .userDetailsService(userDetailsService)
//            .passwordEncoder(passwordEncoder())
//            .and()
//            .build();
//    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordUtil.defaultPasswordEncoder();
    }

    /**
     * 移除{@code  ROLE_}前缀,
     * 方便使用{@link  com.hb0730.boot.admin.security.expression.PermissionService#hashPermission(String)}或者Spring
     * Security自己的方法
     *
     * @return .
//     * @see org.springframework.security.config.annotation.method.configuration.PrePostMethodSecurityConfiguration
     */
    @Bean
    public GrantedAuthorityDefaults grantedAuthorityDefaults() {
        return new GrantedAuthorityDefaults("");
    }
}
