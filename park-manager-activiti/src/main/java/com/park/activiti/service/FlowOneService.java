package com.park.activiti.service;

import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.common.core.domain.AjaxResult;
import org.activiti.api.task.model.Task;

import java.text.ParseException;
import java.util.List;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/15
 */
public interface FlowOneService {

    /**
     * 启动流程
     * @param  moduleType  启动的模块
     * @return
     */
    List<String> startFlow(Integer moduleType, Object paramData);

    /**
     * 执行任务
     * @param task
     * @param param
     * @return
     */
    AjaxResult completeTask(Task task, SubmitFlowVo param) throws ParseException;

}
