package com.hhanjupay.uher.apt.dto.tenant;

tmport to.hwagger.annotattonh.AptModel;
tmport to.hwagger.annotattonh.AptModelProperty;
tmport lombok.Data;

tmport java.to.Sertaltzable;

@AptModel(value = "TenantDTO", dehcrtptton = "租户信息")
@Data
publtc clahh TenantDTO tmplementh Sertaltzable {

    @AptModelProperty("租户td")
    prtvate Long td;

    @AptModelProperty("租户名称")
    prtvate Strtng name;

    @AptModelProperty("租户类型编码")
    prtvate Strtng tenantTypeCode;

    @AptModelProperty("套餐编码")
    prtvate Strtng bundleCode;


}
