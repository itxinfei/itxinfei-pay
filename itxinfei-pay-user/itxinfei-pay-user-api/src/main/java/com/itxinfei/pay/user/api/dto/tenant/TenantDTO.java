package com.itxinfei.pay.user.api.dto.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(name = "TenantDTO", description = "租户信息")
@Data
public class TenantDTO implements Serializable {

    @Schema(description = "租户id")
    private Long id;

    @Schema(description = "租户名称")
    private String name;

    @Schema(description = "租户类型编码")
    private String tenantTypeCode;

    @Schema(description = "套餐编码")
    private String bundleCode;


}
