package com.park.web.controller.system;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.common.config.EncryptProperties;
import com.park.common.constant.Constants;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.entity.SysMenu;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.domain.model.LoginBody;
import com.park.common.core.domain.model.LoginTokenBody;
import com.park.common.exception.user.UserException;
import com.park.common.utils.AESUtils;
import com.park.common.utils.SecurityUtils;
import com.park.common.utils.StringUtils;
import com.park.system.domain.vo.RouterVo;
import com.park.system.service.ISysMenuService;
import com.park.system.service.ISysUserService;
import com.park.system.service.SysLoginService;
import com.park.system.service.SysPermissionService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 登录验证
 *
 * @author Xhao
 */
@Validated
@Api(value = "登录验证控制器", tags = { "登录验证管理" })
@RequiredArgsConstructor
@RestController
public class SysLoginController {

    private final SysLoginService loginService;
    private final ISysMenuService menuService;
    private final ISysUserService userService;
    private final SysPermissionService permissionService;
    private final EncryptProperties encryptProperties;

    @com.park.common.annotation.Encrypt
    @ApiOperation("登录方法")
    @PostMapping("/login")
    public AjaxResult<Map<String, Object>> login(@RequestBody LoginBody loginBody) {
        SysUser sysUser = userService.getOne(
            Wrappers.<SysUser>query().lambda()
                .eq(SysUser::getUserName, loginBody.getUsername())
                .last("LIMIT 1")
        );
        if (StringUtils.isNull(sysUser)) {
            throw new UserException("user.not.exists", loginBody.getUsername());
        }
        Map<String, Object> ajax = new HashMap<>();
        //解密密码
        byte[] decrypt = new byte[0];
        try {
            decrypt = AESUtils.decrypt(loginBody.getPassword().getBytes(), encryptProperties.getKey().getBytes());
            String pwd = new String(decrypt);
            loginBody.setPassword(pwd);
        } catch (Exception e) {
            throw new UserException("user.password.not.match");
        }
        // 生成令牌
        String token = loginService.login(loginBody.getUsername(), loginBody.getPassword(), loginBody.getCode(),
            loginBody.getUuid());
        ajax.put(Constants.TOKEN, token);
        return AjaxResult.success(ajax);
    }

    /**
     * 获取临时Token
     *
     * @return 结果
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取临时Token-要登录30s内有效")
    @PostMapping("/tempToken")
    public AjaxResult<Map<String, Object>> getTempToken() {
        Map<String, Object> ajax = new HashMap<>();
        // 生成令牌
        String token = loginService.getTempToken();
        ajax.put(Constants.TOKEN, token);
        return AjaxResult.success(ajax);
    }

    /**
     * 获取临时Token
     *
     * @return 结果
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("临时token转换为真实token-免登陆")
    @PostMapping("/tempTokenToToken")
    public AjaxResult<Map<String, Object>> exchangeToken(@RequestBody LoginTokenBody loginTokenBody) {
        Map<String, Object> ajax = new HashMap<>();
        // 生成令牌
        String token = loginService.tempToken2Token(loginTokenBody.getTempToken());
        ajax.put(Constants.TOKEN, token);
        return AjaxResult.success(ajax);
    }

    /**
     * 获取用户信息
     *
     * @return 用户信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取用户信息")
    @GetMapping("getInfo")
    public AjaxResult<Map<String, Object>> getInfo() {
        SysUser user = userService.selectUserById(SecurityUtils.getUserId());
        // 角色集合
        Set<String> roles = permissionService.getRolePermission(user);
        // 权限集合
        Set<String> permissions = permissionService.getMenuPermission(user);
        Map<String, Object> ajax = new HashMap<>();
        ajax.put("user", user);
        ajax.put("roles", roles);
        ajax.put("permissions", permissions);
        return AjaxResult.success(ajax);
    }

    /**
     * 获取路由信息
     *
     * @return 路由信息
     */
    @com.park.common.annotation.Encrypt
    @ApiOperation("获取路由信息")
    @GetMapping("getRouters")
    public AjaxResult<List<RouterVo>> getRouters() {
        Long userId = SecurityUtils.getUserId();
        List<SysMenu> menus = menuService.selectMenuTreeByUserId(userId);
        return AjaxResult.success(menuService.buildMenus(menus));
    }
}
