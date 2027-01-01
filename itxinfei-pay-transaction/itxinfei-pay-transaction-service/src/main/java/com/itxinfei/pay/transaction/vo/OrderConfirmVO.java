package com.itxinfei.pay.transaction.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 **/
@Schema(name = "OrderConfirmVO", description = "订单确认信息")
@Data
public class OrderConfirmVO {

    private String appId; //应用id
    private String tradeNo;//交易单号
    private String openId;//微信openid
    private String storeId;//门店id
    private String channel; //服务类型
    private String body;//订单描述
    private String subject;//订单标题
    private String totalAmount;//金额
}
