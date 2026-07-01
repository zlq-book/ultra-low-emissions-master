package com.park.activiti.listener;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.FlAlarmInfo;
import com.park.activiti.domain.FlAlarmUserHandle;
import com.park.activiti.domain.FlReportInfo;
import com.park.activiti.domain.FlReportUserHandle;
import com.park.activiti.domain.dto.FlowOneKPOV;
import com.park.activiti.domain.dto.FlowThreeKPOV;
import com.park.activiti.domain.dto.FlowTwoKPOV;
import com.park.activiti.mapper.FlAlarmInfoMapper;
import com.park.activiti.mapper.FlAlarmUserHandleMapper;
import com.park.activiti.mapper.FlReportInfoMapper;
import com.park.activiti.mapper.FlReportUserHandleMapper;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.FlowOneConstants;
import com.park.common.enums.eventCenter.HandleState;
import com.park.common.utils.StringUtils;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.ExecutionListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 流程结束监听器(监听所有流程结束)
 * @Author: WenWeiJing
 * @Date: 2022/1/21
 */
@Component("flowEndListener")
public class FlowEndListener implements ExecutionListener {

    @Autowired
    private RuntimeService runtimeService;

    @Autowired
    private FlAlarmInfoMapper  flAlarmInfoMapper;

    @Autowired
    private FlReportInfoMapper  flReportInfoMapper;

    @Autowired
    private FlReportUserHandleMapper  flReportUserHandleMapper;

    @Autowired
    private FlAlarmUserHandleMapper  flAlarmUserHandleMapper;

    @Override
    public void notify(DelegateExecution delegateExecution) {
        //流程实例id
        String processInstanceId = delegateExecution.getProcessInstanceId();
        Map<String, Object> variablesMap = runtimeService.getVariables(processInstanceId);
        Object obj = variablesMap.get(FlowOneConstants.GLOBAL_PROCESS_VARIABLE);
        Integer moduleType=null;
        String flowId=null;
        if(obj instanceof FlowOneKPOV){
            FlowOneKPOV flowOneKPOV=(FlowOneKPOV)obj;
            moduleType=flowOneKPOV.getModuleType();
            flowId= FlowConstants.FLOW_ONE_ID;
        }
        if(obj instanceof FlowTwoKPOV){
            FlowTwoKPOV flowTwoKPOV=(FlowTwoKPOV)obj;
            moduleType=flowTwoKPOV.getModuleType();
            flowId= FlowConstants.FLOW_TWO_ID;
        }
        if(obj instanceof FlowThreeKPOV){
            FlowThreeKPOV flowThreeKPOV=(FlowThreeKPOV)obj;
            moduleType=flowThreeKPOV.getModuleType();
            flowId= FlowConstants.FLOW_THREE_ID;
        }

        //设备告警
        if(moduleType==1){

            FlAlarmInfo flAlarmInfo = flAlarmInfoMapper.selectOne(Wrappers.<FlAlarmInfo>query().lambda()
                .eq(FlAlarmInfo::getFlowId, flowId)
                .eq(FlAlarmInfo::getFlowInstanceId, processInstanceId));

            if(flAlarmInfo.getState()==0L){
                flAlarmInfo.setState(1L);
            }else{
                flAlarmInfo.setState(3L);
            }
            flAlarmInfo.setFilingTime(new Date());
            flAlarmInfoMapper.updateById(flAlarmInfo);

            LambdaQueryWrapper<FlAlarmUserHandle> eq = Wrappers.<FlAlarmUserHandle>query().lambda()
                .eq(FlAlarmUserHandle::getFlowId, flowId)
                .eq(FlAlarmUserHandle::getFlowInstanceId, processInstanceId);

            //将状态改为处置完成
            List<FlAlarmUserHandle> flAlarmUserHandles = flAlarmUserHandleMapper.selectList(eq);
            for (FlAlarmUserHandle flAlarmUserHandle : flAlarmUserHandles) {
                if(  !flAlarmUserHandle.getHandleState().equals(HandleState.FINISH.getCode().longValue())
                    || !flAlarmUserHandle.getHandleState().equals(HandleState.MISS.getCode().longValue())
                  ){
                    flAlarmUserHandle.setHandleState(HandleState.FINISH.getCode().longValue());
                    flAlarmUserHandleMapper.updateById(flAlarmUserHandle);
                }
            }

        }else{

            FlReportInfo flReportInfo = flReportInfoMapper.selectOne(Wrappers.<FlReportInfo>query().lambda()
                .eq(FlReportInfo::getFlowId, flowId)
                .eq(FlReportInfo::getFlowInstanceId, processInstanceId));

            if(flReportInfo.getState()==0L){
                flReportInfo.setState(1L);
            }else{
                flReportInfo.setState(3L);
            }
            flReportInfo.setFilingTime(new Date());
            flReportInfoMapper.updateById(flReportInfo);


            LambdaQueryWrapper<FlReportUserHandle> eq = Wrappers.<FlReportUserHandle>query().lambda()
                .eq(FlReportUserHandle::getFlowId, flowId)
                .eq(FlReportUserHandle::getFlowInstanceId,processInstanceId);

            //更新当前流程实例下所有处置数据
            List<FlReportUserHandle> flReportUserHandles = flReportUserHandleMapper.selectList(eq);
            for (FlReportUserHandle flReportUserHandle : flReportUserHandles) {
                if(  !flReportUserHandle.getHandleState().equals(HandleState.FINISH.getCode().longValue())
                  || !flReportUserHandle.getHandleState().equals(HandleState.MISS.getCode().longValue())
                  ){
                    flReportUserHandle.setHandleState(HandleState.FINISH.getCode().longValue());
                    flReportUserHandleMapper.updateById(flReportUserHandle);
                }

            }

        }
    }
}
