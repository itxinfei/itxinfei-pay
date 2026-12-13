package com.itxinfei.pay.user.api.dto.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(name = "CreateTenantRequestDTO", description = "创建租户请求信息")
@Data
public class CreateTenantRequestDTO implements Serializable {

    @Schema(description = "租户名称")
    private String name;

    @Schema(description = "租户类型编码")
    private String tenantTypeCode;

    @Schema(description = "初始化套餐编码，用于初始化套餐 ABILITY，若为空则使用该租户类型的初始化套餐")
    private String bundleCode;

    @Schema(description = "租户管理员登录手机号")
    private String mobile;

    @Schema(description = "租户管理员登录密码")
    private String password;

    @Schema(description = "租户管理员登录用户名")
    private String username;


}
