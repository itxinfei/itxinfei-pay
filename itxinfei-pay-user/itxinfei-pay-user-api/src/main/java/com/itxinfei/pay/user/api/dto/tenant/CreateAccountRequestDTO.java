package com.itxinfei.pay.user.api.dto.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(name = "CreateAccountRequestDTO", description = "创建账号请求")
@Data
public class CreateAccountRequestDTO implements Serializable {

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "密码")
    private String password;


}
