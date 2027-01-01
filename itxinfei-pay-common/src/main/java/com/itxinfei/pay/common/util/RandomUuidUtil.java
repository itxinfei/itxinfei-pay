package com.itxinfei.pay.common.util;

import java.util.UUID;

/**
 * 随机UUID工具
 * 效果：b5e8863950d649ffa5a372dd0e951416
 * @author itxinfei（心飞为你飞）
 *
 */
public class RandomUuidUtil {

    public static String getUUID(){
        UUID uuid=UUID.randomUUID();
        String str = uuid.toString();
        String uuidStr=str.replace("-", "");
        return uuidStr;
    }

    //public static void main(String[] args) {
    //    System.out.println(getUUID());
    //}
}
