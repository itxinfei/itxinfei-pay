package com.itxinfei.pay.transaction.controller;

import com.alibaba.fastjson2.JSON;
import com.github.wxpay.sdk.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 微信支付网页授权 + JSAPI 统一下单演示入口。
 * <p>
 * 注意两点：
 * 1) 仓库内不保存任何微信凭据。appid / 商户号 / appsecret / APIv2 密钥全部由
 * {@code wx.pay.*} 配置项注入（见下方键名清单），缺失时快速失败。
 * 2) 正规支付链路走 payment-agent（渠道参数由消息携带的 WXConfigParam 传入），
 * 本类仅作联调演示，生产环境建议整类下线或加访问控制。
 *
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 **/
@Slf4j
@Controller
public class WxPayController {

    // 微信支付凭据一律外置：默认空字符串，缺失时由 require() 抛异常快速失败，绝不把字面值写回仓库。
    // 注入来源优先级：Nacos 配置中心 > 环境变量（WX_PAY_*）> JVM -Dwx.pay.*。
    // 键名清单（组 ITXINFEI_PAY_GROUP）：
    //   wx.pay.app-id            公众号/开放平台 AppID
    //   wx.pay.mch-id            商户号
    //   wx.pay.app-secret        公众号接口密码（换取 access_token 用）
    //   wx.pay.api-v2-key        APIv2 密钥（统一下单签名用）
    //   wx.pay.oauth-callback-url 网页授权回调地址（如 https://你的域名/transaction/wx-oauth-code-return）
    //   wx.pay.h5-base-url        H5 前端基址，可空；为空时重定向走当前主机相对路径
    @Value("${wx.pay.app-id:}")
    private String appID;
    @Value("${wx.pay.mch-id:}")
    private String mchID;
    @Value("${wx.pay.app-secret:}")
    private String appSecret;
    @Value("${wx.pay.api-v2-key:}")
    private String key;
    //申请授权码地址（固定值，非敏感）
    String wxOAuth2RequestUrl = "https://open.weixin.qq.com/connect/oauth2/authorize";
    //授权回调地址
    @Value("${wx.pay.oauth-callback-url:}")
    private String wxOAuth2CodeReturnUrl;
    @Value("${wx.pay.h5-base-url:}")
    private String h5BaseUrl;
    String state="";

    /**
     * 校验必填凭据：配置缺失立即抛异常，避免带空占位值发起请求。
     *
     * @param value    配置值
     * @param configKey 配置键名（仅用于错误提示，属白名单常量）
     * @return 原值
     */
    private static String require(String value, String configKey) {
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("缺少微信支付配置项 " + configKey
                    + "，请通过配置中心或环境变量注入后重启服务");
        }
        return value;
    }

    //获取授权码
    @GetMapping("/getWXOAuth2Code")
    public String getWXOAuth2Code(HttpServletRequest request, HttpServletResponse response){

        //https://open.weixin.qq.com/connect/oauth2/authorize?appid=APPID&redirect_uri=REDIRECT_URI&response_type=code&scope=SCOPE&state=STATE#wechat_redirect
        String appId = require(appID, "wx.pay.app-id");
        String callback = require(wxOAuth2CodeReturnUrl, "wx.pay.oauth-callback-url");
        String url = String.format("https://open.weixin.qq.com/connect/oauth2/authorize?appid=%s&redirect_uri=%s&response_type=code&scope=snsapi_base&state=STATE#wechat_redirect",
                appId, callback
        );

        return "redirect:"+url;

    }

    /**
     * //授权码回调，传入授权码和state，/wx-oauth-code-return?code=授权码&state=
     * @param code 授权码
     * @param state 申请授权码传入微信的值，被原样返回
     * @return
     */
    @GetMapping("/wx-oauth-code-return2")
    public String wxOAuth2CodeReturn(@RequestParam String code,@RequestParam String state){

        //https://api.weixin.qq.com/sns/oauth2/access_token?appid=APPID&secret=SECRET&code=CODE&grant_type=authorization_code
        String appId = require(appID, "wx.pay.app-id");
        String secret = require(appSecret, "wx.pay.app-secret");
        String url = String.format("https://api.weixin.qq.com/sns/oauth2/access_token?appid=%s&secret=%s&code=%s&grant_type=authorization_code",
                appId, secret, code
        );

        //申请openid，请求url
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> exchange = restTemplate.exchange(url, HttpMethod.GET, null, String.class);
        //申请openid接口响应的内容，其中包括了openid
        String body = exchange.getBody();
        log.info("申请openid响应的内容:{}",body);
        //获取openid
        String openid = JSON.parseObject(body).getString("openid");
        //重定向到统一下单接口：H5 基址可空，为空时走当前主机相对路径，不把公网域名写死进仓库
        if (h5BaseUrl == null || h5BaseUrl.isBlank()) {
            return "redirect:/transaction/wxjspay?openid=" + openid;
        }
        return "redirect:" + h5BaseUrl.replaceAll("/+$", "") + "/transaction/wxjspay?openid=" + openid;
    }


    //统一下单，接收openid
    @GetMapping("/wxjspay")
    public ModelAndView wxjspay(HttpServletRequest request,HttpServletResponse response) throws Exception {
        //凭据缺失立即失败，避免带空值调用微信接口
        String appId = require(appID, "wx.pay.app-id");
        require(mchID, "wx.pay.mch-id");
        String apiKey = require(key, "wx.pay.api-v2-key");
        //创建sdk客户端
        WXPay wxPay = new WXPay(new WXPayConfigCustom());
        //构造请求的参数
        Map<String,String> requestParam = new HashMap<>();
        requestParam.put("out_trade_no","10029293889");//订单号
        requestParam.put("body", "iphone8");//订单描述
        requestParam.put("fee_type", "CNY");//人民币
        requestParam.put("total_fee", String.valueOf(1)); //金额
        requestParam.put("spbill_create_ip", "127.0.0.1");//客户端ip
        requestParam.put("notify_url", "none");//微信异步通知支付结果接口，暂时不用
        requestParam.put("trade_type", "JSAPI");
        //从请求中获取openid
        String openid = request.getParameter("openid");
        requestParam.put("openid",openid);
        //调用统一下单接口
        Map<String, String> resp = wxPay.unifiedOrder(requestParam);

        //准备h5网页需要的数据
        Map<String,String> jsapiPayParam = new HashMap<>();
        jsapiPayParam.put("appId",appId);
        jsapiPayParam.put("timeStamp",System.currentTimeMillis()/1000+"");
        jsapiPayParam.put("nonceStr", UUID.randomUUID().toString());//随机字符串
        jsapiPayParam.put("package","prepay_id="+resp.get("prepay_id"));
        jsapiPayParam.put("signType","HMAC-SHA256");
        //将h5网页响应给前端
        jsapiPayParam.put("paySign", WXPayUtil.generateSignature(jsapiPayParam,apiKey,WXPayConstants.SignType.HMACSHA256));

        return new ModelAndView("wxpay",jsapiPayParam);
    }

    class  WXPayConfigCustom extends WXPayConfig{

        @Override
        protected String getAppID() {
            return appID;
        }

        @Override
        protected String getMchID() {
            return mchID;
        }

        @Override
        protected String getKey() {
            return key;
        }

        @Override
        protected InputStream getCertStream() {
            return null;
        }

        @Override
        protected IWXPayDomain getWXPayDomain() {
            return new IWXPayDomain() {
                @Override
                public void report(String s, long l, Exception e) {

                }

                @Override
                public DomainInfo getDomain(WXPayConfig wxPayConfig) {
                    return new DomainInfo(WXPayConstants.DOMAIN_API,true);
                }
            };
        }
    }



}
