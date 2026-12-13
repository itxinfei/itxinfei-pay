package com.itxinfei.pay.user.api.dto.authorization;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(name = "PrivilegeGroupDTO", description = "权限组信息")
public class PrivilegeGroupDTO implements Serializable {

	@Schema(description = "权限组id")
	private Long id;

	@Schema(description = "权限组父id")
	private Long parentId;

	@Schema(description = "权限组名称")
	private String name;

	@Schema(description = "排序")
	private Integer sort;
	

}
