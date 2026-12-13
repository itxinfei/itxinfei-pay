package com.itxinfei.pay.gateway.config;

import com.itxinfei.pay.common.util.JwtKeyUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;

/**
 * 资源服务器 JWT 解码配置：与 uaa 使用同一个对称密钥（siging-key，沿用历史配置键名）。
 */
@Configuration
public class JWTConfig {

    @Value("${siging-key:itxinfei-pay-signing-key}")
    private String signingKey;

    @Bean
    public ReactiveJwtDecoder reactiveJwtDecoder() {
        return NimbusReactiveJwtDecoder.withSecretKey(JwtKeyUtil.secretKey(signingKey)).build();
    }
}