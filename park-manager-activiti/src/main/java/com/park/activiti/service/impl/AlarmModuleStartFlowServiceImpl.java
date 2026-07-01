package com.park.activiti.service.impl;

import java.util.List;

import cn.hutool.core.lang.UUID;
import com.park.activiti.service.FlowFourService;
import org.activiti.engine.TaskService;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.FlAlarmInfo;
import com.park.activiti.domain.FlAlarmUserHandle;
import com.park.activiti.domain.dto.AlarmModuleFlowParam;
import com.park.activiti.domain.util.SecurityUtil;
import com.park.activiti.mapper.FlAlarmInfoMapper;
import com.park.activiti.mapper.FlAlarmUserHandleMapper;
import com.park.activiti.service.AlarmModuleStartFlowService;
import com.park.activiti.service.FlowOneService;
import com.park.activiti.service.FlowTwoService;
import com.park.common.constant.FlowConstants;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.eventCenter.FlAlarmInfoOrReportInfoState;
import com.park.common.enums.eventCenter.FlowThreeRoleType;
import com.park.common.enums.eventCenter.FlowTwoRoleType;
import com.park.common.enums.eventCenter.HandleState;
import com.park.common.exception.base.BaseException;
import com.park.system.mapper.SysUserMapper;

/**
 * 设备告警模块启动流程
 * @Author: WenWeiJing
 * @Date: 2022/1/18
 */
@Service
public class AlarmModuleStartFlowServiceImpl implements AlarmModuleStartFlowService {

    @Autowired
    private FlAlarmInfoMapper  flAlarmInfoMapper;

    @Autowired
    private FlAlarmUserHandleMapper flAlarmUserHandleMapper;

    @Autowired
    private TaskService taskService;

    @Autowired
    private FlowOneService  flowOneService;

    @Autowired
    private FlowTwoService flowTwoService;

    @Autowired
    private FlowThreeServiceImpl  flowThreeService;

    //测试流程4：预警流程
    @Autowired
    private FlowFourServiceImpl flowFourService;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private SecurityUtil securityUtil;

    /**
     * 启动流程
     * @param param
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    public long startFlow(AlarmModuleFlowParam  param){

        //构建告警信息数据
        FlAlarmInfo flAlarmInfo = new FlAlarmInfo();
        flAlarmInfo.setAlarmContent(param.getAlarmContent());
        flAlarmInfo.setDataType(param.getDataType());
        flAlarmInfo.setDeviceId(param.getDeviceId());
        flAlarmInfo.setDeviceName(param.getDeviceName());
        flAlarmInfo.setSerialNumber(param.getSerialNumber());
        flAlarmInfo.setDeviceType(param.getDeviceType());
        flAlarmInfo.setDevicePlace(param.getDevicePlace());
        flAlarmInfo.setSensor(param.getSensor());
        flAlarmInfo.setAlarmData(param.getAlarmData());
        flAlarmInfo.setAlarmName(param.getAlarmName());
        flAlarmInfo.setUnit(param.getUnit());
        flAlarmInfo.setAlarmSize(1L);
        flAlarmInfo.setReportTime(param.getReportTime());
        flAlarmInfo.setLastReportTime(param.getLastReportTime());
        flAlarmInfo.setFlowId(param.getFlowId());
        flAlarmInfo.setState((long)FlAlarmInfoOrReportInfoState.WAIT.getCode());
        flAlarmInfo.setPointSerialNumber(param.getPointSerialNumber());
        flAlarmInfo.setPointName(param.getPointName());
        flAlarmInfo.setPointPlace(param.getPointPlace());
        flAlarmInfo.setPointType(param.getPointType());
        flAlarmInfo.setPointMark(param.getPointMark());
        flAlarmInfo.setPointLongitude(param.getPointLongitude());
        flAlarmInfo.setPointLatitude(param.getPointLatitude());
        flAlarmInfo.setPointLongitudeEnd(param.getPointLongitudeEnd());
        flAlarmInfo.setPointLatitudeEnd(param.getPointLatitudeEnd());

        List<String> data = null;
        //获取流程类型（目前有三种流程类型）
        switch (param.getFlowId()){
            case FlowConstants.FLOW_ONE_ID:
                //启动流程1
                data = flowOneService.startFlow(1,param);
                break;
            case FlowConstants.FLOW_TWO_ID:
                //启动流程2
                data=flowTwoService.startFlow(1,param);
                break;
            case FlowConstants.FLOW_THREE_ID:
                //启动流程3
                data=flowThreeService.startFlow(1,param);
                break;
            case FlowConstants.FLOW_Four_ID:
                //启动流程4
                ProcessInstance processInstance = flowFourService.startFlow(1, param);
                System.out .println("流程定义id：" +processInstance.getProcessDefinitionId());
                System.out.println("流程实例id：" + processInstance.getId());
                System.out.println("当前活动Id：" + processInstance.getActivityId());
                System.out.println("当前流程节点名称：" + processInstance.getName());

                break;
            default:
                throw new BaseException("不存在的流程");
        }
        String instanceId= data.get(0);

        //暂时设置随机id
        //String instanceId = String.valueOf(UUID.randomUUID());


        flAlarmInfo.setFlowId(param.getFlowId());
        //添加随机id
        flAlarmInfo.setFlowInstanceId(instanceId);
        flAlarmInfoMapper.insert(flAlarmInfo);

        for (int i=1;i<data.size();i++){
            String[] split = data.get(i).split(";");
            String userTaskId = split[0];
            String[] users = split[1].split(",");
            for (String userName:users) {

                securityUtil.logInAs(userName);
                SysUser sysUser = sysUserMapper.selectOne(Wrappers.<SysUser>query().lambda()
                    .eq(SysUser::getUserName, userName)
                    .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode()));
                //查询当前开始实例任务
                Task task = taskService.createTaskQuery().
                    processDefinitionKey(param.getFlowId()).
                    processInstanceId(instanceId).
                    taskCandidateUser(userName).singleResult();
//                List<Task> tasks = taskService.createTaskQuery().
//                    processDefinitionKey(param.getFlowId()).
//                    processInstanceId(instanceId).
//                    taskCandidateUser(userName).list();
//                Task task=tasks.get(0);
                FlAlarmUserHandle flAlarmUserHandle = new FlAlarmUserHandle();
                flAlarmUserHandle.setUserId(sysUser.getUserId());
                flAlarmUserHandle.setAlarmId(flAlarmInfo.getId());
                flAlarmUserHandle.setDeviceName(param.getDeviceName());
                flAlarmUserHandle.setSerialNumber(param.getSerialNumber());
                flAlarmUserHandle.setDeviceType(param.getDeviceType());
                flAlarmUserHandle.setDevicePlace(param.getDevicePlace());
                flAlarmUserHandle.setAlarmData(param.getAlarmData());
                flAlarmUserHandle.setReportTime(param.getReportTime());
                flAlarmUserHandle.setHandleState(HandleState.WAIT.getCode().longValue());
                flAlarmUserHandle.setFlowId(param.getFlowId());
                flAlarmUserHandle.setFlowInstanceId(instanceId);
                flAlarmUserHandle.setTaskId(task.getId());
                flAlarmUserHandle.setUserTaskId(userTaskId);
                flAlarmUserHandle.setIsProcessTask(1L);
                switch (param.getFlowId()){
                    case FlowConstants.FLOW_TWO_ID:
                        flAlarmUserHandle.setSubDeptId(FlowTwoRoleType.getByUserTaskId(userTaskId).getCode().longValue());
                        break;
                    case FlowConstants.FLOW_THREE_ID:
                        flAlarmUserHandle.setSubDeptId(FlowThreeRoleType.getByUserTaskId(userTaskId).getCode().longValue());
                        break;
                }
                flAlarmUserHandleMapper.insert(flAlarmUserHandle);

            }
        }

//        switch (param.getFlowId()){
//            case FlowConstants.FLOW_TWO_ID:
//                //流程补充数据
//                flowTwoService.supplementaryData(1,instanceId);
//                break;
//            case FlowConstants.FLOW_THREE_ID:
//                //流程补充数据
//                flowThreeService.supplementaryData(1,instanceId);
//                break;
//        }

        return flAlarmInfo.getId();
    }
}
