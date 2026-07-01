package com.park.activiti.service;

import com.park.activiti.domain.dto.AlarmModuleFlowParam;

/**
 * 设备告警模块启动流程
 * @Author: WenWeiJing
 * @Date: 2022/1/18
 */
public interface AlarmModuleStartFlowService {

    /**
     * 启动流程
     * @param param
     * @return
     */
    long startFlow(AlarmModuleFlowParam param);

}
