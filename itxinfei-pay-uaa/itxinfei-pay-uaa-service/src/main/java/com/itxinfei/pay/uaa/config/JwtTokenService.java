package com.itxinfei.pay.uaa.config;

import com.itxinfei.pay.common.util.JwtKeyUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

/**
 * 令牌签发与解析：HS256 对称签名，密钥与网关共用 siging-key。
 */
@Component
public class JwtTokenService {

    @Value("${siging-key:itxinfei-pay-signing-key}")
    private String signingKey;

    public Token create(Map<String, Object> claims, long ttlSeconds) {
        Date now = new Date();
        String id = UUID.randomUUID().toString().replace("-", "");
        String value = Jwts.builder()
                .claims(claims)
                .id(id)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + ttlSeconds * 1000L))
                .signWith(key(), Jwts.SIG.HS256)
                .compact();
        return new Token(value, id);
    }

    public Claims parse(String token) {
        return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload();
    }

    private SecretKey key() {
        return JwtKeyUtil.secretKey(signingKey);
    }

    public record Token(String value, String id) {
    }
}