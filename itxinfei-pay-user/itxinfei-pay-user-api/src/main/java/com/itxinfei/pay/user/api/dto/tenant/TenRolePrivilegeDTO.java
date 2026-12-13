package com.itxinfei.pay.user.api.dto.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(name = "TenRolePrivilegeDTO", description = "租户角色权限信息")
@Data
public class TenRolePrivilegeDTO implements Serializable {

    @Schema(description = "租户id")
    private Long tenantId;

    @Schema(description = "角色编码")
    private String roleCode;

    @Schema(description = "权限编码")
    private String privilegeCode;
}
