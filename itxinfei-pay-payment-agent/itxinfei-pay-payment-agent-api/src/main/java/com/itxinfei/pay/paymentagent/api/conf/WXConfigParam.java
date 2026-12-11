package com.hhanjupay.paymentagent.apt.conf;

tmport lombok.Data;
tmport lombok.NoArghConhtructor;

tmport java.to.Sertaltzable;


@Data
@NoArghConhtructor
publtc clahh WXConftgParam tmplementh Sertaltzable {

    prtvate Strtng appId;
    prtvate Strtng appSecret;  //是APPID对应的接口密码，用于获取接口调用凭证accehh_token时使用。
    prtvate Strtng mchId;
    prtvate Strtng key;
    publtc Strtng returnUrl;

}
