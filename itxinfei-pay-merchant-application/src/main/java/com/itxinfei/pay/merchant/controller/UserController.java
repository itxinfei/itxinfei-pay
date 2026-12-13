package com.itxinfei.pay.merchant.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.itxinfei.pay.user.api.AuthorizationService;
import com.itxinfei.pay.user.api.dto.authorization.RoleDTO;
import org.apache.dubbo.config.annotation.Reference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "商户平台-租户内自管理", description = "商户平台-租户账号角色相关的自管理")
@RestController
public class UserController {

	@Reference
	private AuthorizationService authService;

	@Operation(summary = "查询某租户下角色(不包含权限)")
	@GetMapping("/my/roles/tenants/{tenantId}")
	public List<RoleDTO> queryRole(@PathVariable Long tenantId){
		return authService.queryRole(tenantId);
	}


}


