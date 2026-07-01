package com.park.job.service;

import com.park.biz.manager.UpstreamDataManager;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @Description: 企业、阀门数据同步上流定时任务
 * @Author: whl
 * @Date: 2023/11/16
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UpstreamDataSyncJob {

    private final UpstreamDataManager upstreamDataManager;



    /**
     * 企业基础信息同步到省上游
     */
    @XxlJob("CompanyDataSyncJobHandler")
    public void CompanyDataSync() throws Exception {
        XxlJobHelper.log("XXL-JOB CompanyDataSyncJobHandler, start.");
        upstreamDataManager.CompanyDataSync();
        XxlJobHelper.log("XXL-JOB CompanyDataSyncJobHandler, end.");
    }


    /**
     * 企业关联设备信息同步到省上游
     */
    @XxlJob("valverelationDataSyncJobHandler")
    public void valverelationDataSync() throws Exception {
        XxlJobHelper.log("XXL-JOB valverelationDataSyncJobHandler, start.");
        upstreamDataManager.valverelationDataSync();
        XxlJobHelper.log("XXL-JOB valverelationDataSyncJobHandler, end.");
    }

    /**
     * 阀门监控信息同步到省上游
     */
    @XxlJob("operationlogDataSyncJobHandler")
    public void operationlogDataSync() throws Exception {
        XxlJobHelper.log("XXL-JOB operationlogDataSyncJobHandler, start.");
        upstreamDataManager.operationlogDataSync();
        XxlJobHelper.log("XXL-JOB operationlogDataSyncJobHandler, end.");
    }
}
