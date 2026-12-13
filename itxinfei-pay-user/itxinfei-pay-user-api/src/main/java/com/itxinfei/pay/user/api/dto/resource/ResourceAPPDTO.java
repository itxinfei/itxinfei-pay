package com.itxinfei.pay.user.api.dto.resource;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
public class ResourceAPPDTO implements Serializable {

    //appication.*
    @Schema(description = "应用名称")
    private String name;

    @Schema(description = "应用编码,跨租户唯一")
    private String code;

////////////////////////////////////////////////////////////////////////////////////////
    //resource.*
    /**
     * 父id
     */
    @Schema(description = "父id")
    private Long parentId;

    /**
     * 菜单标题
     */
    @Schema(description = "菜单标题")
    private String title;

    /**
     * 链接url
     */
    @Schema(description = "链接url")
    private String url;

    /**
     * 图标
     */
    @Schema(description = "图标")
    private String icon;

    /**
     * 排序
     */
    @Schema(description = "排序")
    private Integer sort;

    /**
     * 说明
     */
    @Schema(description = "说明")
    private String comment;

    /**
     * 状态
     */
    @Schema(description = "状态")
    private Integer status;

    /**
     * 所属应用编码
     */
    @Schema(description = "所属应用编码")
    private String applicationCode;

    /**
     * 绑定权限
     */
    @Schema(description = "绑定权限")
    private String privilegeCode;
}
