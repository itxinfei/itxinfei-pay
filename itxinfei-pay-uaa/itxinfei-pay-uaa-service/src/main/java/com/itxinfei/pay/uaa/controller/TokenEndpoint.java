package com.itxinfei.pay.uaa.controller;

import com.itxinfei.pay.uaa.config.JwtTokenService;
import com.itxinfei.pay.uaa.domain.OauthClientDetails;
import com.itxinfei.pay.uaa.domain.UnifiedUserDetails;
import com.itxinfei.pay.uaa.repository.OauthRepository;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 令牌端点：密码模式、客户端模式、刷新令牌模式，接口路径与旧 OAuth2 保持一致。
 */
@RestController
public class TokenEndpoint {

    private static final long DEFAULT_ACCESS_TOKEN_VALIDITY = 7200L;
    private static final long DEFAULT_REFRESH_TOKEN_VALIDITY = 259200L;

    @Autowired
    private JwtTokenService jwtTokenService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private OauthRepository oauthRepository;

    @PostMapping(value = "/oauth/token", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<Map<String, Object>> token(@RequestParam MultiValueMap<String, String> form,
                                                     @RequestHeader(value = "Authorization", required = false) String authorization) {
        String grantType = value(form, "grant_type");
        String clientId = value(form, "client_id");
        String clientSecret = value(form, "client_secret");

        if ((clientId == null || clientId.isBlank()) && authorization != null && authorization.startsWith("Basic ")) {
            String decoded = new String(Base64.getDecoder().decode(authorization.substring(6)), StandardCharsets.UTF_8);
            int index = decoded.indexOf(':');
            if (index > 0) {
                clientId = decoded.substring(0, index);
                clientSecret = decoded.substring(index + 1);
            }
        }

        OauthClientDetails client = clientId == null ? null : oauthRepository.findOauthClientDetails(clientId);
        if (client == null || !Objects.equals(client.clientSecret(), clientSecret == null ? "" : clientSecret)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error("invalid_client", "客户端校验失败"));
        }
        if (grantType == null || grantType.isBlank()) {
            return ResponseEntity.badRequest().body(error("invalid_request", "grant_type 不能为空"));
        }

        Map<String, Object> userClaims = new LinkedHashMap<>();
        switch (grantType) {
            case "password" -> {
                ResponseEntity<Map<String, Object>> failure = passwordGrant(form, userClaims);
                if (failure != null) {
                    return failure;
                }
            }
            case "refresh_token" -> {
                ResponseEntity<Map<String, Object>> failure = refreshTokenGrant(form, userClaims);
                if (failure != null) {
                    return failure;
                }
            }
            case "client_credentials" -> {
                // 客户端模式没有用户身份
            }
            default -> {
                return ResponseEntity.badRequest().body(error("unsupported_grant_type", "不支持的授权类型：" + grantType));
            }
        }

        String scope = value(form, "scope");
        if (scope == null || scope.isBlank()) {
            scope = client.scope();
        }

        Map<String, Object> claims = new LinkedHashMap<>(userClaims);
        claims.put("client_id", client.clientId());
        claims.put("scope", scope);
        claims.put("client_authorities", split(client.authorities()));
        claims.put("grant_type", grantType);

        long accessValidity = client.accessTokenValidity() == null
                ? DEFAULT_ACCESS_TOKEN_VALIDITY : client.accessTokenValidity();
        long refreshValidity = client.refreshTokenValidity() == null
                ? DEFAULT_REFRESH_TOKEN_VALIDITY : client.refreshTokenValidity();

        JwtTokenService.Token accessToken = jwtTokenService.create(claims, accessValidity);

        Map<String, Object> refreshClaims = new LinkedHashMap<>(userClaims);
        refreshClaims.put("client_id", client.clientId());
        refreshClaims.put("scope", scope);
        refreshClaims.put("grant_type", "refresh_token");
        JwtTokenService.Token refreshToken = jwtTokenService.create(refreshClaims, refreshValidity);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("access_token", accessToken.value());
        body.put("token_type", "Bearer");
        body.put("refresh_token", refreshToken.value());
        body.put("expires_in", accessValidity);
        body.put("scope", scope);
        body.put("jti", accessToken.id());
        return ResponseEntity.ok(body);
    }

    private ResponseEntity<Map<String, Object>> passwordGrant(MultiValueMap<String, String> form, Map<String, Object> userClaims) {
        String username = value(form, "username");
        String password = value(form, "password");
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password));
            if (!(authentication.getPrincipal() instanceof UnifiedUserDetails user)) {
                return ResponseEntity.badRequest().body(error("invalid_grant", "用户信息不完整"));
            }
            userClaims.put("user_name", user.getUsername());
            userClaims.put("authorities", user.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority).toList());
            putIfNotNull(userClaims, "mobile", user.getMobile());
            putIfNotNull(userClaims, "payload", user.getPayload());
            putIfNotNull(userClaims, "tenant", user.getTenant());
            return null;
        } catch (AuthenticationException e) {
            return ResponseEntity.badRequest().body(error("invalid_grant", e.getMessage()));
        }
    }

    private ResponseEntity<Map<String, Object>> refreshTokenGrant(MultiValueMap<String, String> form, Map<String, Object> userClaims) {
        String refreshToken = value(form, "refresh_token");
        if (refreshToken == null || refreshToken.isBlank()) {
            return ResponseEntity.badRequest().body(error("invalid_request", "refresh_token 不能为空"));
        }
        try {
            Claims claims = jwtTokenService.parse(refreshToken);
            if (!"refresh_token".equals(claims.get("grant_type", String.class))) {
                return ResponseEntity.badRequest().body(error("invalid_grant", "刷新令牌无效"));
            }
            putIfNotNull(userClaims, "user_name", claims.get("user_name"));
            putIfNotNull(userClaims, "authorities", claims.get("authorities"));
            putIfNotNull(userClaims, "mobile", claims.get("mobile"));
            putIfNotNull(userClaims, "payload", claims.get("payload"));
            putIfNotNull(userClaims, "tenant", claims.get("tenant"));
            return null;
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(error("invalid_grant", "刷新令牌已失效"));
        }
    }

    private static void putIfNotNull(Map<String, Object> target, String key, Object value) {
        if (value != null) {
            target.put(key, value);
        }
    }

    private static List<String> split(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        return Arrays.stream(text.split(",")).map(String::trim).filter(s -> !s.isEmpty()).toList();
    }

    private static String value(MultiValueMap<String, String> form, String key) {
        return form.getFirst(key);
    }

    private static Map<String, Object> error(String code, String description) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", code);
        body.put("error_description", description);
        return body;
    }
}