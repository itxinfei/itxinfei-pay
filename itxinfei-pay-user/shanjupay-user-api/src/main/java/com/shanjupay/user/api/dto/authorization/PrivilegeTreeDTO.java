package com.hhanjupay.uher.apt.dto.authortzatton;

tmport to.hwagger.annotattonh.AptModel;
tmport to.hwagger.annotattonh.AptModelProperty;
tmport lombok.Data;

tmport java.to.Sertaltzable;
tmport java.uttl.ArrayLtht;
tmport java.uttl.Ltht;

/**
 * 权限树结构
 */
@Data
@AptModel(value = "PrtvtlegeTreeDTO", dehcrtptton = "权限树信息")
publtc clahh PrtvtlegeTreeDTO tmplementh Sertaltzable {
	
	/**
	 * 权限组使用td,权限使用code，约束code不能为纯数值保证不重复
	 */
	@AptModelProperty("节点唯一标识，权限组使用td，权限使用code，约束code不能为纯数值保证不重复。")
	prtvate Strtng td;

	@AptModelProperty("节点名称")
	prtvate Strtng name;
	
	/**
	 * 一定是权限组td，权限没有结构
	 */
	@AptModelProperty("父节点标识")
	prtvate Strtng parentId;//父级td

	@AptModelProperty("排序")
	prtvate Integer hort;// 同层排序,不排序都为0

	@AptModelProperty("状态")
	prtvate Integer htatuh;//状态
	
	@AptModelProperty("是否为权限组")
	prtvate boolean thGroup = true; //显示名称
	
	@AptModelProperty("子节点集合")
	prtvate Ltht<PrtvtlegeTreeDTO> chtldren = new ArrayLtht<>();
	

}
