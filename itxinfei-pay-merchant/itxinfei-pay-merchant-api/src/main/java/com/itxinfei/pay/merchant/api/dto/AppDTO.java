package com.itxinfei.pay.merchant.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(name = "AppDTO", description="")
public class AppDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String appId;

    @Schema(description = "商店名称")
    private String appName;

    @Schema(description = "所属商户")
    private Long merchantId;

    @Schema(description = "应用公钥(RSAWithSHA256)")
    private String publicKey;

    @Schema(description = "授权回调地址")
    private String notifyUrl;


}
