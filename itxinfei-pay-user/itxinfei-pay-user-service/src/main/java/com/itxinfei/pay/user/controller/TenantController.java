package com.itxinfei.pay.user.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.itxinfei.pay.common.domain.PageVO;
import com.itxinfei.pay.user.api.TenantService;
import com.itxinfei.pay.user.api.dto.resource.ApplicationDTO;
import com.itxinfei.pay.user.api.dto.tenant.*;
import com.itxinfei.pay.common.domain.RestResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.List;


@Tag(name = "统一账号-租户、套餐、账号相关")
@RestController
@Slf4j
public class TenantController {

    @Resource
    private TenantService tenantService;

    @Operation(summary = "创建租户")
    @PostMapping("/tenants")
    public TenantDTO createTenantAndInit(@RequestBody CreateTenantRequestDTO createTenantRequest) {
        TenantDTO tenant = tenantService.createTenantAndAccount(createTenantRequest);
        return tenant;
    }

    @Operation(summary = "创建租户并关联账号")
    @PostMapping("/tenantRelateAccount")
    public TenantDTO createTenantRelateAccount(@RequestBody CreateTenantRequestDTO createTenantRequest) {
        return tenantService.createTenantRelateAccount(createTenantRequest);
    }


    @Operation(summary = "获取租户信息")
    @GetMapping("/tenants/{id}")
    public TenantDTO getTenant(@PathVariable Long id) {
        return tenantService.getTenant(id);
    }

    @Operation(summary = "检索租户")
    @GetMapping("/tenants/page")
    public PageVO<TenantDTO> queryTenants(@RequestBody TenantQueryDTO tenantQuery,@RequestParam Integer pageNo, Integer pageSize,@RequestParam String sortBy,@RequestParam String order) {
        return tenantService.queryTenants(tenantQuery, pageNo, pageSize, sortBy, order);
    }

    @Operation(summary = "查询某租户类型的套餐列表(不包含初始化套餐)")
    @GetMapping("/bundles/tenant-types/{tenantType}/bundle-list")
    public List<BundleDTO> queryBundleByTenantType(@PathVariable String tenantType) {
        return tenantService.queryBundleByTenantType(tenantType);
    }

    ////////////////////套餐管理start//////////////
    @Operation(summary = "获取某套餐信息")
    @GetMapping("/bundles/{bundleCode}")
    public BundleDTO getBundle(@PathVariable String bundleCode){
        return tenantService.getBundle(bundleCode);
    }

    @Operation(summary = "查询所有套餐")
    @GetMapping("/bundles/bundle-list")
    public List<BundleDTO> queryAllBundle(){
        return tenantService.queryAllBundle();
    }

    @Operation(summary = "切换租户套餐")
    @PutMapping("/tenants/{tenantId}/bundles/{bundleCode}")
    public void changeBundle(@PathVariable Long tenantId,@PathVariable String bundleCode) {
        tenantService.changeBundle(tenantId, bundleCode);
    }

    @Operation(summary = "初始化租户套餐")
    @PostMapping("/tenants/{tenantId}/bundles/{bundleCode}")
    public void initBundle(@PathVariable Long tenantId,@PathVariable String bundleCode) {
        tenantService.initBundle(tenantId, bundleCode);
    }



    @Operation(summary = "新增套餐")
    @PostMapping("/bundles")
    public void createBundle(@RequestBody BundleDTO bundleDTO) {
        tenantService.createBundle(bundleDTO);
    }

    @Operation(summary = "更新套餐")
    @PutMapping("/bundles")
    public void modifyBundle(@RequestBody BundleDTO bundleDTO) {
        tenantService.modifyBundle(bundleDTO);
    }
    ////////////////////套餐管理end/////////////////////







    @Operation(summary = "创建账号")
    @PostMapping("/accounts")
    public AccountDTO createAccount(@RequestBody CreateAccountRequestDTO createAccountRequest) {
        return tenantService.createAccount(createAccountRequest);
    }


    @Operation(summary = "创建账号")
    @PostMapping("/accounts/password")
    public Boolean createAccount(@RequestBody ChangeAccountPwdDTO accountPwdRequest) {
        return tenantService.accountPassword(accountPwdRequest);
    }


    @Operation(summary = "创建账号并绑定至某租户")
    @PostMapping("/accounts/tenants/{tenantId}")
    public void createAccountInTenant(@RequestBody CreateAccountRequestDTO createAccountRequest,@RequestParam Long tenantId) {
        tenantService.createAccountInTenant(createAccountRequest,tenantId);
    }

    @Operation(summary = "将已存在账号，加入到某租户")
    @PostMapping("/bind/accounts/{username}/tenants/{tenantId}")
    public void bindTenant(@PathVariable Long tenantId,@PathVariable String username) {
        tenantService.bindTenant(tenantId, username);
    }

    @Operation(summary = "将某账号从租户内移除，租户管理员不可移除")
    @Delete("/unbind/accounts/{username}/tenants/{tenantId}")
    public void unbindTenant(@PathVariable Long tenantId,@PathVariable String username) {
        tenantService.unbindTenant(tenantId, username);
    }

    @Operation(summary = "根据用户名判断账号是否存在")
    @GetMapping("/exist/accounts/name/{username}")
    public boolean isExistAccountByUsername(@PathVariable String username) {
        return tenantService.isExistAccountByUsername(username);
    }

    @Operation(summary = "根据手机号判断账号是否存在")
    @GetMapping("/exist/accounts/mobile/{mobile}")
    public boolean isExistAccountByMobile(@PathVariable String mobile) {
        return tenantService.isExistAccountByMobile(mobile);
    }

    @Operation(summary = "根据用户名获取账号信息")
    @GetMapping("/account-information/name/{username}")
    public AccountDTO getAccountByUsername(@PathVariable String username) {
        return tenantService.getAccountByUsername(username);
    }

    @Operation(summary = "根据手机号获取账号信息")
    @GetMapping("/accounts-information/mobile/{mobile}")
    public AccountDTO getAccountByMobile(@PathVariable String mobile) {
        return tenantService.getAccountByMobile(mobile);
    }


    @Operation(summary = "根据用户名判断账号是否在某租户内")
    @GetMapping("/exist/accounts/{username}/tenants/{tenantId}")
    public boolean isExistAccountInTenantByUsername(@PathVariable Long tenantId,@PathVariable String username) {
        return tenantService.isExistAccountInTenantByUsername(tenantId, username);
    }

    @Operation(summary = "根据手机号判断账号是否在某租户内")
    @GetMapping("/exist/accounts/tenants/{tenantId}/mobiles/{mobile}")
    public boolean isExistAccountInTenantByMobile(@PathVariable Long tenantId,@PathVariable String mobile) {
        return tenantService.isExistAccountInTenantByMobile(tenantId, mobile);
    }

    @Operation(summary = "检索账号")
    @GetMapping("/accounts/page")
    public PageVO<AccountDTO> queryAccount(@RequestBody AccountQueryDTO accountQuery,@RequestParam Integer pageNo, Integer pageSize,@RequestParam String sortBy,@RequestParam String order) {
        return tenantService.queryAccount(accountQuery, pageNo, pageSize, sortBy, order);
    }

    @Operation(summary = "查询某账号所属租户列表")
    @GetMapping("/accounts/tenant-list/{username}")
    public List<TenantDTO> queryAccountInTenant(@PathVariable String username) {
        return tenantService.queryAccountInTenant(username);
    }

    @Operation(summary = "发送短信验证码")
    @GetMapping("/getMessage")
    public String sendMessage(@RequestParam String phone){
        return tenantService.sendMessage(phone);
    }

    @Operation(summary = "用户认证")
    @GetMapping("/authentication")
    public AccountDTO authentication(@RequestBody AuthenticationInfo authenticationInfo) {
        return tenantService.authentication(authenticationInfo);
    }

    @Operation(summary = "用户登录")
    @GetMapping("/login")
    public LoginInfoDTO login(@RequestBody LoginRequestDTO loginRequest) {
        //输出登录请求数据
        System.out.println(loginRequest.toString());
        return tenantService.login(loginRequest);
    }

    @Operation(summary = "根据接入客户端获取应用")
    @GetMapping("/apps/{clientId}")
    public ApplicationDTO getApplicationDTOByClientId(@PathVariable String clientId) {
        return tenantService.getApplicationDTOByClientId(clientId);
    }


}


