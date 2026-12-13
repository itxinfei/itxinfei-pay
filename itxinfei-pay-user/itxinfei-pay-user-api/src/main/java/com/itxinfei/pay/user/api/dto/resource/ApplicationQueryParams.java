package com.itxinfei.pay.user.api.dto.resource;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


@Data
@Schema(name = "ApplicationQueryParams", description = "应用查询参数")
public class ApplicationQueryParams {
	
	@Schema(description = "应用名称(模糊匹配)")
	private String name;

}
