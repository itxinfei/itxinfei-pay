package com.itxinfei.pay.user.api.dto.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(name = "AccountRoleQueryDTO", description = "管理员信息")
@Data
public class AccountRoleQueryDTO implements Serializable {

    @Schema(description = "id")
    private Long id;
    @Schema(description = "账号名称")
    private String username;
    @Schema(description = "角色名称")
    private String roleName;
    @Schema(description = "租户id")
    private Long tenantId;
}
