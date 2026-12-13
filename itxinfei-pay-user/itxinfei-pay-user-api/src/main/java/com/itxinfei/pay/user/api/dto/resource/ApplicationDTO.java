package com.itxinfei.pay.user.api.dto.resource;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(name = "ApplicationDTO", description = "应用信息")
public class ApplicationDTO implements Serializable {


	@Schema(description = "id")
	private Long id;

	@Schema(description = "应用名称")
    private String name;

	@Schema(description = "应用编码,跨租户唯一")
    private String code;

	@Schema(description = "应用所属租户")
	private Long tenantId;

}
