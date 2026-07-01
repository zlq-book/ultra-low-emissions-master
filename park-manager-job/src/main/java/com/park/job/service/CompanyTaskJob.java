package com.park.job.service;

import org.springframework.stereotype.Service;

import com.park.biz.manager.CompanyDrainRecordManager;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 企业定时任务
 * @Author: park
 * @Date: 2022/1/13
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CompanyTaskJob {

    private final CompanyDrainRecordManager companyDrainRecordManager;

    /**
     * 定时生成上月设备监测的企业月排水量
     * @throws Exception
     */
    @XxlJob("generateFirstMonthCompanyDrainRecordJobHandler")
    public void generateFirstMonthCompanyDrainRecordJobHandler() throws Exception {
        XxlJobHelper.log("XXL-JOB generateFirstMonthCompanyDrainRecordJobHandler, start.");
        companyDrainRecordManager.generateFirstMonthCompanyDrainRecord();
        XxlJobHelper.log("XXL-JOB generateFirstMonthCompanyDrainRecordJobHandler, end.");
    }

}
