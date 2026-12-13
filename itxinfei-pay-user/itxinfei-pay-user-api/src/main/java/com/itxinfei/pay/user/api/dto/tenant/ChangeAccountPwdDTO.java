package com.itxinfei.pay.user.api.dto.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(name = "ChangeAccountPwdDTO", description = "重置账号密码")
public class ChangeAccountPwdDTO implements Serializable {

    @Schema(description = "账号Id")
    private Long accountId;

    @Schema(description = "账号名")
    private String userName;


    @Schema(description = "密码")
    private String password;

}
