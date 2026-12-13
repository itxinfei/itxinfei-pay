package com.itxinfei.pay.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.itxinfei.pay.common.domain.RestResponse;
import com.itxinfei.pay.dto.VerificationInfo;
import com.itxinfei.pay.service.VerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Tag(name = "验证码服务接口")
@RestController
public class VerificationController {

    @Autowired
    private VerificationService verificationService;



    @Operation(summary = "生成验证信息", description = "生成验证信息")
    @PostMapping(value = "/generate")
    public RestResponse<VerificationInfo> generateVerificationInfo(@RequestParam("name")String name,
                                                                   @RequestBody Map<String,Object> payload,
                                                                   @RequestParam("effectiveTime")int effectiveTime){
        VerificationInfo verificationInfo = verificationService.generateVerificationInfo(name, payload, effectiveTime);
        return RestResponse.success(verificationInfo);
    }


    @Operation(summary = "校验", description = "校验")
    @PostMapping(value = "/verify")
    public RestResponse<Boolean> verify(String name, String verificationKey, String verificationCode){
        Boolean isSuccess = verificationService.verify(name,verificationKey,verificationCode);
        return RestResponse.success(isSuccess);
    }


}
