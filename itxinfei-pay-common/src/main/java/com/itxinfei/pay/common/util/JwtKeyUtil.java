package com.itxinfei.pay.common.util;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * JWT 对称密钥工具：把配置里的任意长度密钥摘要成 256 位，满足 HS256 要求。
 */
public final class JwtKeyUtil {

    private JwtKeyUtil() {
    }

    public static SecretKey secretKey(String rawKey) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] key = digest.digest((rawKey == null ? "" : rawKey).getBytes(StandardCharsets.UTF_8));
            return new SecretKeySpec(key, "HmacSHA256");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("当前 JDK 不支持 SHA-256", e);
        }
    }
}