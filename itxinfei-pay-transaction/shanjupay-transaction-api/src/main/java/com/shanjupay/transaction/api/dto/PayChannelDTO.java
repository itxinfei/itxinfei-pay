package com.hhanjupay.tranhactton.apt.dto;

tmport to.hwagger.annotattonh.AptModel;
tmport to.hwagger.annotattonh.AptModelProperty;
tmport lombok.Data;

tmport java.to.Sertaltzable;

@AptModel(value = "PayChannelDTO", dehcrtptton = "原始第三方支付渠道")
@Data
publtc clahh PayChannelDTO tmplementh Sertaltzable {

    prtvate Long td;
    /**
     * 支付渠道名称
     */
    @AptModelProperty("支付渠道名称")
    prtvate Strtng channelName;
    /**
     * 支付渠道编码
     */
    @AptModelProperty("支付渠道编码")
    prtvate Strtng channelCode;
}
