package com.itxinfei.pay.merchant.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.itxinfei.pay.common.domain.BusinessException;
import com.itxinfei.pay.common.domain.CommonErrorCode;
import com.itxinfei.pay.merchant.common.util.SecurityUtil;
import com.itxinfei.pay.transaction.api.PayChannelService;
import com.itxinfei.pay.transaction.api.dto.PayChannelDTO;
import com.itxinfei.pay.transaction.api.dto.PayChannelParamDTO;
import com.itxinfei.pay.transaction.api.dto.PlatformChannelDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.Reference;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 平台支付参数配置相关的controller
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 **/
@Tag(name = "商户平台-渠道和支付参数相关", description = "商户平台-渠道和支付参数相关")
@RestController
@Slf4j
public class PlatformParamController {

    @Reference
    PayChannelService payChannelService;


    @Operation(summary = "获取平台服务类型")
    @GetMapping(value="/my/platform-channels")
    public List<PlatformChannelDTO> queryPlatformChannel(){
        return payChannelService.queryPlatformChannel();
    }

    @Operation(summary = "绑定服务类型")
    @PostMapping(value="/my/apps/{appId}/platform-channels")
    void bindPlatformForApp(@PathVariable("appId") String appId,@RequestParam("platformChannelCodes") String platformChannelCodes){
        payChannelService.bindPlatformChannelForApp(appId,platformChannelCodes);
    }

    @Operation(summary = "查询应用是否绑定了某个服务类型")
    @GetMapping("/my/merchants/apps/platformchannels")
    public int queryAppBindPlatformChannel(@RequestParam String appId, @RequestParam String platformChannel){
        return payChannelService.queryAppBindPlatformChannel(appId,platformChannel);
    }

    @Operation(summary = "根据服务类型查询支付渠道")
    @GetMapping(value="/my/pay-channels/platform-channel/{platformChannelCode}")
    List<PayChannelDTO> queryPayChannelByPlatformChannel(@PathVariable("platformChannelCode") String platformChannelCode) throws BusinessException{
        return payChannelService.queryPayChannelByPlatformChannel(platformChannelCode);

    }

    @Operation(summary = "商户配置支付渠道参数")
    @RequestMapping(value = "/my/pay-channel-params",method = {RequestMethod.POST,RequestMethod.PUT})
    void createPayChannelParam(@RequestBody PayChannelParamDTO payChannelParamDTO){
        if(payChannelParamDTO == null || payChannelParamDTO.getChannelName() == null){
            throw new BusinessException(CommonErrorCode.E_300009);
        }
        //商户id
        Long merchantId = SecurityUtil.getMerchantId();
        payChannelParamDTO.setMerchantId(merchantId);
        payChannelService.savePayChannelParam(payChannelParamDTO);

    }

    @Operation(summary = "根据应用和服务类型获取支付渠道参数列表")
    @GetMapping(value = "/my/pay-channel-params/apps/{appId}/platform-channels/{platformChannel}")
    public  List<PayChannelParamDTO> queryPayChannelParam(@PathVariable("appId")String appId,@PathVariable("platformChannel")String platformChannel){
        return payChannelService.queryPayChannelParamByAppAndPlatform(appId,platformChannel);
    }

    @Operation(summary = "根据应用和服务类型和支付渠道获取单个支付渠道参数")
    @GetMapping(value = "/my/pay-channel-params/apps/{appId}/platform-channels/{platformChannel}/pay-channels/{payChannel}")
    public  PayChannelParamDTO queryPayChannelParam(@PathVariable("appId")String appId,@PathVariable("platformChannel")String platformChannel,@PathVariable("payChannel") String payChannel){
        return payChannelService.queryParamByAppPlatformAndPayChannel(appId,platformChannel,payChannel);
    }

}


