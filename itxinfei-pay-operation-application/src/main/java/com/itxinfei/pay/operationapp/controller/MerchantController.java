package com.itxinfei.pay.operationapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.itxinfei.pay.common.domain.PageVO;
import com.itxinfei.pay.merchant.api.MerchantService;
import com.itxinfei.pay.merchant.api.dto.MerchantDTO;
import com.itxinfei.pay.merchant.api.dto.MerchantQueryDTO;
import org.apache.dubbo.config.annotation.Reference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "运营平台-企业管理审核", description = "企业管理审核")
@RestController
public class MerchantController {

	@Reference
	private MerchantService merchantService;

	@Operation(summary = "商户列表")
	@PostMapping("/m/merchants/page")
	public PageVO<MerchantDTO> queryMerchant(@RequestBody MerchantQueryDTO merchantQuery, @RequestParam Integer pageNo, @RequestParam Integer pageSize){
		return merchantService.queryMerchantPage(merchantQuery,pageNo,pageSize);
	}

	@Operation(summary = "根据id商户获取商户信息")
	@GetMapping("/m/merchants")
	public MerchantDTO getMerchant(@RequestParam Long id) {
		return merchantService.queryMerchantById(id);
	}

	@Operation(summary = "商户资质申请审核")
	@PostMapping("/m/merchants/audit/{auditStatus}")
	public void auditMerchant(@RequestParam Long merchantId, @PathVariable String auditStatus){
		//根据传入的商户标识，进行审核
		merchantService.verifyMerchant(merchantId, auditStatus);
	}

}


