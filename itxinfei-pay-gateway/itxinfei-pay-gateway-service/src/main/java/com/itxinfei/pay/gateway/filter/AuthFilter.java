package com.itxinfei.pay.gateway.filter;

import com.alibaba.fastjson2.JSON;
import com.itxinfei.pay.common.util.EncryptUtil;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

/**
 * 把已认证的令牌声明透传给下游服务（请求头 jsonToken，Base64 编码的 JSON）。
 */
@Component
public class AuthFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        return exchange.getPrincipal()
                .ofType(JwtAuthenticationToken.class)
                .flatMap(authentication -> {
                    Map<String, Object> claims = new HashMap<>(authentication.getToken().getClaims());
                    claims.put("user_name", authentication.getName());
                    String jsonToken = EncryptUtil.encodeUTF8StringBase64(JSON.toJSONString(claims));
                    ServerHttpRequest request = exchange.getRequest().mutate()
                            .header("jsonToken", jsonToken)
                            .build();
                    return chain.filter(exchange.mutate().request(request).build());
                })
                .switchIfEmpty(Mono.defer(() -> chain.filter(exchange)));
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE + 10;
    }
}