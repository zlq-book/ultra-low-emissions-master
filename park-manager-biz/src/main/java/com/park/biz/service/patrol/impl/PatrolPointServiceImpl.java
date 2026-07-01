package com.park.biz.service.patrol.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.park.common.enums.PointTypeEnum;
import com.park.common.enums.patrol.*;
import com.park.common.utils.StringUtils;

import com.park.biz.domain.vo.patrol.PatrolTaskVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.activiti.domain.dto.ReportModuleFlowParam;
import com.park.activiti.service.ReportModuleStartFlowService;
import com.park.biz.domain.bo.mobile.PatrolFinishBo;
import com.park.biz.domain.bo.mobile.PatrolPointIsInRangeBo;
import com.park.biz.domain.bo.mobile.PatrolStartBo;
import com.park.biz.domain.bo.mobile.PatrolUserTaskPointBo;
import com.park.biz.domain.entity.patrol.PatrolTask;
import com.park.biz.domain.entity.patrol.PatrolTaskPoint;
import com.park.biz.domain.vo.PointVo;
import com.park.biz.domain.vo.patrol.PatrolTaskPointVo;
import com.park.biz.manager.PointManager;
import com.park.biz.mapper.CompanyEpFacilityMapper;
import com.park.biz.mapper.DrainDeviceMapper;
import com.park.biz.mapper.DrainIntoRiverArchivesMapper;
import com.park.biz.mapper.DrainPipeNetworkArchivesMapper;
import com.park.biz.mapper.DrainPumpStationArchivesMapper;
import com.park.biz.mapper.DrainRainSewageWellArchivesMapper;
import com.park.biz.mapper.PatrolCompanyMapper;
import com.park.biz.mapper.PatrolPlanMapper;
import com.park.biz.mapper.PatrolTaskMapper;
import com.park.biz.mapper.PatrolTaskPointMapper;
import com.park.biz.service.patrol.PatrolPointService;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.SysConfigConstants;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.model.LoginUser;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.service.ConfigService;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.SysRoleEnum;
import com.park.common.enums.eventCenter.ProblemSourceEnum;
import com.park.common.enums.eventCenter.ProblemTableTypeEnum;
import com.park.common.enums.eventCenter.ProblemType;
import com.park.common.exception.ServiceException;
import com.park.common.utils.DateUtils;
import com.park.common.utils.DistanceUtil;
import com.park.common.utils.SecurityUtils;
import com.park.framework.web.service.PermissionService;

import cn.hutool.core.collection.CollectionUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 巡检点位Service业务层处理
 *
 * @author yz
 * @date 2022-01-15
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PatrolPointServiceImpl implements PatrolPointService {

    private final PermissionService permissionService;
    private final ConfigService configService;
    private final ReportModuleStartFlowService reportModuleStartFlowService;
    private final PointManager pointManager;

    private final PatrolCompanyMapper patrolCompanyMapper;
    private final PatrolPlanMapper patrolPlanMapper;
    private final PatrolTaskMapper patrolTaskMapper;
    private final PatrolTaskPointMapper patrolTaskPointMapper;
    private final CompanyEpFacilityMapper companyEpFacilityMapper;
    private final DrainPipeNetworkArchivesMapper drainPipeNetworkArchivesMapper;
    private final DrainIntoRiverArchivesMapper drainIntoRiverArchivesMapper;
    private final DrainRainSewageWellArchivesMapper drainRainSewageWellArchivesMapper;
    private final DrainPumpStationArchivesMapper drainPumpStationArchivesMapper;
    private final DrainDeviceMapper drainDeviceMapper;

    @Override
    public TableDataInfo<PatrolTaskPointVo> userTaskPointList(PatrolUserTaskPointBo bo,
        PageQuery pageQuery) {
        //登录用户是否为巡检角色
        if (!permissionService.hasRole(SysRoleEnum.PATROL_STAFF.getCode()) &&
            !permissionService.hasRole(SysRoleEnum.COMPANY_STAFF.getCode()) &&
            !permissionService.hasRole(SysRoleEnum.PATROL_MANAGER.getCode()) &&
            !permissionService.hasRole(SysRoleEnum.COMPANY_MANAGER.getCode())) {
            throw new ServiceException("无权访问点位数据");
        }
        LoginUser loginUser = SecurityUtils.getLoginUser();
        bo.setUserId(loginUser.getUserId());
        Page<PatrolTaskPointVo> page = patrolTaskPointMapper.selectPageUserTaskPointList(
            pageQuery.build(), bo);
        return TableDataInfo.build(page);
    }

    private PatrolTaskPointVo convertToPatrolTaskPointVo(PatrolTaskPointVo data) {
        if (data == null) {
            return null;
        }
        try {
            data.setPatrolRate(patrolPlanMapper.selectById(data.getPlanId()).getPatrolRate());
        } catch (Exception e) {
            log.error("PatrolTaskPointVo，转换异常", e);
        }
        return data;
    }

    @Override
    public PatrolTaskPointVo userTaskPointInfo(Long id) {
        PatrolTaskPointVo vo = patrolTaskPointMapper.selectVoById(id, PatrolTaskPointVo.class);
        return convertToPatrolTaskPointVo(vo);
    }

    @Override
    public PatrolTaskVo taskPointInfo(Long id) {
        LambdaQueryWrapper<PatrolTask> taskWrapper = Wrappers.lambdaQuery();
        taskWrapper.eq(StringUtils.isNotNull(id),PatrolTask::getId,id);
        PatrolTaskVo patrolTaskVo = patrolTaskMapper.selectVoOne(taskWrapper, PatrolTaskVo.class);
        if (patrolTaskVo != null && StringUtils.isNotEmpty(patrolTaskVo.getId())){
            LambdaQueryWrapper<PatrolTaskPoint> pointkWrapper = Wrappers.lambdaQuery();
            pointkWrapper.eq(PatrolTaskPoint::getTaskId,patrolTaskVo.getId());
            List<PatrolTaskPointVo> patrolTaskPointVos = patrolTaskPointMapper.selectVoList(pointkWrapper, PatrolTaskPointVo.class);
            patrolTaskPointVos.forEach( p->{
                String desc = PointTypeEnum.getDesc(p.getPointType());
                p.setPointTypeDesc(desc);
            });
            if (!patrolTaskPointVos.isEmpty()){
                patrolTaskVo.setTaskPointList(patrolTaskPointVos);
            }
        }
        return patrolTaskVo;
    }

    @Override
    public TableDataInfo<PointVo> pointList(String searchValue, Long patrolCompanyId, Integer pointType,
        PageQuery pageQuery) {
        return pointManager.pointPageList(pointType, searchValue, patrolCompanyId, pageQuery);
    }

    @Override
    public Boolean isInPointRange(PatrolPointIsInRangeBo bo) {
        try {
            String patrolPointDistance = configService.getConfigValue(
                SysConfigConstants.PATROL_POINT_DISTANCE);
            if (bo.getPointLatitudeEnd() == null || bo.getPointLongitudeEnd() == null) {
                double distance = DistanceUtil.computeDistance(
                    bo.getLatitude().doubleValue(), bo.getLongitude().doubleValue(),
                    bo.getPointLatitude().doubleValue(), bo.getPointLongitude().doubleValue());
                if (distance <= Double.valueOf(patrolPointDistance)) {
                    return true;
                }
            } else {
                //管网档案点位
                //获取半径
                double diameter = DistanceUtil.computeDistance(
                    bo.getPointLatitudeEnd().doubleValue(), bo.getPointLongitudeEnd().doubleValue(),
                    bo.getPointLatitude().doubleValue(), bo.getPointLongitude().doubleValue());
                double radius = diameter / 2;
                //获取圆心经纬度
                double lng = BigDecimal.valueOf(bo.getPointLongitude().doubleValue()
                        + bo.getPointLongitudeEnd().doubleValue())
                    .divide(BigDecimal.valueOf(2), 6, RoundingMode.HALF_UP)
                    .doubleValue();
                double lat = BigDecimal.valueOf(bo.getPointLatitude().doubleValue()
                        + bo.getPointLatitudeEnd().doubleValue())
                    .divide(BigDecimal.valueOf(2), 6, RoundingMode.HALF_UP)
                    .doubleValue();
                //计算用户距离圆心距离
                double distance = DistanceUtil.computeDistance(
                    bo.getLatitude().doubleValue(), bo.getLongitude().doubleValue(),
                    lat, lng);
                if ((distance - radius) <= Double.valueOf(patrolPointDistance)) {
                    return true;
                }
            }
        } catch (Exception e) {
            log.error("判断是否处于点位范围内，异常", e);
        }
        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PatrolTaskPointVo startPatrol(PatrolStartBo bo) {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        //校验信息
        PatrolTaskPoint patrolTaskPoint = patrolTaskPointMapper.selectById(bo.getId());
        if (patrolTaskPoint == null) {
            throw new ServiceException("无此任务点位");
        }
        PatrolTask patrolTask = patrolTaskMapper.selectById(patrolTaskPoint.getTaskId());
        if (patrolTask == null) {
            throw new ServiceException("无此任务");
        }
        if (!PatrolTaskStatusEnum.NORMAL.getCode().equals(patrolTask.getTaskStatus())
            || (!PatrolStatusEnum.NOT_PATROL.getCode().equals(patrolTask.getPatrolStatus())
            && !PatrolStatusEnum.IN_PATROL.getCode().equals(patrolTask.getPatrolStatus()))) {
            throw new ServiceException("任务状态无效");
        }
        if (!PatrolTaskPointStatusEnum.NOT_PATROL.getCode()
            .equals(patrolTaskPoint.getPatrolTaskPointStatus())) {
            throw new ServiceException("任务点位状态无效");
        }
        //判断距离
        PatrolPointIsInRangeBo isInRangeBo = new PatrolPointIsInRangeBo();
        isInRangeBo.setLatitude(bo.getLatitude());
        isInRangeBo.setLongitude(bo.getLongitude());
        isInRangeBo.setPointLatitude(patrolTaskPoint.getPointLatitude());
        isInRangeBo.setPointLongitude(patrolTaskPoint.getPointLongitude());
        isInRangeBo.setPointLatitudeEnd(patrolTaskPoint.getPointLatitudeEnd());
        isInRangeBo.setPointLongitudeEnd(patrolTaskPoint.getPointLongitudeEnd());
        if (isInPointRange(isInRangeBo) == false) {
            throw new ServiceException("未到达点位范围");
        }

        //更新任务信息
        PatrolTask editPatrolTask = new PatrolTask();
        editPatrolTask.setId(patrolTask.getId());
        editPatrolTask.setPatrolStatus(PatrolStatusEnum.IN_PATROL.getCode());
        patrolTaskMapper.updateById(editPatrolTask);
        //更新任务点位信息
        PatrolTaskPoint editPatrolTaskPoint = new PatrolTaskPoint();
        editPatrolTaskPoint.setId(patrolTaskPoint.getId());
        editPatrolTaskPoint.setPatrolTaskPointStatus(PatrolTaskPointStatusEnum.IN_PATROL.getCode());
        editPatrolTaskPoint.setRealExecutorId(loginUser.getUserId());
        editPatrolTaskPoint.setRealExecutorName(loginUser.getUsername());
        patrolTaskPointMapper.updateById(editPatrolTaskPoint);

        //返回信息
        PatrolTaskPointVo vo = patrolTaskPointMapper.selectVoById(bo.getId(), PatrolTaskPointVo.class);
        return convertToPatrolTaskPointVo(vo);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean finishPatrolTask(Long id) {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        //校验信息
        PatrolTask patrolTask = patrolTaskMapper.selectById(id);
        if (patrolTask == null) {
            throw new ServiceException("无此任务");
        }
        if (!PatrolTaskStatusEnum.NORMAL.getCode().equals(patrolTask.getTaskStatus())) {
            throw new ServiceException("任务状态无效");
        }
        //判断任务下全部点位是否巡检
        List<PatrolTaskPoint> noPatrolTaskPointList = patrolTaskPointMapper.selectList(
            Wrappers.<PatrolTaskPoint>query().lambda()
                .eq(PatrolTaskPoint::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(PatrolTaskPoint::getTaskId, patrolTask.getId())
                .in(PatrolTaskPoint::getPatrolTaskPointStatus,
                    Arrays.asList(PatrolTaskPointStatusEnum.NOT_PATROL.getCode(),
                        PatrolTaskPointStatusEnum.IN_PATROL.getCode()))
        );
        if (CollectionUtil.isEmpty(noPatrolTaskPointList)) {
            //更新任务信息
            PatrolTask editPatrolTask = new PatrolTask();
            editPatrolTask.setId(patrolTask.getId());
            editPatrolTask.setPatrolStatus(PatrolStatusEnum.INSPECTED.getCode());
            editPatrolTask.setVerifyStatus(1);
            patrolTaskMapper.updateById(editPatrolTask);
            return true;
        }else {
            return false;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long finishPatrol(PatrolFinishBo bo) {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        //校验信息
        PatrolTaskPoint patrolTaskPoint = patrolTaskPointMapper.selectById(bo.getId());
        if (patrolTaskPoint == null) {
            throw new ServiceException("无此任务点位");
        }
        PatrolTask patrolTask = patrolTaskMapper.selectById(patrolTaskPoint.getTaskId());
        if (patrolTask == null) {
            throw new ServiceException("无此任务");
        }
        if (!PatrolTaskStatusEnum.NORMAL.getCode().equals(patrolTask.getTaskStatus())
            || !PatrolStatusEnum.IN_PATROL.getCode().equals(patrolTask.getPatrolStatus())) {
            throw new ServiceException("任务状态无效");
        }
        if (!PatrolTaskPointStatusEnum.IN_PATROL.getCode()
            .equals(patrolTaskPoint.getPatrolTaskPointStatus())) {
            throw new ServiceException("任务点位状态无效");
        }
        if (!patrolTaskPoint.getRealExecutorId().equals(loginUser.getUserId())) {
            throw new ServiceException("该任务点位已被其他用户巡检");
        }
        //判断距离
        PatrolPointIsInRangeBo isInRangeBo = new PatrolPointIsInRangeBo();
        isInRangeBo.setLatitude(bo.getLatitude());
        isInRangeBo.setLongitude(bo.getLongitude());
        isInRangeBo.setPointLatitude(patrolTaskPoint.getPointLatitude());
        isInRangeBo.setPointLongitude(patrolTaskPoint.getPointLongitude());
        isInRangeBo.setPointLatitudeEnd(patrolTaskPoint.getPointLatitudeEnd());
        isInRangeBo.setPointLongitudeEnd(patrolTaskPoint.getPointLongitudeEnd());
        if (isInPointRange(isInRangeBo) == false) {
            throw new ServiceException("未到达点位范围");
        }

        //更新任务点位信息
        PatrolTaskPoint editPatrolTaskPoint = new PatrolTaskPoint();
        editPatrolTaskPoint.setId(patrolTaskPoint.getId());
        editPatrolTaskPoint.setPatrolTaskPointStatus(PatrolTaskPointStatusEnum.INSPECTED.getCode());
        editPatrolTaskPoint.setPatrolStatus(bo.getPatrolStatus());
        editPatrolTaskPoint.setPatrolRemark(bo.getPatrolRemark());
        editPatrolTaskPoint.setPatrolImg(bo.getPatrolImg());
        editPatrolTaskPoint.setPatrolTime(DateUtils.getNowDate());
        patrolTaskPointMapper.updateById(editPatrolTaskPoint);

        //判断任务下全部点位是否巡检
        List<PatrolTaskPoint> noPatrolTaskPointList = patrolTaskPointMapper.selectList(
            Wrappers.<PatrolTaskPoint>query().lambda()
                .eq(PatrolTaskPoint::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(PatrolTaskPoint::getTaskId, patrolTask.getId())
                .in(PatrolTaskPoint::getPatrolTaskPointStatus,
                    Arrays.asList(PatrolTaskPointStatusEnum.NOT_PATROL.getCode(),
                        PatrolTaskPointStatusEnum.IN_PATROL.getCode()))
        );
        if (CollectionUtil.isEmpty(noPatrolTaskPointList)) {
            //更新任务信息
            PatrolTask editPatrolTask = new PatrolTask();
            editPatrolTask.setId(patrolTask.getId());
            editPatrolTask.setPatrolStatus(PatrolStatusEnum.INSPECTED.getCode());
            patrolTaskMapper.updateById(editPatrolTask);
        }

        if (PatrolFacilityStatusEnum.ABNORMAL.getCode().equals(bo.getPatrolStatus())) {
            //更新任务信息
            PatrolTask editPatrolTask = new PatrolTask();
            editPatrolTask.setId(patrolTask.getId());
            editPatrolTask.setTaskCondition(PatrolTaskConditionEnum.ABNORMAL.getCode());
            patrolTaskMapper.updateById(editPatrolTask);

            //启动流程1
            ReportModuleFlowParam reportModuleFlowParam = new ReportModuleFlowParam();
            reportModuleFlowParam.setProblemPlace(patrolTaskPoint.getPointLocation());
            reportModuleFlowParam.setProblemType(ProblemType.ABNORMAL_INSPECTION.getCode());
            reportModuleFlowParam.setProblemDescribe(bo.getPatrolRemark());
            reportModuleFlowParam.setImage(bo.getPatrolImg());
            //            reportModuleFlowParam.setReportId(loginUser.getUserId());
            reportModuleFlowParam.setReportTime(DateUtils.getNowDate());
            reportModuleFlowParam.setProblemSource(ProblemSourceEnum.PATROL_FACILITY_ABNORMAL.getCode());
            reportModuleFlowParam.setTableType(ProblemTableTypeEnum.PATROL_TASK_POINT.getCode());
            reportModuleFlowParam.setTableId(patrolTaskPoint.getId());
            reportModuleFlowParam.setPointSerialNumber(patrolTaskPoint.getPointNo());
            reportModuleFlowParam.setPointName(patrolTaskPoint.getPointName());
            reportModuleFlowParam.setPointPlace(patrolTaskPoint.getPointLocation());
            reportModuleFlowParam.setPointMark(ProblemSourceEnum.PATROL_FACILITY_ABNORMAL.getDesc());
            reportModuleFlowParam.setPointType(patrolTaskPoint.getPointType());
            reportModuleFlowParam.setFlowId(FlowConstants.FLOW_ONE_ID);
            reportModuleFlowParam.setPointLongitude(patrolTaskPoint.getPointLongitude());
            reportModuleFlowParam.setPointLatitude(patrolTaskPoint.getPointLatitude());
            reportModuleFlowParam.setPointLongitudeEnd(patrolTaskPoint.getPointLongitudeEnd());
            reportModuleFlowParam.setPointLatitudeEnd(patrolTaskPoint.getPointLatitudeEnd());
            reportModuleStartFlowService.startFlow(reportModuleFlowParam);
        }

        //返回信息
        return patrolTaskPoint.getId();
    }

    @Override
    public TableDataInfo<PointVo> userPointList(PageQuery pageQuery) {
        //登录用户是否为巡检角色
        if (!permissionService.hasRole(SysRoleEnum.PATROL_STAFF.getCode()) &&
            !permissionService.hasRole(SysRoleEnum.COMPANY_STAFF.getCode())&&
            !permissionService.hasRole(SysRoleEnum.PATROL_MANAGER.getCode()) &&
            !permissionService.hasRole(SysRoleEnum.COMPANY_MANAGER.getCode())) {
            throw new ServiceException("无权访问点位数据");
        }

        LoginUser loginUser = SecurityUtils.getLoginUser();
        PatrolUserTaskPointBo bo = new PatrolUserTaskPointBo();
        bo.setUserId(loginUser.getUserId());
        Page<PointVo> page = patrolTaskPointMapper.selectPageUserTaskPointListGroupPointNo(
            pageQuery.build(), bo);
        return TableDataInfo.build(page);
    }
}
