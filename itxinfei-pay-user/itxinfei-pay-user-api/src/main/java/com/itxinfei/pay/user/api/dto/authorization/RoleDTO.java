package com.itxinfei.pay.user.api.dto.authorization;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 角色信息
 */
@Schema(name = "RoleDTO", description = "角色信息")
@Data
public class RoleDTO implements Serializable {


    @Schema(description = "角色id")
    private Long id;
    /**
     * 角色名称
     */

    @Schema(description = "角色名称")
    private String name;

    /**
     * 角色编码
     */

    @Schema(description = "角色编码")
    private String code;

    /**
     * 角色所属租户
     */

    @Schema(description = "角色所属租户")
    private Long tenantId;

    /**
     *  角色包含权限列表
     */

    @Schema(description = "角色包含权限列表")
    private List<String> privilegeCodes = new ArrayList<>();
}
