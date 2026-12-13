package com.itxinfei.pay.user.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.itxinfei.pay.user.api.AuthorizationService;
import com.itxinfei.pay.user.api.dto.authorization.AuthorizationInfoDTO;
import com.itxinfei.pay.user.api.dto.authorization.PrivilegeDTO;
import com.itxinfei.pay.user.api.dto.authorization.PrivilegeTreeDTO;
import com.itxinfei.pay.user.api.dto.authorization.RoleDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.List;
import java.util.Map;


@Tag(name = "统一账号-角色权限", description = "统一账号-角色权限")
@RestController
@Slf4j
public class AuthorizationController {

    @Resource
    private AuthorizationService authService;


    @Operation(summary = "授权，获取某用户在多个租户下的权限信息")
    @GetMapping("/tenants/{username}/privileges")
    public Map<Long, AuthorizationInfoDTO> authorize(@PathVariable String username,@RequestParam Long[] tenantIds) {
        Map<Long, AuthorizationInfoDTO> authorize = authService.authorize(username, tenantIds);
        return authorize;
    }

    @Operation(summary = "查找某租户下，多个角色的权限信息集合")
    @GetMapping("/tenants/{tenantId}/roles/privilege-list")
    public List<PrivilegeDTO> queryPrivilege(@PathVariable Long tenantId,@RequestParam String[] roleCodes) {
        return authService.queryPrivilege(tenantId, roleCodes);
    }

    @Operation(summary = "获取权限组下所有权限")
    @GetMapping("/privilege-groups/{privilegeGroupId}/privilege-list")
    public List<PrivilegeDTO> queryPrivilegeByGroupId(@PathVariable Long privilegeGroupId) {
        return authService.queryPrivilegeByGroupId(privilegeGroupId);
    }

    @Operation(summary = "查找某租户下，多个角色的权限信息集合，并根据权限组组装成为权限树")
    @GetMapping("/tenants/{tenantId}/roles/role-privilege-list")
    public PrivilegeTreeDTO queryPrivilegeTree(@PathVariable Long tenantId,@RequestParam String[] roleCodes) {
        return authService.queryPrivilegeTree(tenantId, roleCodes);
    }

    //////////////////////////////////////////////////角色、权限///////////////////////////////////////////////////
    @Operation(summary = "创建租户内角色（不包含权限）")
    @PostMapping("/tenants/{tenantId}/roles")
    public void createRole(@PathVariable Long tenantId,@RequestBody RoleDTO role) {
        authService.createRole(tenantId, role);
    }

    @Operation(summary = "根据角色编码删除租户内角色，如果有账号绑定该角色，禁止删除")
    @Delete("/tenants/{tenantId}/roles/{roleCode}")
    public void removeRole(@PathVariable Long tenantId,@PathVariable String roleCode) {
        authService.removeRole(tenantId, roleCode);
    }

    @Operation(summary = "修改租户内角色(不包含权限)")
    @PutMapping("/tenants/roles")
    public void modifyRole(@RequestBody RoleDTO role) {
        authService.modifyRole(role);
    }

    @Operation(summary = "角色设置权限(清除+设置)")
    @PutMapping("/tenants/{tenantId}/roles/{roleCode}/privileges")
    public void roleBindPrivilege(@PathVariable Long tenantId,@PathVariable String roleCode,@RequestParam String [] privilegeCodes) {
        authService.roleBindPrivilege(tenantId, roleCode, privilegeCodes);
    }

    @Operation(summary = "查询某租户下角色(不分页，不包含权限)")
    @GetMapping("/tenants/{tenantId}/roles")
    public List<RoleDTO> queryRole(@PathVariable Long tenantId){
        return authService.queryRole(tenantId);
    }

    @Operation(summary = "查根据roleCode获取角色(不包含权限)")
    @GetMapping("/roles/tenants/{tenantId}")
    public List<RoleDTO> queryRole(@PathVariable Long tenantId,@RequestParam String ...roleCodes) {
        return authService.queryRole(tenantId, roleCodes);
    }

    @Operation(summary = "获取租户内的某个角色信息(包含权限信息)")
    @GetMapping("/tenants/{tenantId}/roles/{roleCode}/role-privilege")
    public RoleDTO queryTenantRole(@PathVariable Long tenantId,@PathVariable String roleCode) {
        return authService.queryTenantRole(tenantId, roleCode);
    }

    @Operation(summary = "绑定角色")
    @PostMapping("/bind/tenants/{tenantId}/accounts/{username}/roles")
    public void bindAccountRole(@PathVariable String username,@PathVariable Long tenantId,@RequestParam String [] roleCodes) {
        authService.bindAccountRole(username, tenantId, roleCodes);
    }

    @Operation(summary = "解绑角色")
    @PutMapping("/unbind/tenants/{tenantId}/accounts/{username}/roles")
    public void unbindAccountRole(@PathVariable String username,@PathVariable Long tenantId,@RequestParam String [] roleCodes) {
        authService.unbindAccountRole(username, tenantId, roleCodes);
    }
}


