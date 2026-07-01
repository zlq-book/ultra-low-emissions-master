package com.park.biz.scheduled;

import com.park.biz.manager.CompanyGradedManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * @Description: 企业分级情况统计服务定时任务
 * @Author: cdl
 * @Date: 2024/6/3
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Component
public class CompanyGradedTaskScheduled {

    private final CompanyGradedManager companyGradedManager;

    /**
     * 定时生成企业分级情况统计
     *
     * @throws Exception
     */
    @Scheduled(cron="0 0 2 * * ?")   //每小时执行一次
    public void generateCompanyGradedJobHandler() throws Exception {
        log.info("XXL-JOB generateCompanyGradedJobHandler, start.");
        companyGradedManager.countProblemScore();
        log.info("XXL-JOB generateCompanyGradedJobHandler, end.");
    }
}
