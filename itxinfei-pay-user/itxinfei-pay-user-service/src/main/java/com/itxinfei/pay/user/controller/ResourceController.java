package com.itxinfei.pay.user.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.itxinfei.pay.common.domain.PageVO;
import com.itxinfei.pay.user.api.MenuService;
import com.itxinfei.pay.user.api.ResourceService;
import com.itxinfei.pay.user.api.dto.authorization.AuthorizationInfoDTO;
import com.itxinfei.pay.user.api.dto.menu.MenuDTO;
import com.itxinfei.pay.user.api.dto.menu.MenuQueryDTO;
import com.itxinfei.pay.user.api.dto.resource.ApplicationDTO;
import com.itxinfei.pay.user.api.dto.resource.ApplicationQueryParams;
import com.itxinfei.pay.user.api.dto.resource.ResourceDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.List;
import java.util.Map;


@Tag(name = "统一账号-资源", description = "统一账号-资源相关")
@RestController
@Slf4j
public class ResourceController {

    @Resource
    private ResourceService resourceService;

    @Resource
    private MenuService menuService;

    /**
     * 创建应用
     * 会关联创建uaa服务中的接入客户端，其中code为clientid
     * @param application
     */
    @Operation(summary = "创建应用")
    @PostMapping("/apps")
    public void createApplication(@RequestBody ApplicationDTO application) {
        resourceService.createApplication(application);
    }

    @Operation(summary = "修改应用")
    @PutMapping("/apps")
    public void modifyApplication(@RequestBody ApplicationDTO application) {
        resourceService.modifyApplication(application);
    }

    @Operation(summary = "删除应用")
    @Delete("/apps/{applicationCode}")
    public void removeApplication(@PathVariable String applicationCode) {
        resourceService.removeApplication(applicationCode);
    }

    @Operation(summary = "根据应用编码查找应用")
    @GetMapping("/apps/{applicationCode}")
    public ApplicationDTO queryApplication(@PathVariable String applicationCode) {
        return resourceService.queryApplication(applicationCode);
    }

    @Operation(summary = "分页条件查找应用")
    @GetMapping("/apps/page")
    public PageVO<ApplicationDTO> pageApplicationByConditions(@RequestBody ApplicationQueryParams query,@RequestParam Integer pageNo,@RequestParam Integer pageSize) {
        return resourceService.pageApplicationByConditions(query, pageNo, pageSize);
    }





    @Operation(summary = "根据权限加载指定应用的资源")
    @GetMapping("/apps/privileges/resources/{applicationCode}")
    public List<ResourceDTO> loadResources(@RequestParam List<String> privileageCodes,@PathVariable String applicationCode) {
        return resourceService.loadResources(privileageCodes, applicationCode);
    }

    @Operation(summary = "获取多个租户下权限所对应的的资源信息，并按应用拆分")
    @GetMapping("/tenants/apps/privileges/resources")
    public Map<Long, List<ResourceDTO>> loadResources(@RequestBody Map<Long, AuthorizationInfoDTO> tenantAuthorizationInfoMap) {
        return resourceService.loadResources(tenantAuthorizationInfoMap);
    }

    @Operation(summary = "根据ID查询菜单")
    @GetMapping("/menus/{id}")
    public MenuDTO queryMenu(@PathVariable Long id) {
        return menuService.queryMenu(id);
    }

    @Operation(summary = "根据应用编码查询菜单列表")
    @GetMapping("/menus/{applicationCode}/menu-list")
    public List<MenuDTO> queryMenuByApplicationCode(@PathVariable String applicationCode) {
        return menuService.queryMenuByApplicationCode(applicationCode);
    }

    @Operation(summary = "根据条件查询菜单列表")
    @GetMapping("/menus/page")
    public PageVO<MenuDTO>  queryMenu(@RequestBody MenuQueryDTO params,@RequestParam Integer pageNo, Integer pageSize) {
        return menuService.queryMenu(params, pageNo, pageSize);
    }

    @Operation(summary = "根据权限编码列表获取菜单")
    @GetMapping("/menus/privileges")
    public List<MenuDTO> queryMenuByPrivileges(@RequestParam String[] privileges) {
        return menuService.queryMenuByPrivileges(privileges);
    }

}


