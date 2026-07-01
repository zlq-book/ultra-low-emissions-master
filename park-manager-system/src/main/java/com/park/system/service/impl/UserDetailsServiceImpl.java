package com.park.system.service.impl;

import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.domain.model.LoginUser;
import com.park.common.core.domain.model.MyGrantedAuthority;
import com.park.common.enums.UserStatus;
import com.park.common.exception.user.UserException;
import com.park.common.utils.StringUtils;
import com.park.system.service.SysPermissionService;
import com.park.system.service.ISysUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * 用户验证处理
 *
 * @author park
 */
@Slf4j
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private ISysUserService userService;

    @Autowired
    private SysPermissionService permissionService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser user = userService.selectUserByUserName(username);
        if (StringUtils.isNull(user)) {
            log.info("登录用户：{} 不存在.", username);
            throw new UserException("user.not.exists", username);
        } else if (UserStatus.DELETED.getCode().equals(user.getDelFlag())) {
            log.info("登录用户：{} 已被删除.", username);
            throw new UserException("user.password.delete", username);
        } else if (UserStatus.DISABLE.getCode().equals(user.getStatus())) {
            log.info("登录用户：{} 已被停用.", username);
            throw new UserException("user.blocked", username);
        }

        return createLoginUser(user);
    }

    public UserDetails createLoginUser(SysUser user) {

        Set<String> rolePermission = permissionService.getRolePermission(user);
        rolePermission.add("ROLE_ACTIVITI_USER");
        return new LoginUser()
            .setUserId(user.getUserId())
            .setDeptId(user.getDeptId())
            .setUsername(user.getUserName())
            .setPassword(user.getPassword())
            .setMenuPermissions(permissionService.getMenuPermission(user))
            .setRolePermissions(rolePermission)
            .setAuthorities(Collections.singletonList(new MyGrantedAuthority("ROLE_ACTIVITI_USER")));

    }
}
