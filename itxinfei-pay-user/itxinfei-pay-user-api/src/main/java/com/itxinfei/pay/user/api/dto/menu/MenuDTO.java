package com.itxinfei.pay.user.api.dto.menu;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(name = "MenuDTO", description = "菜单信息")
public class MenuDTO implements Serializable {

	@Schema(description = "菜单id")
	private Long id;

	@Schema(description = "菜单父级id")
    private Long parentId;

	@Schema(description = "菜单标题")
    private String title;

	@Schema(description = "菜单跳转url")
    private String url;
	
	@Schema(description = "页面标识")
    private String code;

	@Schema(description = "菜单图标")
    private String icon;

	@Schema(description = "排序")
    private Integer sort;

	@Schema(description = "说明")
    private String comment;
    
    /**
     * 所属应用标识，作为资源的必要属性
     */
	@Schema(description = "所属应用编码")
    private String applicationCode;
    
	@Schema(description = "所属应用")
    private String application;
    /**
     * 绑定的权限标识，作为资源的必要属性
     */
	@Schema(description = "绑定的权限编码")
    private String privilegeCode;

	@Schema(description = "状态")
    private Integer status;
    

}
