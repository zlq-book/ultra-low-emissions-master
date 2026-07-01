package com.park.activiti.serviceTask;

import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.FlAlarmUserHandle;
import com.park.activiti.domain.FlReportUserHandle;
import com.park.activiti.domain.WorkflowFormdata;
import com.park.activiti.domain.dto.FlowOneKPOV;
import com.park.activiti.mapper.FlAlarmUserHandleMapper;
import com.park.activiti.mapper.FlReportUserHandleMapper;
import com.park.activiti.mapper.WorkflowFormdataMapper;
import com.park.activiti.service.impl.FlowCommonService;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.FlowOneConstants;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.SysRoleEnum;
import com.park.common.enums.eventCenter.FlowOneTask;
import com.park.common.enums.eventCenter.HandleState;
import com.park.common.utils.StringUtils;
import com.park.system.service.ISysUserService;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 *
 * 分配环保负责人serviceTask
 * @Author: WenWeiJing
 * @Date: 2022/1/14
 */
@Service("allotHbsPrincipal")
@Slf4j
public class AllotHbsPrincipal implements JavaDelegate {

    @Autowired
    private RuntimeService runtimeService;

    @Autowired
    private ISysUserService  iSysUserService;

    @Autowired
    private WorkflowFormdataMapper  workflowFormdataMapper;

    @Autowired
    private FlAlarmUserHandleMapper  flAlarmUserHandleMapper;

    @Autowired
    private AddUserTaskAysnc  addUserTaskAysnc;

    @Autowired
    private FlReportUserHandleMapper  flReportUserHandleMapper;

    @Autowired
    private FlowCommonService  flowCommonService;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void execute(DelegateExecution delegateExecution) {

        String processInstanceId = delegateExecution.getProcessInstanceId();

        //查询环保所负责人
        List<SysUser> hbsUsers = iSysUserService.selectUserListByRole(SysRoleEnum.HBS_MANAGER.getCode());
        String showValue="";
        String value="";
        String tel="";
        for (SysUser user:hbsUsers) {
            showValue+=(user.getNickName()+",");
            value+=(user.getUserName()+",");
            if(StringUtils.isNotBlank(user.getPhonenumber())){
                tel+=user.getPhonenumber()+",";
            }
        }
        showValue=showValue.substring(0,showValue.length()-1);
        value=value.substring(0,value.length()-1);

        String uuid = IdUtil.randomUUID();
        WorkflowFormdata formDataDTO = new WorkflowFormdata();
        formDataDTO.setControlName("通知环保所负责人");
        formDataDTO.setType("input");
        formDataDTO.setControlId("SYSTEM_CREATE");
        formDataDTO.setControlValue(value);
        formDataDTO.setControlShowValue(showValue);
        formDataDTO.setFormKey(FlowOneTask.FO_MEND_FAIL.getId());
        formDataDTO.setTaskNodeName(FlowOneTask.FO_MEND_FAIL.getName());
        formDataDTO.setFlowInstanceId(processInstanceId);
        formDataDTO.setBatchNo(uuid);
        workflowFormdataMapper.insert(formDataDTO);

        Map<String, Object> variablesMap = runtimeService.getVariables(processInstanceId);
        FlowOneKPOV  flowOneKPOV = (FlowOneKPOV)variablesMap.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);
        flowOneKPOV.setHbsPrincipal(value);
        //更新流程变量
        runtimeService.setVariables(processInstanceId,variablesMap);

        //更新当前流程实例状态数据
        if(flowOneKPOV.getModuleType()==1){
            List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(Wrappers.<FlAlarmUserHandle>query().lambda()
                .eq(FlAlarmUserHandle::getFlowId, FlowConstants.FLOW_ONE_ID)
                .eq(FlAlarmUserHandle::getFlowInstanceId, processInstanceId));
            for (FlAlarmUserHandle flAlarmUserHandle:flAlarmUserHandles) {
                flAlarmUserHandle.setHandleState(HandleState.INFORM.getCode().longValue());
                flAlarmUserHandle.setIsProcessTask(2L);
                flAlarmUserHandleMapper.updateById(flAlarmUserHandle);
            }
        }else{
            List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(Wrappers.<FlReportUserHandle>query().lambda()
                .eq(FlReportUserHandle::getFlowId, FlowConstants.FLOW_ONE_ID)
                .eq(FlReportUserHandle::getFlowInstanceId, processInstanceId));
            for (FlReportUserHandle flReportUserHandle:flReportUserHandles) {
                flReportUserHandle.setHandleState(HandleState.INFORM.getCode().longValue());
                flReportUserHandle.setIsProcessTask(2L);
                flReportUserHandleMapper.updateById(flReportUserHandle);
            }
        }


        String[] split = value.split(",");

        //新增用户任务
        addUserTaskAysnc.addUserTask(flowOneKPOV.getModuleType(), FlowConstants.FLOW_ONE_ID,
            split, FlowOneTask.FO_ASSIGN_EXECUTOR.getId(),processInstanceId, HandleState.INFORM);


        if(!tel.equals("")){
            tel=tel.substring(0,tel.length()-1);
            //发送短信通知用户
            flowCommonService.sendMessageToUser(flowOneKPOV.getModuleType(),tel,processInstanceId, FlowConstants.FLOW_ONE_ID);
//            //发送短信给管理部门
//            flowCommonService.sendMessageToDepart(flowOneKPOV.getModuleType(),tel,processInstanceId, FlowConstants.FLOW_ONE_ID);
        }

    }
}
