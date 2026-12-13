package com.itxinfei.pay.user.api.dto.menu;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(name = "MenuQueryDTO", description = "菜单查询参数")
public class MenuQueryDTO implements Serializable {

	@Schema(description = "所属应用")
    private String applicationCode;
	
	@Schema(description = "菜单标题")
    private String title;
	
	@Schema(description = "状态")
    private Integer status;
	

}
