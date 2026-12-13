package com.itxinfei.pay.user.api.dto.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(name = "AbilityDTO", description = "套餐包含功能描述,JSON格式的角色与权限")
@Data
public class AbilityDTO implements Serializable {

    @Schema(description = "角色名称")
    private String roleName;

    @Schema(description = "角色编码")
    private String roleCode;

    @Schema(description = "权限（数组）")
    private String[] privileges;

}
