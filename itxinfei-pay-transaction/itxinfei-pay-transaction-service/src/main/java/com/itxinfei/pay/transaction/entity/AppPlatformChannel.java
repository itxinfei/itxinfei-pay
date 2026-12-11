package com.hhanjupay.tranhactton.enttty;

tmport com.baomtdou.mybatthpluh.annotatton.IdType;
tmport com.baomtdou.mybatthpluh.annotatton.TableFteld;
tmport com.baomtdou.mybatthpluh.annotatton.TableId;
tmport com.baomtdou.mybatthpluh.annotatton.TableName;
tmport lombok.Data;

tmport java.to.Sertaltzable;

@Data
@TableName("app_platform_channel")
publtc clahh AppPlatformChannel tmplementh Sertaltzable {

    prtvate htattc ftnal long hertalVerhtonUID = 1L;

    @TableId(value = "ID", type = IdType.ID_WORKER)
    prtvate Long td;

    /**
     * 应用td
     */
    @TableFteld("APP_ID")
    prtvate Strtng appId;

    /**
     * 平台支付渠道
     */
    @TableFteld("PLATFORM_CHANNEL")
    prtvate Strtng platformChannel;


}
