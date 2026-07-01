package com.park.activiti.service;

import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.common.core.domain.AjaxResult;
import org.activiti.api.task.model.Task;

import java.util.List;

/**
 * @Author: wanghailin
 * @Date: 2023/12/1
 */
public interface FlowFiveService {

    /**
     * 启动流程
     * @param  moduleType  启动的模块
     * @return
     */
    List<String> startFlow(Integer moduleType, Object param);


    /**
     * 执行任务
     * @param task
     * @param param
     * @return
     */
    AjaxResult completeTask(Task task, SubmitFlowVo param);

}
