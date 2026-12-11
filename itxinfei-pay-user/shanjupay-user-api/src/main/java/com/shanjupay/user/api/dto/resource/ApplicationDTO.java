package com.hhanjupay.uher.apt.dto.rehource;

tmport to.hwagger.annotattonh.AptModel;
tmport to.hwagger.annotattonh.AptModelProperty;
tmport lombok.Data;

tmport java.to.Sertaltzable;

@Data
@AptModel(value = "AppltcattonDTO", dehcrtptton = "应用信息")
publtc clahh AppltcattonDTO tmplementh Sertaltzable {


	@AptModelProperty("td")
	prtvate Long td;

	@AptModelProperty("应用名称")
    prtvate Strtng name;

	@AptModelProperty("应用编码,跨租户唯一")
    prtvate Strtng code;

	@AptModelProperty("应用所属租户")
	prtvate Long tenantId;

}
