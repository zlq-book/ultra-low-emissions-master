package com.park.biz.manager;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.patrol.PatrolStaff;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.PatrolStaffMapper;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.domain.model.LoginUser;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.SysRoleEnum;
import com.park.common.utils.SecurityUtils;
import com.park.framework.web.service.PermissionService;
import com.park.system.mapper.SysUserMapper;
import com.park.system.service.ISysUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @Description: 用户服务
 * @Author: park
 * @Date: 2022/1/11
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserManager {

    private final PermissionService permissionService;
    private final ISysUserService userService;

    private final CompanyMapper companyMapper;
    private final PatrolStaffMapper patrolStaffMapper;
    private final SysUserMapper sysUserMapper;

    /**
     * 获取登录用户所属企业id
     * 非企业用户返回null
     *
     * @return
     */
    public Long getLoginUserCompanyId() {
        try {
            LoginUser loginUser = SecurityUtils.getLoginUser();
            if (permissionService.hasRole(SysRoleEnum.ADMIN.getCode())) {
                return null;
            }
            //登录用户是否为企业角色
            if (!permissionService.hasRole(SysRoleEnum.COMPANY_MANAGER.getCode())
                && !permissionService.hasRole(SysRoleEnum.COMPANY_STAFF.getCode())) {
                return null;
            }
            //企业管理员
            if (permissionService.hasRole(SysRoleEnum.COMPANY_MANAGER.getCode())) {
                SysUser user = sysUserMapper.selectOne(
                    Wrappers.<SysUser>query().lambda()
                        .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(SysUser::getUserId, loginUser.getUserId())
                );
                return user != null ? user.getCompanyId() : null;
            }
            //企业员工
            if (permissionService.hasRole(SysRoleEnum.COMPANY_STAFF.getCode())) {
                //获取所属巡检公司
                PatrolStaff patrolStaff = patrolStaffMapper.selectOne(
                    Wrappers.<PatrolStaff>query().lambda()
                        .eq(PatrolStaff::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(PatrolStaff::getSysUserId, loginUser.getUserId())
                );
                return patrolStaff != null ? patrolStaff.getCompanyId() : null;
            }
        } catch (Exception e) {
            log.error("获取登录用户所属企业id，异常", e);
        }
        return null;
    }

    /**
     * 获取登录用户所属巡检公司id
     * 非巡检公司用户返回null
     *
     * @return
     */
    public Long getLoginUserPatrolCompanyId() {
        try {
            LoginUser loginUser = SecurityUtils.getLoginUser();
            if (permissionService.hasRole(SysRoleEnum.ADMIN.getCode())) {
                return null;
            }
            //登录用户是否为巡检角色或者企业角色
            if (!permissionService.hasRole(SysRoleEnum.PATROL_MANAGER.getCode())
                && !permissionService.hasRole(SysRoleEnum.PATROL_STAFF.getCode())
                && !permissionService.hasRole(SysRoleEnum.COMPANY_MANAGER.getCode())
                && !permissionService.hasRole(SysRoleEnum.COMPANY_STAFF.getCode())) {
                return null;
            }
            //获取所属巡检公司
            PatrolStaff patrolStaff = patrolStaffMapper.selectOne(
                Wrappers.<PatrolStaff>query().lambda()
                    .eq(PatrolStaff::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(PatrolStaff::getSysUserId, loginUser.getUserId())
            );
            if (patrolStaff == null) {
                return null;
            }
            return patrolStaff.getPatrolCompanyId();
        } catch (Exception e) {
            log.error("获取登录用户所属巡检公司id，异常", e);
        }
        return null;
    }

    /**
     * 查询未绑定的企业管理用户
     */
    public List<SysUser> unboundCompanyManagerUser(Long companyId) {
        List<SysUser> sysUserList = userService.selectUserListByRole(SysRoleEnum.COMPANY_MANAGER.getCode());
        List<SysUser> voList = sysUserList.stream().filter(sysUser -> {
            //判断是否绑定企业
            List<Company> companyList = companyMapper.selectList(
                Wrappers.<Company>query().lambda()
                    .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(Company::getManageUserId, sysUser.getUserId())
            );
            if (CollectionUtil.isEmpty(companyList)) {
                return true;
            }
            return false;
        }).collect(Collectors.toList());
        if (companyId != null) {
            //手动填充当前企业管理员
            Company company = companyMapper.selectById(companyId);
            if (company.getManageUserId() != null) {
                SysUser sysUser = userService.selectUserById(company.getManageUserId());
                if (sysUser != null && !voList.stream()
                    .anyMatch(user -> user.getUserId().equals(sysUser.getUserId()))) {
                    voList.add(sysUser);
                }
            }
        }
        return voList;
    }

}
