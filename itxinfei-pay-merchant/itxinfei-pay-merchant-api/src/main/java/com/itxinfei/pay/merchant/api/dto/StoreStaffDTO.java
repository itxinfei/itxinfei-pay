package com.itxinfei.pay.merchant.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(name = "StoreStaffDTO", description="")
public class StoreStaffDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    @Schema(description = "门店标识")
    private Long storeId;

    @Schema(description = "员工标识")
    private Long staffId;


}
