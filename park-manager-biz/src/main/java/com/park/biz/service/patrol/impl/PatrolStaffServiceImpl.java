package com.park.biz.service.patrol.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.park.biz.domain.bo.mobile.PatrolUserTaskPointBo;
import com.park.biz.domain.bo.patrol.PatrolStaffAddBo;
import com.park.biz.domain.bo.patrol.PatrolStaffListBo;
import com.park.biz.domain.entity.patrol.PatrolCompany;
import com.park.biz.domain.entity.patrol.PatrolStaff;
import com.park.biz.domain.vo.patrol.PatrolStaffVo;
import com.park.biz.mapper.PatrolCompanyMapper;
import com.park.biz.mapper.PatrolStaffMapper;
import com.park.biz.mapper.PatrolTaskPointMapper;
import com.park.biz.service.patrol.IPatrolStaffService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.*;
import com.park.common.enums.patrol.PatrolStaffTypeEnum;
import com.park.common.enums.patrol.PatrolTaskPointStatusEnum;
import com.park.common.exception.ServiceException;
import com.park.system.domain.bo.SysUserBo;
import com.park.system.mapper.SysRoleMapper;
import com.park.system.mapper.SysUserMapper;
import com.park.system.service.ISysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 巡检公司人员Service业务层处理
 *
 * @author yz
 * @date 2022-01-15
 */
@Service
@RequiredArgsConstructor
public class PatrolStaffServiceImpl extends ServicePlusImpl<PatrolStaffMapper, PatrolStaff, PatrolStaffVo>
    implements IPatrolStaffService {

    private final ISysUserService userService;

    private final PatrolCompanyMapper patrolCompanyMapper;
    private final PatrolTaskPointMapper patrolTaskPointMapper;
    private final SysUserMapper sysUserMapper;
    private final SysRoleMapper sysRoleMapper;

    @Override
    public TableDataInfo<SysUser> queryPageList(PatrolStaffListBo bo, PageQuery pageQuery) {
        //获取巡检公司下巡检人员id
        List<PatrolStaff> staffList = baseMapper.selectList(
            Wrappers.<PatrolStaff>query().lambda()
                .eq(PatrolStaff::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(PatrolStaff::getPatrolCompanyId, bo.getCompanyId())
                .in(bo.getIdList() != null, PatrolStaff::getSysUserId, bo.getIdList())
                .eq(bo.getStaffType() != null, PatrolStaff::getStaffType, bo.getStaffType())
        );
        List<Long> sysUserIdList = staffList.stream().map(patrolStaff -> patrolStaff.getSysUserId())
            .collect(Collectors.toList());
        if (CollectionUtil.isEmpty(sysUserIdList)) {
            return TableDataInfo.build(new ArrayList<>());
        }
        SysUserBo sysUserBo = new SysUserBo();
        sysUserBo.setSearchValue(bo.getSearchValue());
        sysUserBo.setIdList(sysUserIdList);
        Page<SysUser> page = sysUserMapper.selectPageListByBo(pageQuery.build(), sysUserBo);
        return TableDataInfo.build(page);
    }

    @Override
    public List<SysUser> queryList(PatrolStaffListBo bo) {
        //获取巡检公司下巡检人员id
        List<PatrolStaff> staffList = baseMapper.selectList(
            Wrappers.<PatrolStaff>query().lambda()
                .eq(PatrolStaff::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(PatrolStaff::getPatrolCompanyId, bo.getCompanyId())
        );
        List<Long> sysUserIdList = staffList.stream().map(patrolStaff -> patrolStaff.getSysUserId())
            .collect(Collectors.toList());
        if (CollectionUtil.isEmpty(sysUserIdList)) {
            return new ArrayList<>();
        }
        SysUserBo sysUserBo = new SysUserBo();
        sysUserBo.setSearchValue(bo.getSearchValue());
        sysUserBo.setIdList(sysUserIdList);
        return sysUserMapper.selectListByBo(sysUserBo);
    }

    @Override
    public Boolean insertByBo(PatrolStaffAddBo bo) {
        //获取巡检公司信息
        PatrolCompany patrolCompany = patrolCompanyMapper.selectById(bo.getCompanyId());
        if (patrolCompany == null) {
            throw new ServiceException("巡检公司不存在");
        }
        long count = count(new LambdaQueryWrapper<PatrolStaff>()
            .eq(PatrolStaff::getPatrolCompanyId, bo.getCompanyId())
            .eq(PatrolStaff::getSysUserId, bo.getUserId()));
        if (count > 0) {
            throw new ServiceException("该企业下已存在相同的巡检人");
        }

        //新增巡检用户
        PatrolStaff add = new PatrolStaff();
        add.setPatrolCompanyId(patrolCompany.getId());
        add.setPatrolCompanyName(patrolCompany.getCompanyName());
        add.setCompanyId(patrolCompany.getCompanyId());
        List<String> keys = sysRoleMapper.selectRoleKeysByUserId(bo.getUserId());
        if(keys.contains(SysRoleEnum.COMPANY_MANAGER.getCode()) || keys.contains(SysRoleEnum.PATROL_MANAGER.getCode())){
            add.setStaffType(PatrolStaffTypeEnum.MANAGER.getCode());
        }else{
            add.setStaffType(PatrolStaffTypeEnum.STAFF.getCode());
        }
        add.setSysUserId(bo.getUserId());
        boolean flag = save(add);
        return flag;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        ids.forEach(id -> {
            PatrolStaff patrolStaff = baseMapper.selectOne(
                Wrappers.<PatrolStaff>query().lambda()
                    .eq(PatrolStaff::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(PatrolStaff::getSysUserId, id)
            );
            if (patrolStaff == null) {
                throw new ServiceException("巡检人员不存在");
            }
            if (PatrolStaffTypeEnum.MANAGER.getCode().equals(patrolStaff.getStaffType())) {
                throw new ServiceException("管理员无法删除，请变更管理员之后，在进行删除");
            }

            //判断账户下方是否有巡检中的任务
            PatrolUserTaskPointBo patrolUserTaskPointBo = new PatrolUserTaskPointBo();
            patrolUserTaskPointBo.setUserId(id);
            patrolUserTaskPointBo.setPatrolTaskPointStatus(PatrolTaskPointStatusEnum.NOT_PATROL.getCode());
            Integer notPatrolCount = patrolTaskPointMapper.countUserTaskPointList(patrolUserTaskPointBo);
            if (notPatrolCount > 0) {
                throw new ServiceException("用户存在待巡检任务点位");
            }
            patrolUserTaskPointBo.setPatrolTaskPointStatus(PatrolTaskPointStatusEnum.IN_PATROL.getCode());
            Integer inPatrolCount = patrolTaskPointMapper.countUserTaskPointList(patrolUserTaskPointBo);
            if (inPatrolCount > 0) {
                throw new ServiceException("用户存在巡检中任务点位");
            }

            //删除系统用户
//            userService.deleteUserById(id);
            //删除巡检用户
            baseMapper.delete(
                Wrappers.<PatrolStaff>query().lambda()
                    .eq(PatrolStaff::getSysUserId, id)
            );
        });
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void freeze(Long id) {
        SysUser editSysUser = new SysUser();
        editSysUser.setUserId(id);
        editSysUser.setStatus(UserStatus.DISABLE.getCode());
        if (!SqlHelper.retBool(userService.updateUserStatus(editSysUser))) {
            throw new ServiceException("冻结巡检人员失败");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void enable(Long id) {
        //判断巡检公司状态
        PatrolStaff patrolStaff = baseMapper.selectOne(
            Wrappers.<PatrolStaff>query().lambda()
                .eq(PatrolStaff::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(PatrolStaff::getSysUserId, id)
        );
        if (patrolStaff == null) {
            throw new ServiceException("巡检人员不存在");
        }
        PatrolCompany patrolCompany = patrolCompanyMapper.selectById(patrolStaff.getPatrolCompanyId());
        if (YesNoEnum.YES.getCode().equals(patrolCompany.getIsFreeze())) {
            throw new ServiceException("所属巡检公司已冻结");
        }

        SysUser editSysUser = new SysUser();
        editSysUser.setUserId(id);
        editSysUser.setStatus(UserStatus.OK.getCode());
        if (!SqlHelper.retBool(userService.updateUserStatus(editSysUser))) {
            throw new ServiceException("启用巡检人员失败");
        }
    }

    @Override
    public List<SysUser> availablePatrolCompanyManager(Long companyId) {
        List<SysUser> voList;
        if (companyId != null) {
            voList = sysUserMapper.selectList(
                Wrappers.<SysUser>query().lambda()
                    .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(SysUser::getStatus, UserStatus.OK.getCode())
                    .eq(SysUser::getCompanyId, companyId)
                    .eq(SysUser::getCompanyUserType, CompanyUserType.MANAGER.getCode())
            );
        }else{
            List<SysUser> userList = userService.selectUserListByRole(SysRoleEnum.PATROL_MANAGER.getCode());
            voList = userList.stream().filter(user -> {
                    PatrolStaff patrolStaff = baseMapper.selectOne(
                        Wrappers.<PatrolStaff>query().lambda()
                            .eq(PatrolStaff::getDelFlag, DelFlagEnum.OK.getCode())
                            .eq(PatrolStaff::getSysUserId, user.getUserId())
                    );
                    if (patrolStaff == null) {
                        return true;
                    }
                    return false;
                })
                .collect(Collectors.toList());
        }
        return voList;
    }
}
