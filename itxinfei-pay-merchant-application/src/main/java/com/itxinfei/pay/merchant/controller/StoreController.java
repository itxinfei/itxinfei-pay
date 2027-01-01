package com.itxinfei.pay.merchant.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.itxinfei.pay.common.domain.PageVO;
import com.itxinfei.pay.common.util.QRCodeUtil;
import com.itxinfei.pay.merchant.api.MerchantService;
import com.itxinfei.pay.merchant.api.dto.MerchantDTO;
import com.itxinfei.pay.merchant.api.dto.StoreDTO;
import com.itxinfei.pay.merchant.common.util.SecurityUtil;
import com.itxinfei.pay.transaction.api.TransactionService;
import com.itxinfei.pay.transaction.api.dto.QRCodeDto;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.Reference;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

/**
 * 门店管理相关接口定义
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 **/
@Tag(name = "商户平台-门店管理", description = "商户平台-门店的增删改查")
@RestController
@Slf4j
public class StoreController {

    //"%s商品"
    @Value("${itxinfei-pay.c2b.subject}")
    String subject;
    //"向%s付款"
    @Value("${itxinfei-pay.c2b.body}")
    String body;


    @Reference
    MerchantService merchantService;

    @Reference
    TransactionService transactionService;

    @Operation(summary = "门店列表查询")
    @PostMapping("/my/stores/merchants/page")
    public PageVO<StoreDTO> queryStoreByPage(@RequestBody StoreDTO storeDTO, Integer pageNo,Integer pageSize){
        //商户id
        Long merchantId = SecurityUtil.getMerchantId();
        //查询条件
        storeDTO.setMerchantId(merchantId);//商户id
        //调用service查询列表
        PageVO<StoreDTO> storeDTOS = merchantService.queryStoreByPage(storeDTO, pageNo, pageSize);
        return storeDTOS;
    }

    @Operation(summary = "生成商户应用门店的二维码")
    @GetMapping(value = "/my/apps/{appId}/stores/{storeId}/app-store-qrcode")
    public String createCScanBStoreQRCode(@PathVariable("storeId") Long storeId, @PathVariable("appId")String appId) throws IOException {

        //获取商户id
        Long merchantId = SecurityUtil.getMerchantId();
        //商户信息
        MerchantDTO merchantDTO = merchantService.queryMerchantById(merchantId);

        QRCodeDto qrCodeDto = new QRCodeDto();
        qrCodeDto.setMerchantId(merchantId);
        qrCodeDto.setStoreId(storeId);
        qrCodeDto.setAppId(appId);
        //标题.用商户名称替换 %s
        String subjectFormat = String.format(subject, merchantDTO.getMerchantName());
        qrCodeDto.setSubject(subjectFormat);
        //内容
        String bodyFormat = String.format(body, merchantDTO.getMerchantName());
        qrCodeDto.setBody(bodyFormat);

        //获取二维码的URL
        String storeQRCodeURL = transactionService.createStoreQRCode(qrCodeDto);

        //调用工具类生成二维码图片
        QRCodeUtil qrCodeUtil = new QRCodeUtil();
        //二维码图片base64编码
        String qrCode = qrCodeUtil.createQRCode(storeQRCodeURL, 200, 200);
        return qrCode;

    }

	@Operation(summary = "在某商户下新增门店，并设置管理员")
	@PostMapping(value = "/my/stores")
	public void createStore(@RequestBody StoreDTO store, @RequestParam List<Long> staffIds) {
		store.setMerchantId(SecurityUtil.getMerchantId());
		store.setStoreStatus(true);
		merchantService.createStore(store, staffIds);
	}

	@Operation(summary = "查询某个门店的信息")
	@GetMapping("/my/stores/{id}")
	public StoreDTO queryStaff(@PathVariable Long id) {
		return merchantService.queryStoreById(id);
	}

	@Operation(summary = "修改某门店信息")
	@PutMapping("/my/stores")
	public void modifyStaff(@RequestBody StoreDTO store, @RequestParam List<Long> staffIds) {
		merchantService.modifyStore(store, staffIds);
	}

	@Operation(summary = "删除某门店")
	@DeleteMapping("/my/stores/{id}")
	public void removeStore(@PathVariable Long id) {
		merchantService.removeStore(id);
	}
}


