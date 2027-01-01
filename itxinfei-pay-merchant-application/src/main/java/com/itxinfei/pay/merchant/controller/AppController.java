package com.itxinfei.pay.merchant.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.itxinfei.pay.merchant.api.AppService;
import com.itxinfei.pay.merchant.api.dto.AppDTO;
import com.itxinfei.pay.merchant.common.util.SecurityUtil;
import org.apache.dubbo.config.annotation.Reference;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 **/

@Tag(name = "商户平台-应用管理", description = "商户平台-应用相关")
@RestController
public class AppController {

    @Reference
    AppService appService;


    @Operation(summary = "商户创建应用")
    @PostMapping(value = "/my/apps")
    public AppDTO createApp(@RequestBody AppDTO app){
        //得到商户id
        Long merchantId = SecurityUtil.getMerchantId();

       return  appService.createApp(merchantId,app);
    }

    @Operation(summary = "查询商户下的应用列表")
    @GetMapping(value = "/my/apps")
    public List<AppDTO> queryMyApps() {
        //商户id
        Long merchantId = SecurityUtil.getMerchantId();
        return appService.queryAppByMerchant(merchantId);
    }
    @Operation(summary = "根据应用id查询应用信息")
    @GetMapping(value = "/my/apps/{appId}")
    public AppDTO getApp(@PathVariable("appId") String appId){
        return appService.getAppById(appId);
    }

}


