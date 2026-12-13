package com.itxinfei.pay.user.api.dto.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(name = "BundleDTO", description = "套餐信息")
@Data
public class BundleDTO implements Serializable {

    @Schema(description = "主键，套餐id")
    private Long id;

    @Schema(description = "套餐名称")
    private String name;

    @Schema(description = "套餐编码")
    private String code;

    @Schema(description = "租户类型编码")
    private String tenantTypeCode;

    @Schema(description = "套餐包含功能描述,JSON格式的角色与权限")
    private String ability;

    @Schema(description = "API调用次数/月")
    private Integer numberOfInvocation;

    @Schema(description = "并发数/秒")
    private Integer numberOfConcurrent;

    @Schema(description = "允许创建应用数量")
    private Integer numberOfApp;

    @Schema(description = "套餐说明")
    private String comment;

    @Schema(description = "是否为初始化套餐,1表示是初始化套餐，0表示不是")
    private Boolean initialize;

}
