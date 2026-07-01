package com.park.activiti.service;

import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.common.core.domain.AjaxResult;
import org.activiti.api.task.model.Task;
import org.activiti.engine.runtime.ProcessInstance;

import java.util.List;

/**
 * @Author: WangHaiLin
 * @Date: 2023/7/21
 */
public interface FlowFourService {

    /**
     * 启动流程
     * @param  moduleType  启动的模块
     * @return
     */
    ProcessInstance startFlow(Integer moduleType, Object param);

    /**
     * 执行任务
     * @param task
     * @param param
     * @return
     */
    AjaxResult completeTask(Task task, SubmitFlowVo param);
}
