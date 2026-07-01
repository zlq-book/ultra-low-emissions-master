package com.park.activiti.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.activiti.api.task.model.Task;
import org.activiti.engine.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.FlAlarmInfo;
import com.park.activiti.domain.FlAlarmUserHandle;
import com.park.activiti.domain.FlReportInfo;
import com.park.activiti.domain.FlReportUserHandle;
import com.park.activiti.domain.MyPatrolStaff;
import com.park.activiti.domain.MyPatrolTaskPoint;
import com.park.activiti.domain.dto.AlarmModuleFlowParam;
import com.park.activiti.domain.dto.ReportModuleFlowParam;
import com.park.activiti.domain.util.SecurityUtil;
import com.park.activiti.mapper.FlAlarmInfoMapper;
import com.park.activiti.mapper.FlAlarmUserHandleMapper;
import com.park.activiti.mapper.FlReportInfoMapper;
import com.park.activiti.mapper.FlReportUserHandleMapper;
import com.park.activiti.mapper.MyPatrolStaffMapper;
import com.park.activiti.mapper.MyPatrolTaskPointMapper;
import com.park.common.config.MessagesConfig;
import com.park.common.config.ParkSysInfo;
import com.park.common.constant.FlowConstants;
import com.park.common.core.domain.entity.SysDept;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.FlAlarmDeviceTypeEnum;
import com.park.common.enums.eventCenter.FlowThreeRoleType;
import com.park.common.enums.eventCenter.FlowTwoRoleType;
import com.park.common.enums.eventCenter.HandleState;
import com.park.common.enums.eventCenter.ProblemTableTypeEnum;
import com.park.common.utils.StringUtils;
import com.park.system.mapper.SysDeptMapper;
import com.park.system.mapper.SysUserMapper;
import com.park.system.service.ISysUserService;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/22
 */
@Slf4j
@Service
public class FlowCommonService {

    @Autowired
    private FlAlarmInfoMapper flAlarmInfoMapper;

    @Autowired
    private FlAlarmUserHandleMapper flAlarmUserHandleMapper;

    @Autowired
    private FlReportInfoMapper flReportInfoMapper;

    @Autowired
    private FlReportUserHandleMapper flReportUserHandleMapper;

    @Autowired
    private SecurityUtil securityUtil;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private SysDeptMapper sysDeptMapper;

    @Autowired
    private MyPatrolTaskPointMapper myPatrolTaskPointMapper;
    @Autowired
    private MyPatrolStaffMapper myPatrolStaffMapper;

    @Autowired
    private ISysUserService iSysUserService;

    @Autowired
    private TaskService taskService;

    @Autowired
    private ParkSysInfo parkSysInfo;

    @Autowired
    private MessageService messageService;

    @Autowired
    private MessagesConfig messagesConfig;

    /**
     * 完成任务更新表格数据
     *
     * @param moduleType    模块类型
     * @param task          用户任务
     * @param flowId        流程id
     * @param subDeptId     子流程部门id
     * @param deadline      企业整改截止时间
     * @param handleResult  处置结果
     * @param handleTime    处置时间
     * @param handlePic     处置图片
     * @param handleId      处置人员
     * @param isProcessTask 能否处置任务
     * @param state         告警或问题上报信息状态
     */
    public void updateData(Integer moduleType, Task task, String flowId, Long subDeptId, Date deadline,
        HandleState handleState, String handleResult, Date handleTime, String handlePic,
        Long handleId, Long isProcessTask, Integer state, Date affirmTime) {

        //告警信息
        if (moduleType == 1) {

            LambdaQueryWrapper<FlAlarmUserHandle> eq = Wrappers.<FlAlarmUserHandle>query().lambda()
                .eq(FlAlarmUserHandle::getFlowId, flowId)
                .eq(FlAlarmUserHandle::getFlowInstanceId, task.getProcessInstanceId());
            if (subDeptId != null) {
                eq.eq(FlAlarmUserHandle::getSubDeptId, subDeptId);
            }

            Long alrmInfoId = null;
            //更新当前流程实例下所有处置数据
            List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(eq);
            for (FlAlarmUserHandle flAlarmUserHandle : flAlarmUserHandles) {
                alrmInfoId = flAlarmUserHandle.getAlarmId();
                if (handleState != null) {
                    flAlarmUserHandle.setHandleState(handleState.getCode().longValue());
                }
                if (StringUtils.isNotBlank(handleResult)) {
                    flAlarmUserHandle.setHandleResult(handleResult);
                }
                if (handleTime != null) {
                    flAlarmUserHandle.setHandleTime(handleTime);
                }
                if (handleId != null) {
                    flAlarmUserHandle.setHandleId(handleId);
                }
                if (StringUtils.isNotBlank(handlePic)) {
                    flAlarmUserHandle.setHandlePic(handlePic);
                }
                if (deadline != null) {
                    flAlarmUserHandle.setDeadline(deadline);
                }
                flAlarmUserHandleMapper.updateById(flAlarmUserHandle);
            }

            if (isProcessTask != null) {
                eq.eq(FlAlarmUserHandle::getUserTaskId, task.getFormKey());
                List<FlAlarmUserHandle> sameTaskFlAlarmUserHandles = flAlarmUserHandleMapper.selectList(eq);
                //更新具有相同任务的数据
                for (FlAlarmUserHandle flAlarmUserHandle : sameTaskFlAlarmUserHandles) {
                    alrmInfoId = flAlarmUserHandle.getAlarmId();
                    flAlarmUserHandle.setIsProcessTask(isProcessTask);
                    flAlarmUserHandleMapper.updateById(flAlarmUserHandle);
                }
            }

            if (state != null || affirmTime != null) {
                FlAlarmInfo flAlarmInfo = flAlarmInfoMapper.selectById(alrmInfoId);
                if (state != null) {
                    flAlarmInfo.setState(state.longValue());
                }
                if (affirmTime != null && flAlarmInfo.getAffirmTime() == null) {
                    flAlarmInfo.setAffirmTime(affirmTime);
                }
                flAlarmInfoMapper.updateById(flAlarmInfo);
            }

            //问题上报
        } else {

            LambdaQueryWrapper<FlReportUserHandle> eq = Wrappers.<FlReportUserHandle>query().lambda()
                .eq(FlReportUserHandle::getFlowId, flowId)
                .eq(FlReportUserHandle::getFlowInstanceId, task.getProcessInstanceId());
            if (subDeptId != null) {
                eq.eq(FlReportUserHandle::getSubDeptId, subDeptId);
            }

            Long reportInfoId = null;
            //更新当前流程实例下所有处置数据
            List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(eq);
            for (FlReportUserHandle flReportUserHandle : flReportUserHandles) {
                reportInfoId = flReportUserHandle.getReportInfoId();
                if (handleState != null) {
                    flReportUserHandle.setHandleState(handleState.getCode().longValue());
                }
                if (StringUtils.isNotBlank(handleResult)) {
                    flReportUserHandle.setHandleResult(handleResult);
                }
                if (handleTime != null) {
                    flReportUserHandle.setHandleTime(handleTime);
                }
                if (handleId != null) {
                    flReportUserHandle.setHandleId(handleId);
                }
                if (StringUtils.isNotBlank(handlePic)) {
                    flReportUserHandle.setHandlePic(handlePic);
                }
                if (deadline != null) {
                    flReportUserHandle.setDeadline(deadline);
                }
                flReportUserHandleMapper.updateById(flReportUserHandle);
            }

            if (isProcessTask != null) {
                eq.eq(FlReportUserHandle::getUserTaskId, task.getFormKey());
                //更新具有相同任务的数据
                List<FlReportUserHandle> sameTaskFlReportUserHandles = flReportUserHandleMapper.selectList(eq);
                for (FlReportUserHandle flReportUserHandle : sameTaskFlReportUserHandles) {
                    flReportUserHandle.setIsProcessTask(isProcessTask);
                    flReportUserHandleMapper.updateById(flReportUserHandle);
                }
            }

            if (state != null || affirmTime != null) {
                FlReportInfo flReportInfo = flReportInfoMapper.selectById(reportInfoId);
                if (state != null) {
                    flReportInfo.setState(state.longValue());
                }
                if (affirmTime != null && flReportInfo.getAffirmTime() == null) {
                    flReportInfo.setAffirmTime(affirmTime);
                }
                flReportInfoMapper.updateById(flReportInfo);
            }

        }

    }

    /**
     * 更新管委会数据
     *
     * @param moduleType   模块类型
     * @param task         用户任务
     * @param flowId       流程id
     * @param handleResult 处置结果
     * @param handleTime   处置时间
     * @param handlePic    处置图片
     * @param handleId     处置人员
     */
    public void updateGWHData(Integer moduleType, Task task, String flowId,
        HandleState handleState, String handleResult, Date handleTime, String handlePic,
        Long handleId) {

        //告警信息
        if (moduleType == 1) {

            LambdaQueryWrapper<FlAlarmUserHandle> eq = Wrappers.<FlAlarmUserHandle>query().lambda()
                .eq(FlAlarmUserHandle::getFlowId, flowId)
                .eq(FlAlarmUserHandle::getFlowInstanceId, task.getProcessInstanceId())
                .isNull(FlAlarmUserHandle::getSubDeptId);

            //更新当前流程实例下所有处置数据
            List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(eq);
            for (FlAlarmUserHandle flAlarmUserHandle : flAlarmUserHandles) {
                if (handleState != null) {
                    flAlarmUserHandle.setHandleState(handleState.getCode().longValue());
                }
                if (StringUtils.isNotBlank(handleResult)) {
                    flAlarmUserHandle.setHandleResult(handleResult);
                }
                if (handleTime != null) {
                    flAlarmUserHandle.setHandleTime(handleTime);
                }
                if (handleId != null) {
                    flAlarmUserHandle.setHandleId(handleId);
                }
                if (StringUtils.isNotBlank(handlePic)) {
                    flAlarmUserHandle.setHandlePic(handlePic);
                }
                flAlarmUserHandleMapper.updateById(flAlarmUserHandle);
            }

            //问题上报
        } else {

            LambdaQueryWrapper<FlReportUserHandle> eq = Wrappers.<FlReportUserHandle>query().lambda()
                .eq(FlReportUserHandle::getFlowId, flowId)
                .eq(FlReportUserHandle::getFlowInstanceId, task.getProcessInstanceId())
                .isNull(FlReportUserHandle::getSubDeptId);

            //更新当前流程实例下所有处置数据
            List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(eq);
            for (FlReportUserHandle flReportUserHandle : flReportUserHandles) {
                if (handleState != null) {
                    flReportUserHandle.setHandleState(handleState.getCode().longValue());
                }
                if (StringUtils.isNotBlank(handleResult)) {
                    flReportUserHandle.setHandleResult(handleResult);
                }
                if (handleTime != null) {
                    flReportUserHandle.setHandleTime(handleTime);
                }
                if (handleId != null) {
                    flReportUserHandle.setHandleId(handleId);
                }
                if (StringUtils.isNotBlank(handlePic)) {
                    flReportUserHandle.setHandlePic(handlePic);
                }
                flReportUserHandleMapper.updateById(flReportUserHandle);
            }

        }

    }

    /**
     * 修改某个流程实例所有数据状态
     *
     * @param moduleType
     * @param flowId
     * @param flowInstanceId
     * @param state
     */
    public void updateAllState(Integer moduleType, String flowId, String flowInstanceId, Long state) {

        //告警信息
        if (moduleType == 1) {

            LambdaQueryWrapper<FlAlarmUserHandle> eq = Wrappers.<FlAlarmUserHandle>query().lambda()
                .eq(FlAlarmUserHandle::getFlowId, flowId)
                .eq(FlAlarmUserHandle::getFlowInstanceId, flowInstanceId);
            List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(eq);
            for (FlAlarmUserHandle flAlarmUserHandle : flAlarmUserHandles) {
                flAlarmUserHandle.setHandleState(state);
                flAlarmUserHandleMapper.updateById(flAlarmUserHandle);
            }

        } else {

            LambdaQueryWrapper<FlReportUserHandle> eq = Wrappers.<FlReportUserHandle>query().lambda()
                .eq(FlReportUserHandle::getFlowId, flowId)
                .eq(FlReportUserHandle::getFlowInstanceId, flowInstanceId);
            List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(eq);
            for (FlReportUserHandle flReportUserHandle : flReportUserHandles) {
                flReportUserHandle.setHandleState(state);
                flReportUserHandleMapper.updateById(flReportUserHandle);
            }
        }

    }

    /**
     * 查询当前用户是否具有任务数据
     *
     * @param moduleType
     * @param userId
     * @param processInstanceId
     * @return
     */
    public Boolean queryTask(Integer moduleType, Long userId, String processInstanceId) {
        //告警信息
        if (moduleType == 1) {
            //查询是否有数据
            List<FlAlarmUserHandle> alarmUserHandles = flAlarmUserHandleMapper.selectList(
                Wrappers.<FlAlarmUserHandle>query().lambda()
                    .eq(FlAlarmUserHandle::getUserId, userId)
                    .eq(FlAlarmUserHandle::getFlowInstanceId, processInstanceId)
                    .eq(FlAlarmUserHandle::getDelFlag, DelFlagEnum.OK.getCode()));
            if (alarmUserHandles.isEmpty()) {
                return false;
            } else {
                return true;
            }

        } else {
            //查询是否有数据
            List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(
                Wrappers.<FlReportUserHandle>query().lambda()
                    .eq(FlReportUserHandle::getUserId, userId)
                    .eq(FlReportUserHandle::getFlowInstanceId, processInstanceId)
                    .eq(FlReportUserHandle::getDelFlag, DelFlagEnum.OK.getCode()));
            if (flReportUserHandles.isEmpty()) {
                return false;
            } else {
                return true;
            }
        }
    }

    /**
     * 更新个人任务处置状态
     *
     * @param moduleType        模块类型
     * @param flowId            流程id
     * @param processInstanceId 流程实例id
     * @param userId            用户id
     * @param taskId            任务id
     */
    public void updateHandledTask(Integer moduleType, String flowId, String processInstanceId, Long userId,
        String taskId) {

        if (moduleType == 1) {

            FlAlarmUserHandle flAlarmUserHandle = flAlarmUserHandleMapper.selectOne(
                Wrappers.<FlAlarmUserHandle>query().lambda()
                    .eq(FlAlarmUserHandle::getFlowId, flowId)
                    .eq(FlAlarmUserHandle::getFlowInstanceId, processInstanceId)
                    .eq(FlAlarmUserHandle::getUserId, userId)
                    .eq(FlAlarmUserHandle::getTaskId, taskId)
                    .eq(FlAlarmUserHandle::getIsProcessTask, 1L));

            flAlarmUserHandle.setHandled(1L);
            flAlarmUserHandleMapper.updateById(flAlarmUserHandle);

        } else {

            FlReportUserHandle flReportUserHandle = flReportUserHandleMapper.selectOne(
                Wrappers.<FlReportUserHandle>query().lambda()
                    .eq(FlReportUserHandle::getFlowId, flowId)
                    .eq(FlReportUserHandle::getFlowInstanceId, processInstanceId)
                    .eq(FlReportUserHandle::getUserId, userId)
                    .eq(FlReportUserHandle::getTaskId, taskId)
                    .eq(FlReportUserHandle::getIsProcessTask, 1L));

            flReportUserHandle.setHandled(1L);
            flReportUserHandleMapper.updateById(flReportUserHandle);

        }

    }

    /**
     * 更新用户任务
     *
     * @param moduleType        模块类型
     * @param processInstanceId 流程实例id
     * @param oldUserTaskId     原任务节点id
     * @param flowId            流程id
     * @param userTaskId        新任务节点id
     */
    public Boolean updateTask(Integer moduleType, String processInstanceId, String oldUserTaskId, String flowId,
        String userTaskId) {

        Boolean isUpdate = false;
        //告警信息
        if (moduleType == 1) {

            LambdaQueryWrapper<FlAlarmUserHandle> eq = Wrappers.<FlAlarmUserHandle>query().lambda()
                .eq(FlAlarmUserHandle::getFlowId, flowId)
                .eq(FlAlarmUserHandle::getFlowInstanceId, processInstanceId)
                .eq(FlAlarmUserHandle::getUserTaskId, oldUserTaskId);
            List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(eq);
            for (FlAlarmUserHandle flAlarmUserHandle : flAlarmUserHandles) {

                Long userId = flAlarmUserHandle.getUserId();
                SysUser sysUser = sysUserMapper.selectById(userId);
                securityUtil.logInAs(sysUser.getUserName());

                org.activiti.engine.task.Task newTask = taskService.createTaskQuery().
                    processDefinitionKey(flowId).
                    processInstanceId(processInstanceId).
                    taskCandidateUser(sysUser.getUserName()).singleResult();
                if (newTask == null) {
                    continue;
                }

                flAlarmUserHandle.setTaskId(newTask.getId());
                flAlarmUserHandle.setIsProcessTask(1L);//可执行任务
                flAlarmUserHandle.setUserTaskId(userTaskId);
                flAlarmUserHandleMapper.updateById(flAlarmUserHandle);

                isUpdate = true;
            }

            //问题上报
        } else {

            LambdaQueryWrapper<FlReportUserHandle> eq = Wrappers.<FlReportUserHandle>query().lambda()
                .eq(FlReportUserHandle::getFlowId, flowId)
                .eq(FlReportUserHandle::getFlowInstanceId, processInstanceId)
                .eq(FlReportUserHandle::getUserTaskId, oldUserTaskId);
            List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(eq);
            for (FlReportUserHandle flReportUserHandle : flReportUserHandles) {

                Long userId = flReportUserHandle.getUserId();
                SysUser sysUser = sysUserMapper.selectById(userId);
                securityUtil.logInAs(sysUser.getUserName());

                org.activiti.engine.task.Task newTask = taskService.createTaskQuery().
                    processDefinitionKey(flowId).
                    processInstanceId(processInstanceId).
                    taskCandidateUser(sysUser.getUserName()).singleResult();
                if (newTask == null) {
                    continue;
                }

                flReportUserHandle.setTaskId(newTask.getId());
                flReportUserHandle.setIsProcessTask(1L);//可执行任务
                flReportUserHandle.setUserTaskId(userTaskId);
                flReportUserHandleMapper.updateById(flReportUserHandle);

                isUpdate = true;
            }

        }

        return isUpdate;

    }

    /**
     * 更新指定角色用户任务
     *
     * @param moduleType        模块类型
     * @param processInstanceId 流程实例id
     * @param flowId            流程id
     * @param roleKey           角色key
     * @param type              角色类型
     */
    public void updateRoleTask(Integer moduleType, String processInstanceId, String flowId,
        String roleKey, Integer type) {
        List<SysUser> sysUsers = iSysUserService.selectUserListByRole(roleKey);
        List<Long> userIds = sysUsers.stream().map(SysUser::getUserId).collect(Collectors.toList());

        //告警信息
        if (moduleType == 1) {

            LambdaQueryWrapper<FlAlarmUserHandle> eq = Wrappers.<FlAlarmUserHandle>query().lambda()
                .eq(FlAlarmUserHandle::getFlowId, flowId)
                .eq(FlAlarmUserHandle::getFlowInstanceId, processInstanceId)
                .eq(FlAlarmUserHandle::getSubDeptId, type)
                .in(FlAlarmUserHandle::getUserId, userIds);
            List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(eq);
            for (FlAlarmUserHandle flAlarmUserHandle : flAlarmUserHandles) {

                Long userId = flAlarmUserHandle.getUserId();
                SysUser sysUser = sysUserMapper.selectById(userId);
                securityUtil.logInAs(sysUser.getUserName());

                org.activiti.engine.task.Task newTask = taskService.createTaskQuery().
                    processDefinitionKey(flowId).
                    processInstanceId(processInstanceId).
                    taskCandidateUser(sysUser.getUserName()).singleResult();

                flAlarmUserHandle.setTaskId(newTask.getId());
                flAlarmUserHandle.setIsProcessTask(1L);//可执行任务
                flAlarmUserHandle.setUserTaskId(newTask.getFormKey());
                flAlarmUserHandleMapper.updateById(flAlarmUserHandle);

            }

            //问题上报
        } else {

            LambdaQueryWrapper<FlReportUserHandle> eq = Wrappers.<FlReportUserHandle>query().lambda()
                .eq(FlReportUserHandle::getFlowId, flowId)
                .eq(FlReportUserHandle::getFlowInstanceId, processInstanceId)
                .eq(FlReportUserHandle::getSubDeptId, type)
                .in(FlReportUserHandle::getUserId, userIds);
            List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(eq);
            for (FlReportUserHandle flReportUserHandle : flReportUserHandles) {

                Long userId = flReportUserHandle.getUserId();
                SysUser sysUser = sysUserMapper.selectById(userId);
                securityUtil.logInAs(sysUser.getUserName());

                org.activiti.engine.task.Task newTask = taskService.createTaskQuery().
                    processDefinitionKey(flowId).
                    processInstanceId(processInstanceId).
                    taskCandidateUser(sysUser.getUserName()).singleResult();

                flReportUserHandle.setTaskId(newTask.getId());
                flReportUserHandle.setIsProcessTask(1L);//可执行任务
                flReportUserHandle.setUserTaskId(newTask.getFormKey());
                flReportUserHandleMapper.updateById(flReportUserHandle);

            }

        }

    }

    /**
     * 更新用户指定任务节点
     *
     * @param moduleType        模块类型
     * @param processInstanceId 流程实例id
     * @param oldUserTaskId     旧节点id
     * @param userId            用户id
     * @param flowId            流程id
     * @param newUserTaskId     新节点id
     */
    public Boolean updateAppointTask(Integer moduleType, String processInstanceId, Long subDeptId,
        String oldUserTaskId, Long userId, String flowId, String newUserTaskId) {

        Boolean isUpdate = false;
        //告警信息
        if (moduleType == 1) {

            LambdaQueryWrapper<FlAlarmUserHandle> eq = Wrappers.<FlAlarmUserHandle>query().lambda()
                .eq(FlAlarmUserHandle::getFlowId, flowId)
                .eq(FlAlarmUserHandle::getFlowInstanceId, processInstanceId)
                .eq(FlAlarmUserHandle::getUserTaskId, oldUserTaskId)
                .eq(FlAlarmUserHandle::getUserId, userId)
                .eq(subDeptId != null, FlAlarmUserHandle::getSubDeptId, subDeptId);
            List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(eq);
            for (FlAlarmUserHandle flAlarmUserHandle : flAlarmUserHandles) {

                SysUser sysUser = sysUserMapper.selectById(userId);
                securityUtil.logInAs(sysUser.getUserName());

                org.activiti.engine.task.Task newTask = taskService.createTaskQuery().
                    processDefinitionKey(flowId).
                    processInstanceId(processInstanceId).
                    taskCandidateUser(sysUser.getUserName()).singleResult();

                flAlarmUserHandle.setTaskId(newTask.getId());
                flAlarmUserHandle.setIsProcessTask(1L);//可执行任务
                flAlarmUserHandle.setUserTaskId(newUserTaskId);
                flAlarmUserHandleMapper.updateById(flAlarmUserHandle);
                isUpdate = true;
            }

            //问题上报
        } else {

            LambdaQueryWrapper<FlReportUserHandle> eq = Wrappers.<FlReportUserHandle>query().lambda()
                .eq(FlReportUserHandle::getFlowId, flowId)
                .eq(FlReportUserHandle::getFlowInstanceId, processInstanceId)
                .eq(FlReportUserHandle::getUserTaskId, oldUserTaskId)
                .eq(FlReportUserHandle::getUserId, userId)
                .eq(subDeptId != null, FlReportUserHandle::getSubDeptId, subDeptId);
            List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(eq);
            for (FlReportUserHandle flReportUserHandle : flReportUserHandles) {

                SysUser sysUser = sysUserMapper.selectById(userId);
                securityUtil.logInAs(sysUser.getUserName());

                org.activiti.engine.task.Task newTask = taskService.createTaskQuery().
                    processDefinitionKey(flowId).
                    processInstanceId(processInstanceId).
                    taskCandidateUser(sysUser.getUserName()).singleResult();

                flReportUserHandle.setTaskId(newTask.getId());
                flReportUserHandle.setIsProcessTask(1L);//可执行任务
                flReportUserHandle.setUserTaskId(newUserTaskId);
                flReportUserHandleMapper.updateById(flReportUserHandle);
                isUpdate = true;
            }

        }

        return isUpdate;

    }

    /**
     * 添加任务
     *
     * @param moduleType        模块类型
     * @param flowId            流程id
     * @param users             用户名数组
     * @param userTaskId        任务id
     * @param processInstanceId 流程id
     * @param handleState       处置状态
     * @param isSetSubDeptId    是否设置子流程部门id
     * @param deadline          整改截止日期
     * @param roleType          角色类型
     */
    public void addTask(Integer moduleType, String flowId, String[] users, String userTaskId,
        String processInstanceId, HandleState handleState, Date deadline, Boolean isSetSubDeptId,
        Long roleType) {

        if (moduleType == 1) {
            //查询当前告警信息
            FlAlarmInfo flAlarmInfo = flAlarmInfoMapper.selectOne(Wrappers.<FlAlarmInfo>query().lambda()
                .eq(FlAlarmInfo::getFlowId, flowId)
                .eq(FlAlarmInfo::getFlowInstanceId, processInstanceId)
                .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode()));

            //用户
            for (String userName : users) {

                SysUser sysUser = sysUserMapper.selectUserByUserName(userName);
                securityUtil.logInAs(userName);

                //查询任务
                org.activiti.engine.task.Task newTask = taskService.createTaskQuery().
                    processDefinitionKey(flowId).
                    processInstanceId(processInstanceId).
                    taskCandidateUser(sysUser.getUserName()).singleResult();

                FlAlarmUserHandle flAlarmUserHandle = new FlAlarmUserHandle();
                flAlarmUserHandle.setUserId(sysUser.getUserId());
                flAlarmUserHandle.setAlarmId(flAlarmInfo.getId());
                flAlarmUserHandle.setDeviceName(flAlarmInfo.getDeviceName());
                flAlarmUserHandle.setSerialNumber(flAlarmInfo.getSerialNumber());
                flAlarmUserHandle.setDeviceType(flAlarmInfo.getDeviceType());
                flAlarmUserHandle.setDevicePlace(flAlarmInfo.getDevicePlace());
                flAlarmUserHandle.setAlarmData(flAlarmInfo.getAlarmData());
                flAlarmUserHandle.setReportTime(flAlarmInfo.getReportTime());
                flAlarmUserHandle.setDeadline(deadline);
                flAlarmUserHandle.setHandleState(handleState.getCode().longValue());
                flAlarmUserHandle.setFlowId(flAlarmInfo.getFlowId());
                flAlarmUserHandle.setFlowInstanceId(flAlarmInfo.getFlowInstanceId());
                flAlarmUserHandle.setTaskId(newTask.getId());
                flAlarmUserHandle.setUserTaskId(userTaskId);
                flAlarmUserHandle.setIsProcessTask(1L);
                if (isSetSubDeptId) {
                    flAlarmUserHandle.setSubDeptId(roleType != null ? roleType : sysUser.getDeptId());
                }

                if (flowId.equals(FlowConstants.FLOW_ONE_ID)) {
                    List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(
                        Wrappers.<FlAlarmUserHandle>query().lambda()
                            .eq(FlAlarmUserHandle::getFlowId, flowId)
                            .eq(FlAlarmUserHandle::getFlowInstanceId, processInstanceId)
                            .eq(FlAlarmUserHandle::getDelFlag, DelFlagEnum.OK.getCode()));
                    FlAlarmUserHandle handle = flAlarmUserHandles.get(0);
                    flAlarmUserHandle.setHandleResult(handle.getHandleResult());
                    flAlarmUserHandle.setHandleTime(handle.getHandleTime());
                    flAlarmUserHandle.setHandleId(handle.getHandleId());
                }

                flAlarmUserHandleMapper.insert(flAlarmUserHandle);

            }

            //问题上报
        } else {

            //查询当前问题信息
            FlReportInfo flReportInfo = flReportInfoMapper.selectOne(Wrappers.<FlReportInfo>query().lambda()
                .eq(FlReportInfo::getFlowId, flowId)
                .eq(FlReportInfo::getFlowInstanceId, processInstanceId)
                .eq(FlReportInfo::getDelFlag, DelFlagEnum.OK.getCode()));

            //用户
            for (String userName : users) {

                SysUser sysUser = sysUserMapper.selectUserByUserName(userName);
                securityUtil.logInAs(userName);

                //查询任务
                org.activiti.engine.task.Task newTask = taskService.createTaskQuery().
                    processDefinitionKey(flowId).
                    processInstanceId(processInstanceId).
                    taskCandidateUser(sysUser.getUserName()).singleResult();

                FlReportUserHandle flReportUserHandle = new FlReportUserHandle();
                flReportUserHandle.setUserId(sysUser.getUserId());
                flReportUserHandle.setReportInfoId(flReportInfo.getId());
                flReportUserHandle.setProblemPlace(flReportInfo.getProblemPlace());
                flReportUserHandle.setProblemType(flReportInfo.getProblemType());
                flReportUserHandle.setProblemDescribe(flReportInfo.getProblemDescribe());
                flReportUserHandle.setImage(flReportInfo.getImage());
                flReportUserHandle.setReportId(flReportInfo.getReportId());
                flReportUserHandle.setDeadline(deadline);
                flReportUserHandle.setReportTime(flReportInfo.getReportTime());
                flReportUserHandle.setHandleState(handleState.getCode().longValue());
                flReportUserHandle.setFlowId(flReportInfo.getFlowId());
                flReportUserHandle.setFlowInstanceId(flReportInfo.getFlowInstanceId());
                flReportUserHandle.setTaskId(newTask.getId());
                flReportUserHandle.setUserTaskId(userTaskId);
                flReportUserHandle.setIsProcessTask(1L);
                if (isSetSubDeptId) {
                    flReportUserHandle.setSubDeptId(roleType != null ? roleType : sysUser.getDeptId());
                }
                if (flowId.equals(FlowConstants.FLOW_ONE_ID)) {
                    List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(
                        Wrappers.<FlReportUserHandle>query().lambda()
                            .eq(FlReportUserHandle::getFlowId, flowId)
                            .eq(FlReportUserHandle::getFlowInstanceId, processInstanceId)
                            .eq(FlReportUserHandle::getDelFlag, DelFlagEnum.OK.getCode()));
                    FlReportUserHandle report = flReportUserHandles.get(0);
                    flReportUserHandle.setHandleResult(report.getHandleResult());
                    flReportUserHandle.setHandlePic(report.getHandlePic());
                    flReportUserHandle.setHandleTime(report.getHandleTime());
                    flReportUserHandle.setHandleId(report.getHandleId());
                }
                flReportUserHandleMapper.insert(flReportUserHandle);

            }

        }

    }

    /**
     * 拷贝新增流程1的子流程数据
     *
     * @param moduleType        模块类型
     * @param processInstanceId 流程实例id
     * @param userId            用户id
     * @param users             拷贝的用户所在部门
     */
    public void copyFlowOneDeptData(Integer moduleType, String processInstanceId, Long userId, String[] users) {

        //查询当前告警信息
        if (moduleType == 1) {
            List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(
                Wrappers.<FlAlarmUserHandle>query().lambda()
                    .eq(FlAlarmUserHandle::getFlowId, FlowConstants.FLOW_ONE_ID)
                    .eq(FlAlarmUserHandle::getFlowInstanceId, processInstanceId)
                    .eq(FlAlarmUserHandle::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(userId != null, FlAlarmUserHandle::getUserId, userId));

            //根据用户id进行分组
            Map<Long, List<FlAlarmUserHandle>> collect =
                flAlarmUserHandles.stream().collect(Collectors.groupingBy(FlAlarmUserHandle::getUserId));

            for (Long key : collect.keySet()) {
                List<FlAlarmUserHandle> alarmUserHandles = collect.get(key);
                Map<Long, SysUser> map = new HashMap<>();
                for (String userName : users) {
                    SysUser sysUser = sysUserMapper.selectUserByUserName(userName);
                    map.put(sysUser.getDeptId(), sysUser);
                }

                //移除相同子流程部门的数据
                for (FlAlarmUserHandle flAlarmUserHandle : alarmUserHandles) {
                    if (flAlarmUserHandle.getSubDeptId() != null &&
                        map.get(flAlarmUserHandle.getSubDeptId()) != null) {
                        map.remove(flAlarmUserHandle.getSubDeptId());
                    }
                }

                for (FlAlarmUserHandle flAlarmUserHandle : alarmUserHandles) {

                    for (Long depId : map.keySet()) {

                        //为空则设置
                        if (flAlarmUserHandle.getSubDeptId() == null) {

                            flAlarmUserHandle.setSubDeptId(depId);
                            flAlarmUserHandleMapper.updateById(flAlarmUserHandle);

                            //新增
                        } else {

                            FlAlarmUserHandle newFlAlarmUserHandle = new FlAlarmUserHandle();
                            newFlAlarmUserHandle.setUserId(flAlarmUserHandle.getUserId());
                            newFlAlarmUserHandle.setAlarmId(flAlarmUserHandle.getAlarmId());
                            newFlAlarmUserHandle.setDeviceName(flAlarmUserHandle.getDeviceName());
                            newFlAlarmUserHandle.setSerialNumber(flAlarmUserHandle.getSerialNumber());
                            newFlAlarmUserHandle.setDeviceType(flAlarmUserHandle.getDeviceType());
                            newFlAlarmUserHandle.setDevicePlace(flAlarmUserHandle.getDevicePlace());
                            newFlAlarmUserHandle.setAlarmData(flAlarmUserHandle.getAlarmData());
                            newFlAlarmUserHandle.setReportTime(flAlarmUserHandle.getReportTime());
                            newFlAlarmUserHandle.setHandleState(flAlarmUserHandle.getHandleState());
                            newFlAlarmUserHandle.setHandleResult(flAlarmUserHandle.getHandleResult());
                            newFlAlarmUserHandle.setHandleTime(flAlarmUserHandle.getHandleTime());
                            newFlAlarmUserHandle.setHandleId(flAlarmUserHandle.getHandleId());
                            newFlAlarmUserHandle.setFlowId(flAlarmUserHandle.getFlowId());
                            newFlAlarmUserHandle.setFlowInstanceId(flAlarmUserHandle.getFlowInstanceId());
                            newFlAlarmUserHandle.setSubDeptId(depId);
                            newFlAlarmUserHandle.setTaskId(flAlarmUserHandle.getTaskId());
                            newFlAlarmUserHandle.setUserTaskId(flAlarmUserHandle.getUserTaskId());
                            newFlAlarmUserHandle.setCreateBy(flAlarmUserHandle.getCreateBy());
                            newFlAlarmUserHandle.setUpdateBy(flAlarmUserHandle.getUpdateBy());
                            newFlAlarmUserHandle.setIsProcessTask(2L);

                            //查询是否被处理完
                            List<FlAlarmUserHandle> alarmUserHandles1 = flAlarmUserHandleMapper.selectList(
                                Wrappers.<FlAlarmUserHandle>query().lambda()
                                    .eq(FlAlarmUserHandle::getFlowId, FlowConstants.FLOW_ONE_ID)
                                    .eq(FlAlarmUserHandle::getFlowInstanceId, processInstanceId)
                                    .eq(FlAlarmUserHandle::getSubDeptId, depId)
                                    .isNotNull(FlAlarmUserHandle::getHandleId));
                            //处理完了用新处理完的结果
                            if (!alarmUserHandles1.isEmpty()) {
                                FlAlarmUserHandle flAlarmUserHandle1 = alarmUserHandles1.get(0);
                                newFlAlarmUserHandle.setHandleState(flAlarmUserHandle1.getHandleState());
                                newFlAlarmUserHandle.setHandleResult(flAlarmUserHandle1.getHandleResult());
                                newFlAlarmUserHandle.setHandleTime(flAlarmUserHandle1.getHandleTime());
                                newFlAlarmUserHandle.setHandleId(flAlarmUserHandle1.getHandleId());
                            }

                            flAlarmUserHandleMapper.insert(newFlAlarmUserHandle);

                        }

                    }
                }

            }

        } else {

            List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(
                Wrappers.<FlReportUserHandle>query().lambda()
                    .eq(FlReportUserHandle::getFlowId, FlowConstants.FLOW_ONE_ID)
                    .eq(FlReportUserHandle::getFlowInstanceId, processInstanceId)
                    .eq(FlReportUserHandle::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(userId != null, FlReportUserHandle::getUserId, userId));

            //根据用户id进行分组
            Map<Long, List<FlReportUserHandle>> collect =
                flReportUserHandles.stream().collect(Collectors.groupingBy(FlReportUserHandle::getUserId));
            for (Long key : collect.keySet()) {

                List<FlReportUserHandle> reportUserHandles = collect.get(key);
                Map<Long, SysUser> map = new HashMap<>();
                for (String userName : users) {
                    SysUser sysUser = sysUserMapper.selectUserByUserName(userName);
                    map.put(sysUser.getDeptId(), sysUser);
                }
                //移除相同子流程部门的数据
                for (FlReportUserHandle flAlarmUserHandle : reportUserHandles) {
                    if (flAlarmUserHandle.getSubDeptId() != null &&
                        map.get(flAlarmUserHandle.getSubDeptId()) != null) {
                        map.remove(flAlarmUserHandle.getSubDeptId());
                    }
                }

                for (FlReportUserHandle flReportUserHandle : reportUserHandles) {

                    for (Long depId : map.keySet()) {

                        //为空则设置
                        if (flReportUserHandle.getSubDeptId() == null) {

                            flReportUserHandle.setSubDeptId(depId);
                            flReportUserHandleMapper.updateById(flReportUserHandle);

                            //新增
                        } else {

                            FlReportUserHandle newFlReportUserHandle = new FlReportUserHandle();
                            newFlReportUserHandle.setReportInfoId(flReportUserHandle.getReportInfoId());
                            newFlReportUserHandle.setUserId(flReportUserHandle.getUserId());
                            newFlReportUserHandle.setProblemPlace(flReportUserHandle.getProblemPlace());
                            newFlReportUserHandle.setProblemType(flReportUserHandle.getProblemType());
                            newFlReportUserHandle.setProblemDescribe(flReportUserHandle.getProblemDescribe());
                            newFlReportUserHandle.setImage(flReportUserHandle.getImage());
                            newFlReportUserHandle.setReportId(flReportUserHandle.getReportId());
                            newFlReportUserHandle.setReportTime(flReportUserHandle.getReportTime());
                            newFlReportUserHandle.setHandleState(flReportUserHandle.getHandleState());
                            newFlReportUserHandle.setHandleId(flReportUserHandle.getHandleId());
                            newFlReportUserHandle.setHandleTime(flReportUserHandle.getHandleTime());
                            newFlReportUserHandle.setHandleResult(flReportUserHandle.getHandleResult());
                            newFlReportUserHandle.setFlowId(flReportUserHandle.getFlowId());
                            newFlReportUserHandle.setFlowInstanceId(flReportUserHandle.getFlowInstanceId());
                            newFlReportUserHandle.setSubDeptId(depId);
                            newFlReportUserHandle.setTaskId(flReportUserHandle.getTaskId());
                            newFlReportUserHandle.setIsProcessTask(2L);
                            newFlReportUserHandle.setUserTaskId(flReportUserHandle.getUserTaskId());
                            newFlReportUserHandle.setCreateBy(flReportUserHandle.getCreateBy());
                            newFlReportUserHandle.setUpdateBy(flReportUserHandle.getUpdateBy());

                            //查询是否被处理完
                            List<FlReportUserHandle> flReportUserHandles1 = flReportUserHandleMapper.selectList(
                                Wrappers.<FlReportUserHandle>query().lambda()
                                    .eq(FlReportUserHandle::getFlowId, FlowConstants.FLOW_ONE_ID)
                                    .eq(FlReportUserHandle::getFlowInstanceId, processInstanceId)
                                    .eq(FlReportUserHandle::getSubDeptId, depId)
                                    .isNotNull(FlReportUserHandle::getHandleId));
                            //处理完了用新处理完的结果
                            if (!flReportUserHandles1.isEmpty()) {
                                FlReportUserHandle flReportUserHandle1 = flReportUserHandles1.get(0);
                                newFlReportUserHandle.setHandleState(flReportUserHandle1.getHandleState());
                                newFlReportUserHandle.setHandleResult(flReportUserHandle1.getHandleResult());
                                newFlReportUserHandle.setHandleTime(flReportUserHandle1.getHandleTime());
                                newFlReportUserHandle.setHandleId(flReportUserHandle1.getHandleId());
                            }

                            flReportUserHandleMapper.insert(newFlReportUserHandle);

                        }

                    }
                }

            }

        }

    }

    /**
     * 拷贝新增流程2,3别的角色的数据
     *
     * @param moduleType        模块类型
     * @param processInstanceId 流程实例id
     * @param userId            用户id
     * @param types             拷贝的角色类型（1:生态办，2:环保所，3:村建站）
     */
    public void copyFlowTwoOrThreeTypeData(Integer moduleType, String flowId, String processInstanceId, Long userId,
        Long[] types) {

        //查询当前告警信息
        if (moduleType == 1) {
            List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(
                Wrappers.<FlAlarmUserHandle>query().lambda()
                    .eq(FlAlarmUserHandle::getFlowId, flowId)
                    .eq(FlAlarmUserHandle::getFlowInstanceId, processInstanceId)
                    .eq(FlAlarmUserHandle::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(userId != null, FlAlarmUserHandle::getUserId, userId));

            //根据用户id进行分组
            Map<Long, List<FlAlarmUserHandle>> collect =
                flAlarmUserHandles.stream().collect(Collectors.groupingBy(FlAlarmUserHandle::getUserId));

            for (Long key : collect.keySet()) {
                List<FlAlarmUserHandle> alarmUserHandles = collect.get(key);
                Map<Long, Long> map = new HashMap<>();
                for (Long type : types) {
                    map.put(type, type);
                }

                //移除相同角色部门的数据
                for (FlAlarmUserHandle flAlarmUserHandle : alarmUserHandles) {
                    if (flAlarmUserHandle.getSubDeptId() != null &&
                        map.get(flAlarmUserHandle.getSubDeptId()) != null) {
                        map.remove(flAlarmUserHandle.getSubDeptId());
                    }
                }

                for (FlAlarmUserHandle flAlarmUserHandle : alarmUserHandles) {

                    for (Long type : map.keySet()) {

                        //为空则设置
                        if (flAlarmUserHandle.getSubDeptId() == null) {

                            flAlarmUserHandle.setSubDeptId(type);
                            flAlarmUserHandleMapper.updateById(flAlarmUserHandle);

                            //新增
                        } else {

                            FlAlarmUserHandle newFlAlarmUserHandle = new FlAlarmUserHandle();
                            newFlAlarmUserHandle.setUserId(flAlarmUserHandle.getUserId());
                            newFlAlarmUserHandle.setAlarmId(flAlarmUserHandle.getAlarmId());
                            newFlAlarmUserHandle.setDeviceName(flAlarmUserHandle.getDeviceName());
                            newFlAlarmUserHandle.setSerialNumber(flAlarmUserHandle.getSerialNumber());
                            newFlAlarmUserHandle.setDeviceType(flAlarmUserHandle.getDeviceType());
                            newFlAlarmUserHandle.setDevicePlace(flAlarmUserHandle.getDevicePlace());
                            newFlAlarmUserHandle.setAlarmData(flAlarmUserHandle.getAlarmData());
                            newFlAlarmUserHandle.setReportTime(flAlarmUserHandle.getReportTime());
                            newFlAlarmUserHandle.setHandleState(flAlarmUserHandle.getHandleState());
                            newFlAlarmUserHandle.setHandleResult(flAlarmUserHandle.getHandleResult());
                            newFlAlarmUserHandle.setHandleTime(flAlarmUserHandle.getHandleTime());
                            newFlAlarmUserHandle.setHandleId(flAlarmUserHandle.getHandleId());
                            newFlAlarmUserHandle.setFlowId(flAlarmUserHandle.getFlowId());
                            newFlAlarmUserHandle.setFlowInstanceId(flAlarmUserHandle.getFlowInstanceId());
                            newFlAlarmUserHandle.setSubDeptId(type);
                            newFlAlarmUserHandle.setTaskId(flAlarmUserHandle.getTaskId());
                            if (flowId.equals(FlowConstants.FLOW_TWO_ID)) {
                                newFlAlarmUserHandle.setUserTaskId(FlowTwoRoleType.getByCode(type.intValue())
                                    .getFlowTwoTask().getId());
                            } else {
                                newFlAlarmUserHandle.setUserTaskId(FlowThreeRoleType.getByCode(type.intValue())
                                    .getFlowThreeTask().getId());
                            }
                            newFlAlarmUserHandle.setCreateBy(flAlarmUserHandle.getCreateBy());
                            newFlAlarmUserHandle.setUpdateBy(flAlarmUserHandle.getUpdateBy());

                            newFlAlarmUserHandle.setIsProcessTask(2L);

                            //查询是否被处理完
                            List<FlAlarmUserHandle> alarmUserHandles1 = flAlarmUserHandleMapper.selectList(
                                Wrappers.<FlAlarmUserHandle>query().lambda()
                                    .eq(FlAlarmUserHandle::getFlowId, flAlarmUserHandle.getFlowId())
                                    .eq(FlAlarmUserHandle::getFlowInstanceId, processInstanceId)
                                    .eq(FlAlarmUserHandle::getSubDeptId, type)
                                    .isNotNull(FlAlarmUserHandle::getHandleId));
                            //处理完了用新处理完的结果
                            if (!alarmUserHandles1.isEmpty()) {
                                FlAlarmUserHandle flAlarmUserHandle1 = alarmUserHandles1.get(0);
                                newFlAlarmUserHandle.setHandleState(flAlarmUserHandle1.getHandleState());
                                newFlAlarmUserHandle.setHandleResult(flAlarmUserHandle1.getHandleResult());
                                newFlAlarmUserHandle.setHandleTime(flAlarmUserHandle1.getHandleTime());
                                newFlAlarmUserHandle.setHandleId(flAlarmUserHandle1.getHandleId());
                            }

                            flAlarmUserHandleMapper.insert(newFlAlarmUserHandle);

                        }

                    }
                }

            }

        } else {

            List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(
                Wrappers.<FlReportUserHandle>query().lambda()
                    .eq(FlReportUserHandle::getFlowId, flowId)
                    .eq(FlReportUserHandle::getFlowInstanceId, processInstanceId)
                    .eq(FlReportUserHandle::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(userId != null, FlReportUserHandle::getUserId, userId));

            //根据用户id进行分组
            Map<Long, List<FlReportUserHandle>> collect =
                flReportUserHandles.stream().collect(Collectors.groupingBy(FlReportUserHandle::getUserId));
            for (Long key : collect.keySet()) {

                List<FlReportUserHandle> reportUserHandles = collect.get(key);
                Map<Long, Long> map = new HashMap<>();
                for (Long type : types) {
                    map.put(type, type);
                }
                //移除相同子流程部门的数据
                for (FlReportUserHandle flAlarmUserHandle : reportUserHandles) {
                    if (flAlarmUserHandle.getSubDeptId() != null &&
                        map.get(flAlarmUserHandle.getSubDeptId()) != null) {
                        map.remove(flAlarmUserHandle.getSubDeptId());
                    }
                }

                for (FlReportUserHandle flReportUserHandle : reportUserHandles) {

                    for (Long type : map.keySet()) {

                        //为空则设置
                        if (flReportUserHandle.getSubDeptId() == null) {

                            flReportUserHandle.setSubDeptId(type);
                            flReportUserHandleMapper.updateById(flReportUserHandle);

                            //新增
                        } else {

                            FlReportUserHandle newFlReportUserHandle = new FlReportUserHandle();
                            newFlReportUserHandle.setReportInfoId(flReportUserHandle.getReportInfoId());
                            newFlReportUserHandle.setUserId(flReportUserHandle.getUserId());
                            newFlReportUserHandle.setProblemPlace(flReportUserHandle.getProblemPlace());
                            newFlReportUserHandle.setProblemType(flReportUserHandle.getProblemType());
                            newFlReportUserHandle.setProblemDescribe(flReportUserHandle.getProblemDescribe());
                            newFlReportUserHandle.setImage(flReportUserHandle.getImage());
                            newFlReportUserHandle.setReportId(flReportUserHandle.getReportId());
                            newFlReportUserHandle.setReportTime(flReportUserHandle.getReportTime());
                            newFlReportUserHandle.setHandleState(flReportUserHandle.getHandleState());
                            newFlReportUserHandle.setHandleId(flReportUserHandle.getHandleId());
                            newFlReportUserHandle.setHandleTime(flReportUserHandle.getHandleTime());
                            newFlReportUserHandle.setHandleResult(flReportUserHandle.getHandleResult());
                            newFlReportUserHandle.setFlowId(flReportUserHandle.getFlowId());
                            newFlReportUserHandle.setFlowInstanceId(flReportUserHandle.getFlowInstanceId());
                            newFlReportUserHandle.setSubDeptId(type);
                            newFlReportUserHandle.setTaskId(flReportUserHandle.getTaskId());
                            newFlReportUserHandle.setIsProcessTask(2L);
                            newFlReportUserHandle.setCreateBy(flReportUserHandle.getCreateBy());
                            newFlReportUserHandle.setUpdateBy(flReportUserHandle.getUpdateBy());
                            if (flowId.equals(FlowConstants.FLOW_TWO_ID)) {
                                newFlReportUserHandle.setUserTaskId(FlowTwoRoleType.getByCode(type.intValue())
                                    .getFlowTwoTask().getId());
                            } else {
                                newFlReportUserHandle.setUserTaskId(FlowThreeRoleType.getByCode(type.intValue())
                                    .getFlowThreeTask().getId());
                            }

                            //查询是否被处理完
                            List<FlReportUserHandle> flReportUserHandles1 = flReportUserHandleMapper.selectList(
                                Wrappers.<FlReportUserHandle>query().lambda()
                                    .eq(FlReportUserHandle::getFlowId, flReportUserHandle.getFlowId())
                                    .eq(FlReportUserHandle::getFlowInstanceId, processInstanceId)
                                    .eq(FlReportUserHandle::getSubDeptId, type)
                                    .isNotNull(FlReportUserHandle::getHandleId));
                            //处理完了用新处理完的结果
                            if (!flReportUserHandles1.isEmpty()) {
                                FlReportUserHandle flReportUserHandle1 = flReportUserHandles1.get(0);
                                newFlReportUserHandle.setHandleState(flReportUserHandle1.getHandleState());
                                newFlReportUserHandle.setHandleResult(flReportUserHandle1.getHandleResult());
                                newFlReportUserHandle.setHandleTime(flReportUserHandle1.getHandleTime());
                                newFlReportUserHandle.setHandleId(flReportUserHandle1.getHandleId());
                            }

                            flReportUserHandleMapper.insert(newFlReportUserHandle);

                        }

                    }
                }

            }

        }

    }

    /**
     * 根据流程实例id查询设备告警信息
     *
     * @param flowInstanceId 流程实例id
     * @param flowId         流程id
     * @return
     */
    public FlAlarmInfo findAlarmInfoByInstanceId(String flowInstanceId, String flowId) {
        FlAlarmInfo flAlarmInfo = flAlarmInfoMapper.selectOne(Wrappers.<FlAlarmInfo>query().lambda()
            .eq(FlAlarmInfo::getFlowInstanceId, flowInstanceId)
            .eq(FlAlarmInfo::getFlowId, flowId)
            .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode()));
        return flAlarmInfo;
    }

    /**
     * 根据流程实例id查询问题上报信息
     *
     * @param flowInstanceId
     * @param flowId
     * @return
     */
    public FlReportInfo findReportInfoByInstanceId(String flowInstanceId, String flowId) {
        FlReportInfo flReportInfo = flReportInfoMapper.selectOne(Wrappers.<FlReportInfo>query().lambda()
            .eq(FlReportInfo::getFlowInstanceId, flowInstanceId)
            .eq(FlReportInfo::getFlowId, flowId)
            .eq(FlReportInfo::getDelFlag, DelFlagEnum.OK.getCode()));
        return flReportInfo;
    }

    /**
     * 发送短信给园区管委会
     *
     * @param moduleType 模块类型
     * @param tel        电话号码
     * @param paramData  流程数据
     */
    public void sendMessageToParkManager(Integer moduleType, String tel, Object paramData) {
        try {
            if (moduleType == 1) {

                AlarmModuleFlowParam param = (AlarmModuleFlowParam) paramData;
                //组装短信内容  设备类型，报警因子，系统url
                String[] data = new String[] {
                    FlAlarmDeviceTypeEnum.getByCode(param.getDeviceType().intValue()).getDesc(),
                    param.getPointMark(), parkSysInfo.getH5Url() };
                messageService.sendMessage(null, 1, tel, messagesConfig.getAlarmInformUser(), data);

            } else {

                ReportModuleFlowParam param = (ReportModuleFlowParam) paramData;
                SysUser sysUser = sysUserMapper.selectById(param.getReportId());

                //组装短信内容  问题位置，问题名称，系统链接
                String[] data = new String[] { param.getProblemPlace(), param.getPointName(), parkSysInfo.getH5Url() };
                messageService.sendMessage(null, 1, tel, messagesConfig.getProblemInformUser(), data);

            }
        } catch (Exception e) {
            log.error("发送短信给园区管委会，发生异常 -> ", e);
        }
    }

    /**
     * 发送短信给用户
     *
     * @param moduleType     模块类型
     * @param tel            号码
     * @param flowInstanceId 流程实例id
     * @param flowId         流程id
     */
    public void sendMessageToDepart(Integer moduleType, String tel, Object paramData) {
        if (moduleType == 1) {

            AlarmModuleFlowParam param = (AlarmModuleFlowParam) paramData;
            //组装短信内容  设备类型，报警因子，系统url
            String[] data = new String[] { FlAlarmDeviceTypeEnum.getByCode(param.getDeviceType().intValue()).getDesc(),
                param.getPointMark(), parkSysInfo.getH5Url() };
            messageService.sendMessage(null, 1, tel, messagesConfig.getAlarmInformUser(), data);

        } else {
            ReportModuleFlowParam param = (ReportModuleFlowParam) paramData;
            //组装短信内容  问题位置，问题名称，系统链接
            String[] data = new String[] { param.getProblemPlace(), param.getPointName(), parkSysInfo.getH5Url() };
            messageService.sendMessage(null, 1, tel, messagesConfig.getProblemInformUser(), data);

        }
    }

    /**
     * 发送短信给用户
     *
     * @param moduleType     模块类型
     * @param tel            号码
     * @param flowInstanceId 流程实例id
     * @param flowId         流程id
     */
    public void sendMessageToUser(Integer moduleType, String tel, String flowInstanceId, String flowId) {
        try {
            if (moduleType == 1) {

                FlAlarmInfo flAlarmInfo = findAlarmInfoByInstanceId(flowInstanceId, flowId);
                //组装短信内容  设备类型，报警因子，系统url
                String[] data = new String[] {
                    FlAlarmDeviceTypeEnum.getByCode(flAlarmInfo.getDeviceType().intValue()).getDesc(),
                    flAlarmInfo.getPointMark(), parkSysInfo.getH5Url() };
                messageService.sendMessage(null, 1, tel, messagesConfig.getAlarmInformUser(), data);

            } else {

                FlReportInfo flReportInfo = findReportInfoByInstanceId(flowInstanceId, flowId);
                //组装短信内容  问题位置，问题名称，系统链接
                String[] data = new String[] { flReportInfo.getProblemPlace(), flReportInfo.getPointName(),
                    parkSysInfo.getH5Url() };
                messageService.sendMessage(null, 1, tel, messagesConfig.getProblemInformUser(), data);

            }
        } catch (Exception e) {
            log.error("发送短信给用户，发生异常 -> ", e);
        }
    }

    /**
     * 发送短信给大地污水公司
     *
     * @param tel            电话号码
     * @param flowInstanceId 流程实例id
     * @param flowId         流程id
     */
    public void sendMessageToWSCompany(String tel, ReportModuleFlowParam param) {
        try {
            //问题位置，问题名称，问题描述，上报人员，上报时间，请知悉。
            String[] data = new String[] { param.getProblemPlace(), param.getPointName(),
                param.getProblemDescribe(),
                getProblemReportUserName(param.getReportId(), param.getTableId(), param.getTableType()),
                DateUtil.format(param.getReportTime(), "yyyy-MM-dd HH:mm:ss") };
            messageService.sendMessage(null, 1, tel, messagesConfig.getProblemInformWSCompany(), data);
        } catch (Exception e) {
            log.error("发送短信给大地污水公司，发生异常 -> ", e);
        }
    }

    /**
     * 获取问题上报用户名称
     *
     * @param reportId
     * @param tableId
     * @param tableType
     * @return
     */
    public String getProblemReportUserName(Long reportId, Long tableId, Integer tableType) {
        String problemReportUserName = "系统";
        try {
            if (reportId != null) {
                SysUser sysUser = sysUserMapper.selectById(reportId);
                return sysUser.getNickName();
            }
            if (ProblemTableTypeEnum.PATROL_TASK_POINT.getCode().equals(tableType)
                && tableId != null) {
                MyPatrolTaskPoint myPatrolTaskPoint = myPatrolTaskPointMapper.selectById(tableId);
                if (myPatrolTaskPoint == null || myPatrolTaskPoint.getRealExecutorId() == null) {
                    return problemReportUserName;
                }
                SysUser sysUser = sysUserMapper.selectById(myPatrolTaskPoint.getRealExecutorId());
                if (sysUser == null) {
                    return problemReportUserName;
                }
                if (sysUser.getDeptId() != null) {
                    SysDept sysDept = sysDeptMapper.selectById(sysUser.getDeptId());
                    return StrUtil.format("{}（{}）", sysUser.getNickName(),
                        sysDept == null ? "无部门" : sysDept.getDeptName());
                } else {
                    MyPatrolStaff myPatrolStaff = myPatrolStaffMapper.selectOne(
                        Wrappers.<MyPatrolStaff>query().lambda()
                            .eq(MyPatrolStaff::getSysUserId, sysUser.getUserId())
                            .last("LIMIT 1")
                    );
                    return StrUtil.format("{}（{}）", sysUser.getNickName(),
                        myPatrolStaff == null ? "无企业" : myPatrolStaff.getPatrolCompanyName());
                }

            }
        } catch (Exception e) {
            log.error("获取问题上报用户名称，发生异常 -> ", e);
        }
        return problemReportUserName;
    }

    //    /**
    //     * 发送短信给企业
    //     * @param moduleType        模块类型
    //     * @param tel               号码
    //     * @param flowInstanceId    流程实例id
    //     * @param flowId            流程id
    //     * @param companyName       企业名称
    //     * @param date              整改期限
    //     */
    //    public void sendMessageToCompany(Integer moduleType,String tel,String flowInstanceId,String flowId,String companyName,Date date){
    //        if(moduleType==1){
    //
    //            FlAlarmInfo flAlarmInfo = findAlarmInfoByInstanceId(flowInstanceId, flowId);
    //            //企业名称,设备名称,报警问题，报警因子，报警数值，报警时间，整改期限,系统地址
    //            String[] data=new String[]{companyName, flAlarmInfo.getDeviceName(),flAlarmInfo.getAlarmName(),
    //                flAlarmInfo.getPointMark(),flAlarmInfo.getAlarmData()+flAlarmInfo.getUnit(), DateUtil.format(flAlarmInfo.getReportTime(),"yyyy-MM-dd HH:mm:ss"),
    //                DateUtil.format(date,"yyyy-MM-dd"),parkSysInfo.getH5Url()};
    //            messageService.sendMessage(null,1,tel,messagesConfig.getAlarmInformCompany(),data);
    //
    //        }else{
    //
    //            FlReportInfo flReportInfo = findReportInfoByInstanceId(flowInstanceId, flowId);
    //            //企业名称，整改问题，问题描述，整改期限，系统地址
    //            String[] data=new String[]{companyName, flReportInfo.getPointName(),flReportInfo.getProblemDescribe(),
    //                DateUtil.format(date,"yyyy-MM-dd"),parkSysInfo.getH5Url()};
    //            messageService.sendMessage(null,1,tel,messagesConfig.getProblemInformCompany(),data);
    //
    //        }
    //    }
    //
    //
    //    /**
    //     * 发送短信给管理部门
    //     * @param moduleType        模块类型
    //     * @param tel               电话号码
    //     * @param flowInstanceId    流程实例id
    //     * @param flowId            流程id
    //     */
    //    public void sendMessageToDepart(Integer moduleType,String tel,String flowInstanceId,String flowId){
    //        if(moduleType==1){
    //
    //            FlAlarmInfo flAlarmInfo = findAlarmInfoByInstanceId(flowInstanceId, flowId);
    //            //设备类型，报警站点，报警问题，报警因子，报警数值，系统地址
    //            String[] data=new String[]{FlAlarmDeviceTypeEnum.getByCode(flAlarmInfo.getDeviceType().intValue()).getDesc()+"设备",
    //                flAlarmInfo.getDeviceName(),flAlarmInfo.getAlarmName()+flAlarmInfo.getUnit(),flAlarmInfo.getPointMark(),
    //                flAlarmInfo.getAlarmData()+flAlarmInfo.getUnit(),parkSysInfo.getH5Url()};
    //            messageService.sendMessage(null,1,tel,messagesConfig.getAlarmInformDepart(),data);
    //
    //        }else{
    //
    //            FlReportInfo flReportInfo = findReportInfoByInstanceId(flowInstanceId, flowId);
    //            //问题位置，问题名称，问题描述，系统地址
    //            String[] data=new String[]{flReportInfo.getProblemPlace(),flReportInfo.getPointName(),
    //                flReportInfo.getProblemDescribe(),parkSysInfo.getH5Url()};
    //            messageService.sendMessage(null,1,tel,messagesConfig.getProblemInformDepart(),data);
    //
    //        }
    //    }

}
