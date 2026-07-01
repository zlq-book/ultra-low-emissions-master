package com.park.job.service;

import org.springframework.stereotype.Service;

import com.park.biz.service.patrol.IPatrolTaskService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 巡检任务处理定时任务
 * @Author: park
 * @Date: 2022/1/13
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PatrolTaskJob {

    private final IPatrolTaskService patrolTaskService;

    /**
     * 处理过期巡检任务
     */
    @XxlJob("taskExpiredHandleJobHandler")
    public void taskExpiredHandleJobHandler() throws Exception {
        XxlJobHelper.log("XXL-JOB taskExpiredHandleJobHandler, start.");
        patrolTaskService.taskExpiredHandle();
        XxlJobHelper.log("XXL-JOB taskExpiredHandleJobHandler, end.");
    }

    /*
     * 任务提醒短信
     * @author fanxq
     * @exception
     * @date 2023/8/31 16:58
     */
    @XxlJob("taskSendMessageJobHandler")
    public void taskSendMessageJobHandler() throws Exception {
        XxlJobHelper.log("XXL-JOB taskSendMessageJobHandler, start.");
        patrolTaskService.taskSendMessage();
        XxlJobHelper.log("XXL-JOB taskSendMessageJobHandler, end.");
    }
}
