package com.park.job.service.shaoXing;

import com.park.biz.service.drain.IDrainClassificationAlarmService;
import com.park.biz.service.drain.IDrainClassificationGradedService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @ClassName DrainTaskJob
 * @Description 排口分级管理定时任务
 * @Author fanxq
 * @Date 2024/9/14 11:22
 * @Version 1.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DrainTaskJob {
    private final IDrainClassificationAlarmService iDrainClassificationAlarmService;
    private final IDrainClassificationGradedService iDrainClassificationGradedService;

    /*
     * 批量插入或者更新智能监控数据
     * @author fanxq
     * @exception
     * @date 2024/9/14 11:25
     */
    @XxlJob("insertListHandleJobHandler")
    public void insertListHandleJobHandler() throws Exception {
        XxlJobHelper.log("XXL-JOB insertListHandleJobHandler, start.");
        iDrainClassificationAlarmService.insertList();
        XxlJobHelper.log("XXL-JOB insertListHandleJobHandler, end.");
    }

    /*
     * 分级管理评价列表更新
     * @author fanxq
     * @exception
     * @date 2024/9/19 10:49
     */
    @XxlJob("updateGradedHandleJobHandler")
    public void updateGradedHandleJobHandler() throws Exception {
        XxlJobHelper.log("XXL-JOB updateGradedHandleJobHandler, start.");
        iDrainClassificationGradedService.updateGraded();
        XxlJobHelper.log("XXL-JOB updateGradedHandleJobHandler, end.");
    }
}
