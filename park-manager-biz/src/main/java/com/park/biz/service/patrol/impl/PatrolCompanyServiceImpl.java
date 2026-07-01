package com.park.biz.service.patrol.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.park.activiti.mapper.FlAlarmUserHandleMapper;
import com.park.activiti.mapper.FlReportUserHandleMapper;
import com.park.biz.domain.bo.patrol.PatrolCompanyBo;
import com.park.biz.domain.entity.patrol.*;
import com.park.biz.domain.vo.patrol.PatrolCompanyVo;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.*;
import com.park.biz.service.patrol.IPatrolCompanyService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.UserStatus;
import com.park.common.enums.YesNoEnum;
import com.park.common.enums.patrol.PatrolStaffTypeEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.BizNoUtil;
import com.park.common.utils.StringUtils;
import com.park.system.service.ISysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 巡检公司管理Service业务层处理
 *
 * @author yz
 * @date 2022-01-15
 */
@Service
@RequiredArgsConstructor
public class PatrolCompanyServiceImpl extends ServicePlusImpl<PatrolCompanyMapper, PatrolCompany, PatrolCompanyVo>
    implements IPatrolCompanyService {

    private final ISysUserService userService;
    private final UserManager userManager;

    private final PatrolStaffMapper patrolStaffMapper;
    private final PatrolPlanMapper patrolPlanMapper;
    private final PatrolPlanPointMapper patrolPlanPointMapper;
    private final PatrolTaskMapper patrolTaskMapper;
    private final PatrolTaskPointMapper patrolTaskPointMapper;
    private final FlReportUserHandleMapper flReportUserHandleMapper;
    private final FlAlarmUserHandleMapper flAlarmUserHandleMapper;

    @Override
    public PatrolCompanyVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<PatrolCompanyVo> queryPageList(PatrolCompanyBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PatrolCompany> lqw = buildQueryWrapper(bo);
        Page<PatrolCompanyVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<PatrolCompanyVo> queryList(PatrolCompanyBo bo) {
        LambdaQueryWrapper<PatrolCompany> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<PatrolCompany> buildQueryWrapper(PatrolCompanyBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PatrolCompany> lqw = Wrappers.lambdaQuery();
        //巡检公司筛选
        Long loginUserPatrolCompanyId = userManager.getLoginUserPatrolCompanyId();
        lqw.eq(loginUserPatrolCompanyId != null, PatrolCompany::getId, loginUserPatrolCompanyId);
        lqw.in(bo.getIdList() != null, PatrolCompany::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(PatrolCompany::getCompanyNo, bo.getSearchValue())
                .or().like(PatrolCompany::getCompanyName, bo.getSearchValue())
                .or().like(PatrolCompany::getPrincipalName, bo.getSearchValue())
                .or().like(PatrolCompany::getTrustDeptName, bo.getSearchValue())
            );
        }
        lqw.eq(PatrolCompany::getDelFlag, DelFlagEnum.OK.getCode());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), PatrolCompany::getCompanyName, bo.getCompanyName());
        lqw.eq(bo.getPrincipalId() != null, PatrolCompany::getPrincipalId, bo.getPrincipalId());
        lqw.like(StringUtils.isNotBlank(bo.getPrincipalName()), PatrolCompany::getPrincipalName, bo.getPrincipalName());
        lqw.eq(bo.getPatrolType() != null, PatrolCompany::getPatrolType, bo.getPatrolType());
        lqw.eq(bo.getTrustDeptId() != null, PatrolCompany::getTrustDeptId, bo.getTrustDeptId());
        lqw.eq(bo.getIsFreeze() != null, PatrolCompany::getIsFreeze, bo.getIsFreeze());
        lqw.like(bo.getTrustDeptName() != null, PatrolCompany::getTrustDeptName, bo.getTrustDeptName());
        lqw.ge(bo.getSearchStartTime() != null, PatrolCompany::getCreateTime, bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime() != null, PatrolCompany::getCreateTime, bo.getSearchEndTime());
        return lqw;
    }

    @Override
    public Boolean insertByBo(PatrolCompanyBo bo) {
        PatrolCompany add = BeanUtil.toBean(bo, PatrolCompany.class);
        add.setCompanyNo(BizNoUtil.getPatrolCompanyNo(baseMapper.selectLastNo()));
//        add.setDataSource(PatrolCompanySourceEnum.ARTIFICIAL.getCode());
        add.setIsFreeze(YesNoEnum.NO.getCode());
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        //新增该公司巡检管理员
        PatrolStaff patrolStaff = new PatrolStaff();
        patrolStaff.setPatrolCompanyId(add.getId());
        patrolStaff.setPatrolCompanyName(add.getCompanyName());
        patrolStaff.setCompanyId(add.getCompanyId());
        patrolStaff.setStaffType(PatrolStaffTypeEnum.MANAGER.getCode());
        patrolStaff.setSysUserId(add.getPrincipalId());
        patrolStaffMapper.insert(patrolStaff);
        return flag;
    }

    @Override
    public Boolean updateByBo(PatrolCompanyBo bo) {
        PatrolCompany update = BeanUtil.toBean(bo, PatrolCompany.class);
        validEntityBeforeSave(update);

        boolean flag = updateById(update);

        //修改该巡检公司管理员
        PatrolStaff patrolStaff = patrolStaffMapper.selectOne(
            Wrappers.<PatrolStaff>query().lambda()
                .eq(PatrolStaff::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(PatrolStaff::getPatrolCompanyId, bo.getId())
                .eq(PatrolStaff::getStaffType, PatrolStaffTypeEnum.MANAGER.getCode())
        );
        if (patrolStaff != null) {
            PatrolStaff editPatrolStaff = new PatrolStaff();
            editPatrolStaff.setId(patrolStaff.getId());
            editPatrolStaff.setSysUserId(update.getPrincipalId());
            patrolStaffMapper.updateById(editPatrolStaff);
        }
        return flag;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(PatrolCompany entity) {
        //校验负责人是否已关联公司
        PatrolStaff patrolStaff = patrolStaffMapper.selectOne(
            Wrappers.<PatrolStaff>query().lambda()
                .eq(PatrolStaff::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(PatrolStaff::getSysUserId, entity.getPrincipalId())
        );
        if (entity.getId() == null) {
            if (patrolStaff != null) {
                throw new ServiceException("该负责人已关联巡检公司");
            }
        } else {
            PatrolCompany patrolCompany = baseMapper.selectById(entity.getId());
            if (patrolCompany == null) {
                throw new ServiceException("巡检公司不存在");
            }
            if (patrolCompany.getPrincipalId() == null
                || patrolCompany.getPrincipalId().equals(entity.getPrincipalId())) {
                return;
            }
            //判断原来的巡检公司管理员是否存在流程中的工作流
//            Long flReportUserHandleCount = flReportUserHandleMapper.selectCount(
//                Wrappers.<FlReportUserHandle>query().lambda()
//                    .eq(FlReportUserHandle::getDelFlag, DelFlagEnum.OK.getCode())
//                    .eq(FlReportUserHandle::getUserId, patrolCompany.getPrincipalId())
//                    .in(FlReportUserHandle::getHandleState,
//                        Arrays.asList(HandleState.WAIT.getCode(), HandleState.ASSIGN.getCode()
//                            , HandleState.ALLOT.getCode(), HandleState.DOING.getCode(), HandleState.SUBMIT.getCode()
//                            , HandleState.INFORM.getCode(), HandleState.ARRANGE.getCode()))
//            );
//            Long flAlarmUserHandleCount = flAlarmUserHandleMapper.selectCount(
//                Wrappers.<FlAlarmUserHandle>query().lambda()
//                    .eq(FlAlarmUserHandle::getDelFlag, DelFlagEnum.OK.getCode())
//                    .eq(FlAlarmUserHandle::getUserId, patrolCompany.getPrincipalId())
//                    .in(FlAlarmUserHandle::getHandleState,
//                        Arrays.asList(HandleState.WAIT.getCode(), HandleState.ASSIGN.getCode()
//                            , HandleState.ALLOT.getCode(), HandleState.DOING.getCode(), HandleState.SUBMIT.getCode()
//                            , HandleState.INFORM.getCode(), HandleState.ARRANGE.getCode()))
//            );
//            if (flReportUserHandleCount > 0 || flAlarmUserHandleCount > 0) {
//                throw new ServiceException("当前巡检公司管理员正处理流程中");
//            }
            if (patrolStaff != null) {
                throw new ServiceException("该负责人已关联巡检公司");
            }
        }

    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
        }
        ids.forEach(id -> {
            // 删除巡检人员
            patrolStaffMapper.delete(
                Wrappers.<PatrolStaff>query().lambda()
                    .eq(PatrolStaff::getPatrolCompanyId, id)
            );
            // 删除巡检计划
            patrolPlanMapper.delete(
                Wrappers.<PatrolPlan>query().lambda()
                    .eq(PatrolPlan::getCompanyId, id)
            );
            patrolPlanPointMapper.delete(
                Wrappers.<PatrolPlanPoint>query().lambda()
                    .eq(PatrolPlanPoint::getCompanyId, id)
            );
            // 删除巡检任务
            patrolTaskMapper.delete(
                Wrappers.<PatrolTask>query().lambda()
                    .eq(PatrolTask::getCompanyId, id)
            );
            patrolTaskPointMapper.delete(
                Wrappers.<PatrolTaskPoint>query().lambda()
                    .eq(PatrolTaskPoint::getCompanyId, id)
            );
        });
        return removeByIds(ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void freeze(Long id) {
        PatrolCompany editPatrolCompany = new PatrolCompany();
        editPatrolCompany.setId(id);
        editPatrolCompany.setIsFreeze(YesNoEnum.YES.getCode());
        if (!SqlHelper.retBool(baseMapper.updateById(editPatrolCompany))) {
            throw new ServiceException("冻结巡检公司失败");
        }

        //获取巡检员工
        List<PatrolStaff> staffList = patrolStaffMapper.selectList(
            Wrappers.<PatrolStaff>query().lambda()
                .eq(PatrolStaff::getPatrolCompanyId, id)
        );
        staffList.forEach(patrolStaff -> {
            SysUser editSysUser = new SysUser();
            editSysUser.setUserId(patrolStaff.getSysUserId());
            editSysUser.setStatus(UserStatus.DISABLE.getCode());
            userService.updateUserStatus(editSysUser);
        });
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void enable(Long id) {
        PatrolCompany editPatrolCompany = new PatrolCompany();
        editPatrolCompany.setId(id);
        editPatrolCompany.setIsFreeze(YesNoEnum.NO.getCode());
        if (!SqlHelper.retBool(baseMapper.updateById(editPatrolCompany))) {
            throw new ServiceException("启用巡检公司失败");
        }
    }
}
