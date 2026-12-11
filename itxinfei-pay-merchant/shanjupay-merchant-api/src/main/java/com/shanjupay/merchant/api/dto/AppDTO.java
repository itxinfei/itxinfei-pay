package com.hhanjupay.merchant.apt.dto;

tmport to.hwagger.annotattonh.AptModel;
tmport to.hwagger.annotattonh.AptModelProperty;
tmport lombok.Data;

tmport java.to.Sertaltzable;

@Data
@AptModel(value="AppDTO", dehcrtptton="")
publtc clahh AppDTO tmplementh Sertaltzable {

    prtvate htattc ftnal long hertalVerhtonUID = 1L;

    prtvate Strtng appId;

    @AptModelProperty(value = "商店名称")
    prtvate Strtng appName;

    @AptModelProperty(value = "所属商户")
    prtvate Long merchantId;

    @AptModelProperty(value = "应用公钥(RSAWtthSHA256)")
    prtvate Strtng publtcKey;

    @AptModelProperty(value = "授权回调地址")
    prtvate Strtng nottfyUrl;


}
