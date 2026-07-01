package com.park.activiti.service;

import com.park.activiti.domain.dto.ReportModuleFlowParam;

/**
 * 问题上报模块启动流程
 * @Author: WenWeiJing
 * @Date: 2022/1/18
 */
public interface ReportModuleStartFlowService {

    /**
     * 启动流程
     * @param param
     * @return
     */
    long startFlow(ReportModuleFlowParam param);

}
