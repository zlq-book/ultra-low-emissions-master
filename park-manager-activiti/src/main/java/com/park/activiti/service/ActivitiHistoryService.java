package com.park.activiti.service;

import com.park.activiti.domain.WorkflowFormdata;
import com.park.activiti.domain.dto.ActivitiHighLineDTO;
import com.park.activiti.domain.vo.WorkflowFormdataVo;

import java.util.List;

/**
 * 获取流程图历史信息数据
 */
public interface ActivitiHistoryService {

    /**
     * 获取流程图历史高亮信息节点
     * @param instanceId
     * @return
     */
    ActivitiHighLineDTO gethighLine(String instanceId);


    /**
     * 查询历史表单数据
     * @param instanceId
     * @return
     */
    List<WorkflowFormdataVo> historyFormDataShow(String instanceId);
}
