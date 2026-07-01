package com.park.job.service.haiNing;

import com.park.biz.manager.CompanyGradedManager;
import com.park.common.utils.DateUtils;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * @Description: 企业分级情况统计服务定时任务
 * @Author: cdl
 * @Date: 2024/6/3
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CompanyGradedTaskJob {

    private final CompanyGradedManager companyGradedManager;

    /**
     * 定时生成企业分级情况统计
     *
     * @throws Exception
     */
    @XxlJob("generateCompanyGradedJobHandler")
    public void generateCompanyGradedJobHandler() throws Exception {
        XxlJobHelper.log("XXL-JOB generateCompanyGradedJobHandler, start.");
        companyGradedManager.countProblemScore();
        XxlJobHelper.log("XXL-JOB generateCompanyGradedJobHandler, end.");
    }
}
