package com.park.activiti.service.impl;

import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.activiti.service.FlowConvertService;
import com.park.activiti.service.FlowOneService;
import com.park.activiti.service.FlowThreeService;
import com.park.activiti.service.FlowTwoService;
import com.park.common.constant.FlowConstants;
import com.park.common.core.domain.AjaxResult;
import org.activiti.api.task.model.Task;
import org.activiti.api.task.runtime.TaskRuntime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;

/**
 * 流程转化器
 * @Author: WenWeiJing
 * @Date: 2022/1/15
 */
@Service
public class FlowConvertServiceImpl implements FlowConvertService {


    @Autowired
    private FlowOneService  flowOneService;

    @Autowired
    private FlowTwoService flowTwoService;

    @Autowired
    private FlowThreeService flowThreeService;

    @Autowired
    private TaskRuntime  taskRuntime;


    /**
     * 流程转化执行
     * @param   submitFlowVo       动态表单数据
     * @return
     */
    public AjaxResult convertProcess(SubmitFlowVo submitFlowVo) throws ParseException {


        Task task;
        try {
            task = taskRuntime.task(submitFlowVo.getTaskId());
        }catch (Exception e){
            e.printStackTrace();
            return AjaxResult.error("当前任务已处理，请刷新页面获取最新数据");
        }

        switch (submitFlowVo.getFlowId()){
            case FlowConstants.FLOW_ONE_ID:
                return flowOneService.completeTask(task,submitFlowVo);
            case FlowConstants.FLOW_TWO_ID:
                return flowTwoService.completeTask(task,submitFlowVo);
            case FlowConstants.FLOW_THREE_ID:
                return flowThreeService.completeTask(task,submitFlowVo);
            default:
                return AjaxResult.error("流程不存在");
        }
    }
}
