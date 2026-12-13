package com.itxinfei.pay.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

/**
 * 网关安全配置：路由级鉴权，规则与旧 Zuul + ResourceServer 保持一致。
 */
@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
        http.csrf(ServerHttpSecurity.CsrfSpec::disable)
                .cors(Customizer.withDefaults())
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
                .authorizeExchange(exchange -> exchange
                        .pathMatchers("/operation/swagger-ui.html", "/operation/webjars/**", "/operation/druid/**").denyAll()
                        .pathMatchers("/portal/swagger-ui.html", "/portal/webjars/**", "/portal/druid/**").denyAll()
                        .pathMatchers("/api/swagger-ui.html", "/api/webjars/**", "/api/druid/**").denyAll()
                        .pathMatchers("/operation/m/**").hasAuthority("ROLE_OPERATION")
                        .pathMatchers("/merchant/my/**").hasAuthority("ROLE_MERCHANT")
                        .pathMatchers("/portal/m/**").hasAuthority("ROLE_PORTAL")
                        .pathMatchers("/api/**").hasAuthority("ROLE_API")
                        .anyExchange().permitAll())
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> jwt
                        .jwtAuthenticationConverter(reactiveJwtAuthenticationConverter())));
        return http.build();
    }

    private ReactiveJwtAuthenticationConverterAdapter reactiveJwtAuthenticationConverter() {
        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
            List<String> roles = new ArrayList<>();
            List<String> clientAuthorities = jwt.getClaimAsStringList("client_authorities");
            if (clientAuthorities != null) {
                roles.addAll(clientAuthorities);
            }
            List<String> authorities = jwt.getClaimAsStringList("authorities");
            if (authorities != null) {
                roles.addAll(authorities);
            }
            return roles.stream().map((String r) -> (GrantedAuthority) new SimpleGrantedAuthority(r)).toList();
        });
        return new ReactiveJwtAuthenticationConverterAdapter(converter);
    }
}