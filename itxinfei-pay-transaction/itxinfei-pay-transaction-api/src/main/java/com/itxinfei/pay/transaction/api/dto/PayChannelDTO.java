package com.itxinfei.pay.transaction.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(name = "PayChannelDTO", description = "原始第三方支付渠道")
@Data
public class PayChannelDTO implements Serializable {

    private Long id;
    /**
     * 支付渠道名称
     */
    @Schema(description = "支付渠道名称")
    private String channelName;
    /**
     * 支付渠道编码
     */
    @Schema(description = "支付渠道编码")
    private String channelCode;
}
