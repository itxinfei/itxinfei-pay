package com.itxinfei.pay.user.api.dto.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(name = "AccountDTO", description = "账号信息")
@Data
public class AccountRoleDTO implements Serializable {

	@Schema(description = "账号名称")
	private String username;
	@Schema(description = "角色编码")
	private String roleCode;
	@Schema(description = "租户id")
	private Long tenantId;
}
