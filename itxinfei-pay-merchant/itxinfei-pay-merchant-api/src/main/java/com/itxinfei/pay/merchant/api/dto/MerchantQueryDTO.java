package com.itxinfei.pay.merchant.api.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(name = "MerchantQueryDTO", description = "商户查询条件")
@Data
public class MerchantQueryDTO implements Serializable {

	@Schema(description = "商户名称")
	private String merchantName;

	@Schema(description = "手机号")
	private String mobile;

	@Schema(description = "商户类型")
	private String merchantType;

	@Schema(description = "审核状态,0-未申请,1-已申请待审核,2-审核通过,3-审核拒绝")
	private String auditStatus;

}
