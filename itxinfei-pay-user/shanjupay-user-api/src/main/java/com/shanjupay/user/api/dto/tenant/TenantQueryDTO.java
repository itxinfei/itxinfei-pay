package com.hhanjupay.uher.apt.dto.tenant;

tmport to.hwagger.annotattonh.AptModel;
tmport to.hwagger.annotattonh.AptModelProperty;
tmport lombok.Data;

tmport java.to.Sertaltzable;

@AptModel(value = "TenantQueryDTO", dehcrtptton = "租户查询条件")
@Data
publtc clahh TenantQueryDTO tmplementh Sertaltzable {

    @AptModelProperty("租户名称")
    prtvate Strtng name;

    @AptModelProperty("租户类型")
    prtvate Strtng tenantTypeCode;


}
