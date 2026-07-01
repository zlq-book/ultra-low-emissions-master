package com.park.activiti.service;

import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.common.core.domain.AjaxResult;
import org.activiti.api.task.model.Task;

import java.util.List;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/16
 */
public interface FlowThreeService {

    /**
     * 启动流程
     * @param  moduleType  启动的模块
     * @return
     */
    List<String> startFlow(Integer moduleType,Object param);

//    /**
//     * 开启完流程，数据插入完之后执行补充数据方法
//     * @param moduleType            模块类型
//     * @param processInstance       流程id
//     */
//    void supplementaryData(Integer moduleType,String processInstance);

    /**
     * 执行任务
     * @param task
     * @param param
     * @return
     */
    AjaxResult completeTask(Task task, SubmitFlowVo param);
}
