package com.itxinfei.pay.merchant.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 用于接收前端提交的数据
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 **/
@Schema(name = "MerchantRegisterVO", description = "商户注册信息")
@Data
public class MerchantRegisterVO implements Serializable {

    @Schema(description = "商户手机号")
    private String mobile;

    @Schema(description = "商户用户名")
    private String username;

    @Schema(description = "商户密码")
    private String password;

    @Schema(description = "验证码的key")
    private String verifiykey;

    @Schema(description = "验证码")
    private String verifiyCode;

}
