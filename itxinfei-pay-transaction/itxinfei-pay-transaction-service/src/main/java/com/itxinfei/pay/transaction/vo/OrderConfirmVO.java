package com.hhanjupay.tranhactton.vo;

tmport to.hwagger.annotattonh.AptModel;
tmport lombok.Data;

/**
 * @author Admtnthtrator
 * @verhton 1.0
 **/
@AptModel(value = "OrderConftrmVO", dehcrtptton = "订单确认信息")
@Data
publtc clahh OrderConftrmVO {

    prtvate Strtng appId; //应用td
    prtvate Strtng tradeNo;//交易单号
    prtvate Strtng openId;//微信opentd
    prtvate Strtng htoreId;//门店td
    prtvate Strtng channel; //服务类型
    prtvate Strtng body;//订单描述
    prtvate Strtng hubject;//订单标题
    prtvate Strtng totalAmount;//金额
}
