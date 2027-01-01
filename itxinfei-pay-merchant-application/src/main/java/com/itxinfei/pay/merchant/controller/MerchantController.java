package com.itxinfei.pay.merchant.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import com.itxinfei.pay.common.domain.BusinessException;
import com.itxinfei.pay.common.domain.CommonErrorCode;
import com.itxinfei.pay.common.util.PhoneUtil;
import com.itxinfei.pay.merchant.api.MerchantService;
import com.itxinfei.pay.merchant.api.dto.MerchantDTO;
import com.itxinfei.pay.merchant.common.util.SecurityUtil;
import com.itxinfei.pay.merchant.convert.MerchantDetailConvert;
import com.itxinfei.pay.merchant.convert.MerchantRegisterConvert;
import com.itxinfei.pay.merchant.service.FileService;
import com.itxinfei.pay.merchant.service.SmsService;
import com.itxinfei.pay.merchant.vo.MerchantDetailVO;
import com.itxinfei.pay.merchant.vo.MerchantRegisterVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

/**
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 **/
@RestController
@Tag(name = "商户平台应用接口",description = "商户平台应用接口")
public class MerchantController {

    @org.apache.dubbo.config.annotation.Reference  //注入的远程调用的接口
    MerchantService merchantService;

    @Autowired //注入本地的bean
    SmsService smsService;

    @Autowired
    FileService fileService;

    @Operation(summary = "根据id查询商户信息")
    @GetMapping("/merchants/{id}")
    public MerchantDTO queryMerchantById(@PathVariable("id") Long id){

        MerchantDTO merchantDTO = merchantService.queryMerchantById(id);
        return merchantDTO;
    }

    @Operation(summary = "获取登录用户的商户信息")
    @GetMapping(value="/my/merchants")
    public MerchantDTO getMyMerchantInfo(){
        //从token中获取商户id
        Long merchantId = SecurityUtil.getMerchantId();
        return merchantService.queryMerchantById(merchantId);
    }
    @Operation(summary = "获取手机验证码")
    @GetMapping("/sms")
    public String getSMSCode(@RequestParam("phone") String phone){
        //向验证码服务请求发送验证码
        return smsService.sendMsg(phone);
    }

    @Operation(summary = "商户注册")
    @PostMapping("/merchants/register")
    public MerchantRegisterVO registerMerchant(@RequestBody MerchantRegisterVO merchantRegisterVO){

        //校验参数的合法性
        if(merchantRegisterVO == null){
            throw new BusinessException(CommonErrorCode.E_100108);
        }
        if(StringUtils.isBlank(merchantRegisterVO.getMobile())){
            throw new BusinessException(CommonErrorCode.E_100112);
        }
        //手机号格式校验
        if(!PhoneUtil.isMatches(merchantRegisterVO.getMobile())){
            throw new BusinessException(CommonErrorCode.E_100109);
        }

        //校验验证码
        smsService.checkVerifiyCode(merchantRegisterVO.getVerifiykey(),merchantRegisterVO.getVerifiyCode());
        //调用dubbo服务接口
//        MerchantDTO merchantDTO = new MerchantDTO();
        //向dto写入商户注册的信息
//        merchantDTO.setMobile(merchantRegisterVO.getMobile());
//        merchantDTO.setUsername(merchantRegisterVO.getUsername());
        //...
        //使用MapStruct转换对象
        MerchantDTO merchantDTO = MerchantRegisterConvert.INSTANCE.vo2dto(merchantRegisterVO);
        merchantService.createMerchant(merchantDTO);
        return merchantRegisterVO;
    }

    //上传证件照
    @Operation(summary = "上传证件照")
    @PostMapping("/upload")
    public String upload(@Parameter(description = "证件照",required = true) @RequestParam("file") MultipartFile multipartFile) throws IOException {

        //调用fileService上传文件
        //生成的文件名称fileName，要保证它的唯一
        //文件原始名称
        String originalFilename = multipartFile.getOriginalFilename();
        //扩展名
        String suffix = originalFilename.substring(originalFilename.lastIndexOf(".")-1);
        //文件名称
        String fileName = UUID.randomUUID()+suffix;
        //byte[] bytes,String fileName
        return fileService.upload(multipartFile.getBytes(),fileName);
    }

    @Operation(summary = "资质申请")
    @PostMapping("/my/merchants/save")
    public void saveMerchant(@RequestBody  MerchantDetailVO merchantInfo){
        //解析token，取出当前登录商户的id
        Long merchantId = SecurityUtil.getMerchantId();

        //Long merchantId,MerchantDTO merchantDTO
        MerchantDTO merchantDTO = MerchantDetailConvert.INSTANCE.vo2dto(merchantInfo);
        merchantService.applyMerchant(merchantId,merchantDTO);
    }

    @Operation(summary = "测试")
    @GetMapping(path = "/hello")
    public String hello(){
        return "hello";
    }

    @Operation(summary = "测试")
    @PostMapping(value = "/hi")
    public String hi(String name) {
        return "hi,"+name;
    }
}


