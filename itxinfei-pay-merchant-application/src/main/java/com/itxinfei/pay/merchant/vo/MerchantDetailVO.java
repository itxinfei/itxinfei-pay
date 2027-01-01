package com.itxinfei.pay.merchant.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 资质申请信息
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 **/
@Schema(name = "MerchantDetailVO", description = "商户资质申请信息")
@Data
public class MerchantDetailVO implements Serializable {

    @Schema(description = "企业名称")
    private String merchantName;

    @Schema(description = "企业编号")
    private String merchantNo;

    @Schema(description = "企业地址")
    private String merchantAddress;

    @Schema(description = "行业类型")
    private String merchantType;

    @Schema(description = "营业执照")
    private String businessLicensesImg;

    @Schema(description = "法人身份证正面")
    private String idCardFrontImg;

    @Schema(description = "法人身份证反面")
    private String idCardAfterImg;

    @Schema(description = "联系人")
    private String username;

    @Schema(description = "联系人地址")
    private String contactsAddress;

}