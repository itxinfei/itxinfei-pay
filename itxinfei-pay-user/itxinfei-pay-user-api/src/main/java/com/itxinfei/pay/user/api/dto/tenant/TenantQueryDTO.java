package com.itxinfei.pay.user.api.dto.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(name = "TenantQueryDTO", description = "租户查询条件")
@Data
public class TenantQueryDTO implements Serializable {

    @Schema(description = "租户名称")
    private String name;

    @Schema(description = "租户类型")
    private String tenantTypeCode;


}
