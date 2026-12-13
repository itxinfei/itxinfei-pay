package com.itxinfei.pay.uaa.config;

import com.itxinfei.pay.uaa.integration.IntegrationUserDetailsAuthenticationHandler;
import com.itxinfei.pay.uaa.integration.IntegrationUserDetailsAuthenticationProvider;
import com.itxinfei.pay.user.api.TenantService;
import org.apache.dubbo.config.annotation.Reference;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security配置
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Reference
    private TenantService tenantService;

    @Bean
    public IntegrationUserDetailsAuthenticationHandler integrationUserDetailsAuthenticationHandler() {
        IntegrationUserDetailsAuthenticationHandler authenticationHandler = new IntegrationUserDetailsAuthenticationHandler();
        authenticationHandler.setTenantService(tenantService);
        return authenticationHandler;
    }

    @Bean
    public IntegrationUserDetailsAuthenticationProvider integrationUserDetailsAuthenticationProvider() {
        return new IntegrationUserDetailsAuthenticationProvider(integrationUserDetailsAuthenticationHandler());
    }

    @Bean
    public AuthenticationManager authenticationManager() {
        return new ProviderManager(integrationUserDetailsAuthenticationProvider());
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(registry -> registry
                        .requestMatchers("/public/**", "/webjars/**", "/v3/api-docs/**", "/swagger-ui/**",
                                "/login*", "/logout*", "/druid/**", "/oauth/**", "/error").permitAll()
                        .anyRequest().authenticated());
        return http.build();
    }
}