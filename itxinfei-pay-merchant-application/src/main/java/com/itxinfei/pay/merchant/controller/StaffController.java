package com.itxinfei.pay.merchant.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.itxinfei.pay.common.domain.PageVO;
import com.itxinfei.pay.merchant.api.MerchantService;
import com.itxinfei.pay.merchant.api.dto.StaffDTO;
import com.itxinfei.pay.merchant.common.util.SecurityUtil;
import org.apache.dubbo.config.annotation.Reference;
import org.springframework.web.bind.annotation.*;

@Tag(name = "商户平台-成员(员工)管理", description = "商户平台-员工的增删改查")
@RestController
public class StaffController {

	@Reference
	private MerchantService merchantService;

	@Operation(summary = "分页查询商户下员工")
	@PostMapping("/my/staffs/page")
	public PageVO<StaffDTO> queryStaffByPage(@RequestBody StaffDTO staffDTO, @RequestParam Integer pageNo,
			@RequestParam Integer pageSize) {
		Long merchantId = SecurityUtil.getMerchantId();
		staffDTO.setMerchantId(merchantId);
		PageVO<StaffDTO> staff = merchantService.queryStaffByPage(staffDTO, pageNo, pageSize);
		return staff;
	}

	@Operation(summary = "在某商户下创建员工和账号")
	@PostMapping(value = "/my/staffs")
	public void createStaffAndAccount(@RequestBody StaffDTO staff, @RequestParam String[] roleCodes) {
		Long merchantId = SecurityUtil.getMerchantId();
		staff.setMerchantId(merchantId);
		merchantService.createStaffAndAccount(staff, roleCodes);
	}

	@Operation(summary = "查询员工详情")
	@GetMapping("/my/staffs/{id}")
	public StaffDTO queryStaff(@PathVariable Long id){
		Long tenantId = SecurityUtil.getUser().getTenantId();
		return merchantService.queryStaffDetail(id, tenantId);
	}

	@Operation(summary = "修改某员工信息")
	@PutMapping("/my/staffs")
	public void modifyStaff(@RequestBody StaffDTO staff, @RequestParam String[] roleCodes) {
		merchantService.modifyStaff(staff, roleCodes);
	}

	@Operation(summary = "删除某员工")
	@DeleteMapping("/my/staffs/{id}")
	public void removeStaff(@PathVariable Long id) {
		merchantService.removeStaff(id);
	}

}

