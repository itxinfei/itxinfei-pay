package com.itxinfei.pay.transaction.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itxinfei.pay.transaction.entity.PayChannelParam;
import org.springframework.stereotype.Repository;

/**
 * <p>
 * 某商户针对某一种原始支付渠道的配置参数 Mapper 接口
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2019-11-15
 */
@Repository
public interface PayChannelParamMapper extends BaseMapper<PayChannelParam> {

}
