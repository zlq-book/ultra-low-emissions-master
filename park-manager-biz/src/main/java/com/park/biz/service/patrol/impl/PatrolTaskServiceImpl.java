package com.park.biz.service.patrol.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.activiti.service.ReportModuleStartFlowService;
import com.park.biz.domain.bo.patrol.PatrolTaskBo;
import com.park.biz.domain.entity.patrol.PatrolPlan;
import com.park.biz.domain.entity.patrol.PatrolTask;
import com.park.biz.domain.entity.patrol.PatrolTaskPoint;
import com.park.biz.domain.vo.patrol.PatrolNumsVo;
import com.park.biz.domain.vo.patrol.PatrolTaskPointVo;
import com.park.biz.domain.vo.patrol.PatrolTaskVo;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.PatrolPlanMapper;
import com.park.biz.mapper.PatrolStaffMapper;
import com.park.biz.mapper.PatrolTaskMapper;
import com.park.biz.mapper.PatrolTaskPointMapper;
import com.park.biz.service.patrol.IPatrolTaskService;
import com.park.common.config.MessagesConfig;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.YesNoEnum;
import com.park.common.enums.patrol.*;
import com.park.common.exception.ServiceException;
import com.park.common.utils.DateUtils;
import com.park.common.utils.SendMessagesHuaWeiUtils;
import com.park.common.utils.StringUtils;
import com.park.framework.web.service.PermissionService;
import com.park.system.domain.bo.SysMessagesBo;
import com.park.system.mapper.SysUserMapper;
import com.park.system.service.ISysMessagesService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 巡检任务管理Service业务层处理
 *
 * @author yz
 * @date 2022-01-15
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PatrolTaskServiceImpl extends ServicePlusImpl<PatrolTaskMapper, PatrolTask, PatrolTaskVo>
    implements IPatrolTaskService {

    private final PermissionService permissionService;
    private final SysUserMapper sysUserMapper;
    private final ReportModuleStartFlowService reportModuleStartFlowService;
    private final UserManager userManager;

    private final PatrolPlanMapper patrolPlanMapper;
    private final PatrolStaffMapper patrolStaffMapper;
    private final PatrolTaskMapper patrolTaskMapper;
    private final PatrolTaskPointMapper patrolTaskPointMapper;
    private final ISysMessagesService sysMessagesService;
    @Autowired
    private SendMessagesHuaWeiUtils sendMessagesHuaWeiUtils;
    @Autowired
    private MessagesConfig messagesConfig;

    @Override
    public PatrolTaskVo queryById(Long id) {
        PatrolTaskVo vo = getVoById(id);
        //获取巡检计划
        PatrolPlan patrolPlan = patrolPlanMapper.selectById(vo.getPlanId());
        vo.setPlanStartDate(patrolPlan.getStartDate());
        vo.setPlanEndDate(patrolPlan.getEndDate());

        //获取巡检任务点位
        List<PatrolTaskPointVo> patrolTaskPointVoList = patrolTaskPointMapper.selectVoList(
            Wrappers.<PatrolTaskPoint>query().lambda()
                .eq(PatrolTaskPoint::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(PatrolTaskPoint::getTaskId, id),
            PatrolTaskPointVo.class
        );
        vo.setTaskPointList(patrolTaskPointVoList);

        //计算任务完成率
        Double taskFinishRatio = 1.0;
        if (patrolTaskPointVoList != null && patrolTaskPointVoList.size() > 0) {
            long inspectedCount = patrolTaskPointVoList.stream()
                .filter(point -> PatrolTaskPointStatusEnum.INSPECTED.getCode()
                    .equals(point.getPatrolTaskPointStatus())).count();
            taskFinishRatio = BigDecimal.valueOf(inspectedCount)
                .divide(BigDecimal.valueOf(patrolTaskPointVoList.size()), 2, RoundingMode.HALF_UP)
                .doubleValue();
        }
        vo.setTaskFinishRatio(taskFinishRatio);
        return vo;
    }

    @Override
    public TableDataInfo<PatrolTaskVo> queryPageList(PatrolTaskBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PatrolTask> lqw = buildQueryWrapper(bo);
        Page<PatrolTaskVo> result = pageVo(pageQuery.build(), lqw);
//        List<PatrolTaskVo> taskList = result.getRecords();
//        taskList.forEach( task->{
//            LambdaQueryWrapper<PatrolTaskPoint> wrapper = Wrappers.lambdaQuery();
//            wrapper.eq(StringUtils.isNotEmpty(task.getId()),PatrolTaskPoint::getTaskId,task.getId());
//            List<PatrolTaskPointVo> pointVoList = patrolTaskPointMapper.selectVoList(wrapper, PatrolTaskPointVo.class);
//            task.setTaskPointList(pointVoList);
//        });
        return TableDataInfo.build(result);
    }

    @Override
    public List<PatrolTaskVo> queryList(PatrolTaskBo bo) {
        LambdaQueryWrapper<PatrolTask> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<PatrolTask> buildQueryWrapper(PatrolTaskBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PatrolTask> lqw = Wrappers.lambdaQuery();
        //巡检公司筛选
        Long loginUserPatrolCompanyId = userManager.getLoginUserPatrolCompanyId();
        lqw.eq(loginUserPatrolCompanyId != null, PatrolTask::getCompanyId, loginUserPatrolCompanyId);
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(PatrolTask::getPlanNo, bo.getSearchValue())
                .or().like(PatrolTask::getPlanName, bo.getSearchValue())
                .or().like(PatrolTask::getTaskNo, bo.getSearchValue())
                .or().like(PatrolTask::getTaskName, bo.getSearchValue())
                .or().like(PatrolTask::getPrincipalName, bo.getSearchValue())
                .or().like(PatrolTask::getExecutorNames, bo.getSearchValue())
            );
        }
        lqw.eq(bo.getPlanId() != null, PatrolTask::getPlanId, bo.getPlanId());
        lqw.like(StringUtils.isNotBlank(bo.getPlanName()), PatrolTask::getPlanName, bo.getPlanName());
        lqw.eq(StringUtils.isNotBlank(bo.getPlanNo()), PatrolTask::getPlanNo, bo.getPlanNo());
        lqw.like(StringUtils.isNotBlank(bo.getTaskName()), PatrolTask::getTaskName, bo.getTaskName());
        lqw.eq(StringUtils.isNotBlank(bo.getTaskNo()), PatrolTask::getTaskNo, bo.getTaskNo());
        lqw.eq(bo.getTaskType() != null, PatrolTask::getTaskType, bo.getTaskType());
        lqw.eq(bo.getCompanyId() != null, PatrolTask::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), PatrolTask::getCompanyName, bo.getCompanyName());
        lqw.eq(bo.getPrincipalId() != null, PatrolTask::getPrincipalId, bo.getPrincipalId());
        lqw.like(StringUtils.isNotBlank(bo.getPrincipalName()), PatrolTask::getPrincipalName, bo.getPrincipalName());
        lqw.eq(StringUtils.isNotBlank(bo.getExecutorIds()), PatrolTask::getExecutorIds, bo.getExecutorIds());
        lqw.eq(StringUtils.isNotBlank(bo.getExecutorNames()), PatrolTask::getExecutorNames, bo.getExecutorNames());
        lqw.eq(bo.getTaskCondition() != null, PatrolTask::getTaskCondition, bo.getTaskCondition());
        lqw.eq(bo.getTaskStatus() != null, PatrolTask::getTaskStatus, bo.getTaskStatus());
        lqw.eq(bo.getPatrolStatus() != null, PatrolTask::getPatrolStatus, bo.getPatrolStatus());
        lqw.eq(bo.getVerifyStatus() != null, PatrolTask::getVerifyStatus, bo.getVerifyStatus());
        lqw.ge(bo.getSearchStartTime() != null, PatrolTask::getStartDate, bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime() != null, PatrolTask::getEndDate, bo.getSearchEndTime());
        lqw.orderByAsc(Arrays.asList(PatrolTask::getPatrolStatus, PatrolTask::getStartDate, PatrolTask::getId));
        return lqw;
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        ids.forEach(id -> {
            // 判断是否存在巡检中的任务点位
            List<PatrolTaskPoint> patrolTaskPointList = patrolTaskPointMapper.selectList(
                Wrappers.<PatrolTaskPoint>query().lambda()
                    .eq(PatrolTaskPoint::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(PatrolTaskPoint::getTaskId, id)
                    .eq(PatrolTaskPoint::getPatrolTaskPointStatus, PatrolTaskPointStatusEnum.IN_PATROL.getCode())
            );
            if (CollectionUtil.isNotEmpty(patrolTaskPointList)) {
                throw new ServiceException("存在巡检中的任务点位");
            }

            // 删除巡检任务点位
            patrolTaskPointMapper.delete(
                Wrappers.<PatrolTaskPoint>query().lambda()
                    .eq(PatrolTaskPoint::getTaskId, id)
            );
        });
        return removeByIds(ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void pass(PatrolTaskBo bo) {
        PatrolTask patrolTask = baseMapper.selectById(bo.getId());
        if (patrolTask == null) {
            throw new ServiceException("无此任务");
        }
        if (!PatrolTaskStatusEnum.NORMAL.getCode().equals(patrolTask.getTaskStatus())
            || !PatrolStatusEnum.INSPECTED.getCode().equals(patrolTask.getPatrolStatus())) {
            throw new ServiceException("任务状态无效");
        }

        PatrolTask editPatrolTask = new PatrolTask();
        editPatrolTask.setId(bo.getId());
        editPatrolTask.setVerifyStatus(PatrolVerifyStatusEnum.PASS.getCode());
        editPatrolTask.setRemark(bo.getRemark());
        baseMapper.updateById(editPatrolTask);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void refuse(PatrolTaskBo bo) {
        PatrolTask patrolTask = baseMapper.selectById(bo.getId());
        if (patrolTask == null) {
            throw new ServiceException("无此任务");
        }
        if (!PatrolTaskStatusEnum.NORMAL.getCode().equals(patrolTask.getTaskStatus())
            || !PatrolStatusEnum.INSPECTED.getCode().equals(patrolTask.getPatrolStatus())) {
            throw new ServiceException("任务状态无效");
        }

        PatrolTask editPatrolTask = new PatrolTask();
        editPatrolTask.setId(bo.getId());
        editPatrolTask.setVerifyStatus(PatrolVerifyStatusEnum.REFUSE.getCode());
        editPatrolTask.setRemark(bo.getRemark());
        baseMapper.updateById(editPatrolTask);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void taskExpiredHandle() {
        //获取过期任务
        List<PatrolTask> patrolTaskList = patrolTaskMapper.selectList(
            Wrappers.<PatrolTask>query().lambda()
                .eq(PatrolTask::getDelFlag, DelFlagEnum.OK.getCode())
                .in(PatrolTask::getPatrolStatus,
                    Arrays.asList(PatrolStatusEnum.NOT_PATROL.getCode(),
                        PatrolStatusEnum.IN_PATROL.getCode()))
                .lt(PatrolTask::getEndDate, DateUtils.getNowDay())
        );
        patrolTaskList.forEach(patrolTask -> handleExpiredTask(patrolTask));
    }

    @Override
    public void taskSendMessage() {
        //获取当天开始的任务
        List<PatrolTask> patrolTasks = patrolTaskMapper.selectList(
            Wrappers.<PatrolTask>query().lambda()
                .eq(PatrolTask::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(PatrolTask::getTaskStatus, PatrolTaskStatusEnum.NORMAL.getCode())
                .eq(PatrolTask::getPatrolStatus, PatrolStatusEnum.NOT_PATROL.getCode())
                .eq(PatrolTask::getSendMessageBegin, YesNoEnum.NO.getCode())
                .lt(PatrolTask::getStartDate, DateUtils.getNowDate())
                .gt(PatrolTask::getEndDate, DateUtils.getNowDate())
        );
        for(PatrolTask task : patrolTasks){
            Boolean i = sendMessage(task, 0);
            if(!i){
                patrolTasks.remove(task);
            }
        }
        if(patrolTasks.size() > 0){
            PatrolTask pt = new PatrolTask();
            pt.setSendMessageBegin(YesNoEnum.YES.getCode());
            patrolTaskMapper.update(pt,
                Wrappers.<PatrolTask>query().lambda()
                    .in(PatrolTask::getId,patrolTasks.stream().map(e -> e.getId()).collect(Collectors.toList()))
            );
        }

        //获取24小时内过期的任务
        List<PatrolTask> list24 = baseMapper.getList24();
        for(PatrolTask task : list24){
            sendMessage(task,1);
        }
    }

    @Override
    public PatrolNumsVo getpatrolNums() {
        Long accumulate = baseMapper.selectCount(Wrappers.<PatrolTask>query().lambda()
            .eq(PatrolTask::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(PatrolTask::getVerifyStatus, PatrolVerifyStatusEnum.PASS));
        Long annual = baseMapper.selectCount(Wrappers.<PatrolTask>query().lambda()
            .eq(PatrolTask::getDelFlag, DelFlagEnum.OK.getCode())
            .ge(PatrolTask::getCreateTime, LocalDateTime.now().with(TemporalAdjusters.firstDayOfYear()).withHour(0).withMinute(0).withSecond(0))
            .le(PatrolTask::getCreateTime,LocalDateTime.now().with(TemporalAdjusters.lastDayOfYear()).withHour(23).withMinute(59).withSecond(59)));
        PatrolNumsVo patrolNumsVo = new PatrolNumsVo();
        patrolNumsVo.setAccumulate(accumulate);
        patrolNumsVo.setAnnual(annual);
        return patrolNumsVo;
    }

    private Boolean sendMessage(PatrolTask task, Integer type){
        List<String> list = sysUserMapper.selectList(Wrappers.<SysUser>query().lambda()
                .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode())
                .in(SysUser::getUserId, task.getExecutorIds().split(","))
                .select(SysUser::getPhonenumber))
            .stream().map(SysUser::getPhonenumber).collect(Collectors.toList());

        PatrolPlan patrolPlan = patrolPlanMapper.selectById(task.getPlanId());

        String patrolType = null;
        if(PatrolTypeEnum.EP_FACILITY.getCode().equals(patrolPlan.getPatrolType())){
            patrolType = PatrolTypeEnum.EP_FACILITY.getDesc();
        }else if(PatrolTypeEnum.DRAIN_FACILITY.getCode().equals(patrolPlan.getPatrolType())){
            patrolType = PatrolTypeEnum.DRAIN_FACILITY.getDesc();
        }else if(PatrolTypeEnum.MONITOR_DEVICE.getCode().equals(patrolPlan.getPatrolType())){
            patrolType = PatrolTypeEnum.MONITOR_DEVICE.getDesc();
        }

        String patrolRate = null;
        if (PatrolRateEnum.DAY.getCode().equals(patrolPlan.getPatrolRate())) {
            patrolRate = PatrolRateEnum.DAY.getDesc();
        }else if (PatrolRateEnum.WEEK.getCode().equals(patrolPlan.getPatrolRate())) {
            patrolRate = PatrolRateEnum.WEEK.getDesc();
        }else if (PatrolRateEnum.MONTH.getCode().equals(patrolPlan.getPatrolRate())) {
            patrolRate = PatrolRateEnum.MONTH.getDesc();
        }else if (PatrolRateEnum.COUNT.getCode().equals(patrolPlan.getPatrolRate())) {
            patrolRate = PatrolRateEnum.COUNT.getDesc();
        }
        String templateParas = "";
        String receiver = StringUtils.join(list, ",");
        if(0 == type){
            templateParas = "[" +"\""+ patrolType +"\""+ ","+"\"" + patrolRate + "\""+","+"\"" + DateUtils.dateTime(task.getStartDate()) +"\""+ ","+"\"" + DateUtils.dateTime(task.getEndDate()) + "\""+"]";
            boolean b = sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getPatrolTaskInformUser(), templateParas, "");
            if(!b){
                return false;
            }
        }else {
            boolean b = sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getPatrolTaskExpireInformUser(), templateParas, "");
            if(!b){
                return false;
            }
        }


        for(String num : list){
            SysMessagesBo messagesBo = new SysMessagesBo();
            messagesBo.setBusinessKey(null);
            messagesBo.setBusinessType(1L);
            messagesBo.setTel(num);
            if(0 == type){
                messagesBo.setContent("【埭溪镇人民政府】您有" + patrolType + patrolRate + "任务，计划时间"+DateUtils.dateTime(task.getStartDate())+"-"+DateUtils.dateTime(task.getEndDate())+",请按期完成");
            }else {
                messagesBo.setContent("【埭溪镇人民政府】您有巡检任务即将到期，请抓紧完成。");
            }
            sysMessagesService.insertByBo(messagesBo);
        }
        return true;
    }

    /**
     * 处理过期任务
     *
     * @param patrolTask
     */
    private void handleExpiredTask(PatrolTask patrolTask) {
        //判断任务下是否存在巡检中和已巡检点位
        List<PatrolTaskPoint> patrolTaskPointList = patrolTaskPointMapper.selectList(
            Wrappers.<PatrolTaskPoint>query().lambda()
                .eq(PatrolTaskPoint::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(PatrolTaskPoint::getTaskId, patrolTask.getId())
        );
        boolean isHaveInspectedPoint = patrolTaskPointList.stream().anyMatch(patrolTaskPoint ->
            PatrolTaskPointStatusEnum.INSPECTED.getCode()
                .equals(patrolTaskPoint.getPatrolTaskPointStatus())
                || PatrolTaskPointStatusEnum.IN_PATROL.getCode()
                .equals(patrolTaskPoint.getPatrolTaskPointStatus()));

        //更新任务
        PatrolTask editPatrolTask = new PatrolTask();
        editPatrolTask.setId(patrolTask.getId());
        editPatrolTask.setPatrolStatus(isHaveInspectedPoint ?
            PatrolStatusEnum.OVERDUE.getCode() :
            PatrolStatusEnum.EXPIRED.getCode());
        baseMapper.updateById(editPatrolTask);

        //处理任务点位
        patrolTaskPointList.forEach(patrolTaskPoint -> {
            if (!PatrolTaskPointStatusEnum.NOT_PATROL.getCode().equals(
                patrolTaskPoint.getPatrolTaskPointStatus())
                && !PatrolTaskPointStatusEnum.IN_PATROL.getCode().equals(
                patrolTaskPoint.getPatrolTaskPointStatus())) {
                return;
            }
            //更新任务点位信息
            PatrolTaskPoint editPatrolTaskPoint = new PatrolTaskPoint();
            editPatrolTaskPoint.setId(patrolTaskPoint.getId());
            editPatrolTaskPoint.setPatrolTaskPointStatus(
                PatrolTaskPointStatusEnum.IN_PATROL.getCode().equals(
                    patrolTaskPoint.getPatrolTaskPointStatus())?
                    PatrolTaskPointStatusEnum.OVERDUE.getCode() :
                    PatrolTaskPointStatusEnum.EXPIRED.getCode());
            patrolTaskPointMapper.updateById(editPatrolTaskPoint);

//            //触发预警
//            String flowId = null;
//            if (PointTypeEnum.GW_WATER_ARCHIVE.getCode().equals(patrolTaskPoint.getPointType())
//                || PointTypeEnum.GW_SEWAGE_ARCHIVE.getCode().equals(patrolTaskPoint.getPointType())) {
//                //管网档案节点巡检异常，启动流程3
//                flowId = FlowConstants.FLOW_THREE_ID;
//            } else if (PointTypeEnum.RHPK_ARCHIVE.getCode().equals(patrolTaskPoint.getPointType())) {
//                //入河排口档案节点巡检异常，启动流程2
//                flowId = FlowConstants.FLOW_TWO_ID;
//            } else {
//                //其他节点巡检异常，启动流程1
//                flowId = FlowConstants.FLOW_ONE_ID;
//            }
//
//            ReportModuleFlowParam reportModuleFlowParam = new ReportModuleFlowParam();
//            reportModuleFlowParam.setProblemPlace(patrolTaskPoint.getPointLocation());
//            reportModuleFlowParam.setProblemType(ProblemType.ABNORMAL_INSPECTION.getCode());
//            reportModuleFlowParam.setProblemDescribe(isHaveInspectedPoint
//                ? ProblemSourceEnum.PATROL_TASK_OVERDUE.getDesc()
//                : ProblemSourceEnum.PATROL_TASK_EXPIRED.getDesc());
//            //            reportModuleFlowParam.setReportId(sysUser.getUserId());
//            reportModuleFlowParam.setReportTime(DateUtils.getNowDate());
//            reportModuleFlowParam.setProblemSource(isHaveInspectedPoint
//                ? ProblemSourceEnum.PATROL_TASK_OVERDUE.getCode()
//                : ProblemSourceEnum.PATROL_TASK_EXPIRED.getCode());
//            reportModuleFlowParam.setTableType(ProblemTableTypeEnum.PATROL_TASK_POINT.getCode());
//            reportModuleFlowParam.setTableId(patrolTaskPoint.getId());
//            reportModuleFlowParam.setPointSerialNumber(patrolTaskPoint.getPointNo());
//            reportModuleFlowParam.setPointName(patrolTaskPoint.getPointName());
//            reportModuleFlowParam.setPointPlace(patrolTaskPoint.getPointLocation());
//            reportModuleFlowParam.setPointMark(ProblemSourceEnum.PATROL_FACILITY_ABNORMAL.getDesc());
//            reportModuleFlowParam.setPointType(patrolTaskPoint.getPointType());
//            reportModuleFlowParam.setPointLongitude(patrolTaskPoint.getPointLongitude());
//            reportModuleFlowParam.setPointLatitude(patrolTaskPoint.getPointLatitude());
//            reportModuleFlowParam.setPointLongitudeEnd(patrolTaskPoint.getPointLongitudeEnd());
//            reportModuleFlowParam.setPointLatitudeEnd(patrolTaskPoint.getPointLatitudeEnd());
//            reportModuleFlowParam.setFlowId(flowId);
//            try {
//                reportModuleStartFlowService.startFlow(reportModuleFlowParam);
//            } catch (Exception e) {
//                log.error("巡检超时触发工作流异常", e);
//            }
        });
    }

}
