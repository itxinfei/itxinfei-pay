package com.itxinfei.pay.user.api.dto.resource;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * 系统资源
 */
@Schema(name = "ResourceDTO", description = "应用资源")
@Data
public class ResourceDTO  implements Serializable {

	@Schema(description = "应用编码")
	String applicationCode;


	@Schema(description = "应用名称")
	String applicationName;

	@Schema(description = "应用包含资源，按资源类型分包括菜单等资源信息 如  menu:JSONObject")
	Map<String,Object> appRes = new HashMap<>(); //按资源类型分包括菜单等资源信息 如  menu:JSONObject

    
}
