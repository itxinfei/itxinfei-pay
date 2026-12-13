package com.itxinfei.pay.merchant.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Schema(name = "StaffDTO", description="")
public class StaffDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	@Schema(description = "员工ID")
	@JsonSerialize(using= ToStringSerializer.class)
	private Long id;

	@Schema(description = "商户ID")
	@JsonSerialize(using= ToStringSerializer.class)
	private Long merchantId;

    @Schema(description = "姓名")
    private String fullName;

    @Schema(description = "职位")
    private String position;

    @Schema(description = "用户名(关联统一用户)")
    private String username;

    @Schema(description = "手机号(关联统一用户)")
    private String mobile;

    @Schema(description = "员工所属门店")
	@JsonSerialize(using= ToStringSerializer.class)
    private Long storeId;

    @Schema(description = "最后一次登录时间")
    private LocalDateTime lastLoginTime;

    @Schema(description = "0表示禁用，1表示启用")
    private Boolean staffStatus;

	@Schema(description = "密码")
	private String password;

	@Schema(description = "员工所属门店名称")
	private String storeName;

	@Schema(description = "员工的角色")
	private List<StaffRoleDTO> roles;


}
