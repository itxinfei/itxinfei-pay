package com.itxinfei.pay.merchant.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(name = "MerchantDTO", description="")
public class MerchantDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
	@JsonSerialize(using= ToStringSerializer.class)
    private Long id;

    @Schema(description = "商户名称")
    private String merchantName;

    @Schema(description = "企业编号")
    private Long merchantNo;

    @Schema(description = "企业地址")
    private String merchantAddress;

    @Schema(description = "商户类型")
    private String merchantType;

    @Schema(description = "营业执照（企业证明）")
    private String businessLicensesImg;

    @Schema(description = "法人身份证正面照片")
    private String idCardFrontImg;

    @Schema(description = "法人身份证反面照片")
    private String idCardAfterImg;

    @Schema(description = "联系人姓名")
    private String username;

    @Schema(description = "联系人手机号(关联统一账号)")
    private String mobile;

    @Schema(description = "用户密码")
    private String password;

    @Schema(description = "联系人地址")
    private String contactsAddress;

    @Schema(description = "审核状态 0-未申请,1-已申请待审核,2-审核通过,3-审核拒绝")
    private String auditStatus;

    @Schema(description = "租户ID,关联统一用户")
    private Long tenantId;

}
