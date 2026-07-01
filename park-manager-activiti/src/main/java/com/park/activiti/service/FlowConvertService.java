package com.park.activiti.service;

import com.park.activiti.domain.vo.SubmitFlowVo;
import com.park.common.core.domain.AjaxResult;
import org.activiti.api.task.model.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/15
 */
public interface FlowConvertService {

    /**
     * 流程转化执行
     *
     * @param flowId
     * @param task
     * @param param
     * @return
     */
    AjaxResult convertProcess(SubmitFlowVo submitFlowVo) throws ParseException;

}
