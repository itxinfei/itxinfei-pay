package com.itxinfei.pay.user.api.dto.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(name = "LoginRequestDTO", description = "登录请求信息")
@Data
public class LoginRequestDTO implements Serializable {

    /**
     * 认证主体:如用户名，手机号等
     */
    @Schema(description = "认证主体:如用户名，手机号等")
    private String principal;

    /**
     * 凭证:如密码，短信认证码等
     */
    @Schema(description = "凭证:如密码，短信认证码等")
    private String certificate;


    /**
     * 认证类型：短信快捷认证 type_message、用户名密码认证 type_user、二维码认证等
     */
    @Schema(description = "认证类型：短信快捷认证、用户名密码认证、二维码认证等")
    private String authenticationType;

    /**
     * 短信认证时需要传key到短信微服务校验，格式：sms:3d21042d054548b08477142bbca95cfa
     */
    @Schema(description = "短信认证时需要传key")
    private String smsKey;

}
