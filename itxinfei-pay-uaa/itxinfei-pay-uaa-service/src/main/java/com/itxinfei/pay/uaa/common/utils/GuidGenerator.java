package com.itxinfei.pay.uaa.common.utils;

import java.security.SecureRandom;
import java.util.UUID;

public abstract class GuidGenerator {

    private static final char[] CHARS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();

    private static final SecureRandom RANDOM = new SecureRandom();

    /**
     * private constructor
     */
    private GuidGenerator() {
    }

    public static String generate() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }

    /**
     * 生成指定长度的随机字符串（客户端密钥用）
     */
    public static String generateClientSecret() {
        StringBuilder builder = new StringBuilder(32);
        for (int i = 0; i < 32; i++) {
            builder.append(CHARS[RANDOM.nextInt(CHARS.length)]);
        }
        return builder.toString();
    }

}