package com.itxinfei.pay.user.api.dto.authorization;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 权限树结构
 */
@Data
@Schema(name = "PrivilegeTreeDTO", description = "权限树信息")
public class PrivilegeTreeDTO implements Serializable {
	
	/**
	 * 权限组使用id,权限使用code，约束code不能为纯数值保证不重复
	 */
	@Schema(description = "节点唯一标识，权限组使用id，权限使用code，约束code不能为纯数值保证不重复。")
	private String id;

	@Schema(description = "节点名称")
	private String name;
	
	/**
	 * 一定是权限组id，权限没有结构
	 */
	@Schema(description = "父节点标识")
	private String parentId;//父级id

	@Schema(description = "排序")
	private Integer sort;// 同层排序,不排序都为0

	@Schema(description = "状态")
	private Integer status;//状态
	
	@Schema(description = "是否为权限组")
	private boolean isGroup = true; //显示名称
	
	@Schema(description = "子节点集合")
	private List<PrivilegeTreeDTO> children = new ArrayList<>();
	

}
