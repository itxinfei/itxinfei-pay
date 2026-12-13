package com.itxinfei.pay.user.api.dto.authorization;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;


@Schema(name = "PrivilegeDTO", description = "权限信息")
@Data
public class PrivilegeDTO implements Serializable {


    @Schema(description = "权限id")
    private Long id;

    @Schema(description = "权限名称")
    private String name;

    @Schema(description = "权限编码")
    private String code;

    @Schema(description = "所属权限组id")
    private Long privilegeGroupId;

}