package com.itxinfei.pay.user.api.dto.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import com.itxinfei.pay.user.api.dto.authorization.AuthorizationInfoDTO;
import com.itxinfei.pay.user.api.dto.resource.ResourceDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Schema(name = "LoginInfoDTO", description = "登录响应信息")
@Data
public class LoginInfoDTO implements Serializable {

    @Schema(description = "账号id")
    private Long id;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "账号所属多个租户")
    private List<TenantDTO> tenants;

    @Schema(description = "账号所属多个租户下的权限")
    private Map<Long, AuthorizationInfoDTO> tenantAuthorizationInfoMap  = new HashMap<>();

    @Schema(description = "账号所属多个租户下，不同应用的资源，如：{租户A:[{应用1权限信息},{应用2权限信息}],租户B:[{},{}...]}")
    Map<Long, List<ResourceDTO>> resources = new HashMap<>();


}
