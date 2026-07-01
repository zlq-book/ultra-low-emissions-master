package com.park.activiti.service.impl;

import java.util.List;

import org.activiti.engine.TaskService;
import org.activiti.engine.task.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.FlReportInfo;
import com.park.activiti.domain.FlReportUserHandle;
import com.park.activiti.domain.dto.ReportModuleFlowParam;
import com.park.activiti.domain.util.SecurityUtil;
import com.park.activiti.mapper.FlReportInfoMapper;
import com.park.activiti.mapper.FlReportUserHandleMapper;
import com.park.activiti.service.FlowOneService;
import com.park.activiti.service.FlowTwoService;
import com.park.activiti.service.ReportModuleStartFlowService;
import com.park.common.constant.FlowConstants;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.eventCenter.FlowThreeRoleType;
import com.park.common.enums.eventCenter.FlowTwoRoleType;
import com.park.common.enums.eventCenter.HandleState;
import com.park.common.exception.base.BaseException;
import com.park.system.mapper.SysUserMapper;

/**
 * 问题上报启动流程
 * @Author: WenWeiJing
 * @Date: 2022/1/18
 */
@Service
public class ReportModuleStartFlowServiceImpl implements ReportModuleStartFlowService {

    @Autowired
    private FlReportInfoMapper  flReportInfoMapper;

    @Autowired
    private FlReportUserHandleMapper  flReportUserHandleMapper;

    @Autowired
    private TaskService taskService;

    @Autowired
    private FlowOneService  flowOneService;

    @Autowired
    private FlowTwoService flowTwoService;

    @Autowired
    private FlowThreeServiceImpl  flowThreeService;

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
    public long startFlow(ReportModuleFlowParam param){

        FlReportInfo flReportInfo = new FlReportInfo();
        flReportInfo.setProblemPlace(param.getProblemPlace());
        flReportInfo.setProblemType(param.getProblemType().longValue());
        flReportInfo.setProblemDescribe(param.getProblemDescribe());
        flReportInfo.setImage(param.getImage());
        flReportInfo.setReportId(param.getReportId());
        flReportInfo.setReportTime(param.getReportTime());
        flReportInfo.setState(0L);
        flReportInfo.setProblemSource(param.getProblemSource().longValue());
        flReportInfo.setTableType(param.getTableType().longValue());
        flReportInfo.setTableId(param.getTableId());
        flReportInfo.setPointSerialNumber(param.getPointSerialNumber());
        flReportInfo.setPointName(param.getPointName());
        flReportInfo.setPointPlace(param.getPointPlace());
        flReportInfo.setPointMark(param.getPointMark());
        flReportInfo.setPointType(param.getPointType());
        flReportInfo.setPointLongitude(param.getPointLongitude());
        flReportInfo.setPointLatitude(param.getPointLatitude());
        flReportInfo.setPointLongitudeEnd(param.getPointLongitudeEnd());
        flReportInfo.setPointLatitudeEnd(param.getPointLatitudeEnd());

        List<String> data = null;
        switch (param.getFlowId()){
            case FlowConstants.FLOW_ONE_ID:
                //启动流程1
                data = flowOneService.startFlow(2,param);
                break;
            case FlowConstants.FLOW_TWO_ID:
                //启动流程2
                data=flowTwoService.startFlow(2,param);
                break;
            case FlowConstants.FLOW_THREE_ID:
                //启动流程3
                data=flowThreeService.startFlow(2,param);
                break;
            default:
                throw new BaseException("不存在的流程");
        }
        String instanceId= data.get(0);

        flReportInfo.setFlowId(param.getFlowId());
        flReportInfo.setFlowInstanceId(instanceId);
        flReportInfoMapper.insert(flReportInfo);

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
                FlReportUserHandle flReportUserHandle = new FlReportUserHandle();
                flReportUserHandle.setUserId(sysUser.getUserId());
                flReportUserHandle.setReportInfoId(flReportInfo.getId());
                flReportUserHandle.setProblemPlace(flReportInfo.getProblemPlace());
                flReportUserHandle.setProblemType(flReportInfo.getProblemType());
                flReportUserHandle.setProblemDescribe(flReportInfo.getProblemDescribe());
                flReportUserHandle.setImage(flReportInfo.getImage());
                flReportUserHandle.setReportId(flReportInfo.getReportId());
                flReportUserHandle.setReportTime(flReportInfo.getReportTime());
                flReportUserHandle.setHandleState(HandleState.WAIT.getCode().longValue());
                flReportUserHandle.setFlowId(param.getFlowId());
                flReportUserHandle.setFlowInstanceId(instanceId);
                flReportUserHandle.setTaskId(task.getId());
                flReportUserHandle.setUserTaskId(userTaskId);
                flReportUserHandle.setIsProcessTask(1L);

                switch (param.getFlowId()){
                    case FlowConstants.FLOW_TWO_ID:
                        flReportUserHandle.setSubDeptId(FlowTwoRoleType.getByUserTaskId(userTaskId).getCode().longValue());
                        break;
                    case FlowConstants.FLOW_THREE_ID:
                        flReportUserHandle.setSubDeptId(FlowThreeRoleType.getByUserTaskId(userTaskId).getCode().longValue());
                        break;
                }

                flReportUserHandleMapper.insert(flReportUserHandle);

            }
        }

//        switch (param.getFlowId()){
//            case FlowConstants.FLOW_TWO_ID:
//                //流程补充数据
//                flowTwoService.supplementaryData(2,instanceId);
//                break;
//            case FlowConstants.FLOW_THREE_ID:
//                //启动流程3
//                flowThreeService.supplementaryData(2,instanceId);
//                break;
//        }

        return flReportInfo.getId();
    }
}
