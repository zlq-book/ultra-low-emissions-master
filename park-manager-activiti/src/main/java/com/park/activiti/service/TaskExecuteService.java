package com.park.activiti.service;

import com.park.activiti.domain.dto.ActWorkflowFormDataDTO;
import com.park.activiti.domain.vo.ProcessHistoryVo;
import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.common.core.domain.AjaxResult;

import java.text.ParseException;
import java.util.List;

/**
 * 任务执行器
 * @Author: WenWeiJing
 * @Date: 2022/1/14
 */
public interface TaskExecuteService {


    /**
     * 渲染表单
     * @param flowId
     * @param taskId
     * @return
     */
    AjaxResult<List<ActWorkflowFormDataDTO>> formDataShow(String flowId, String taskId);

    /**
     * 执行任务
     *
     * @param submitFlowVo
     * @return
     */
    AjaxResult executeTask(SubmitFlowVo submitFlowVo) throws ParseException;


    /**
     * 流程历史
     * @param flowInstanceId
     * @return
     */
    AjaxResult<List<ProcessHistoryVo>>  processHistory(String flowInstanceId);


    /**
     * 修改流程为处置中状态
     * @param moduleType
     * @param id
     * @return
     * @throws ParseException
     */
    AjaxResult updateDoingState(Integer moduleType,Integer id) ;
}
