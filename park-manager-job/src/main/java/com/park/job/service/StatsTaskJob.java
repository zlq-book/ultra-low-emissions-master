package com.park.job.service;

import java.util.Date;

import org.springframework.stereotype.Service;

import com.park.biz.manager.StatsManager;
import com.park.common.utils.DateUtils;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 统计报表定时任务
 * @Author: park
 * @Date: 2022/1/13
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class StatsTaskJob {

    private final StatsManager statsManager;

    /**
     * 定时生成上月统计报表
     *
     * @throws Exception
     */
    @XxlJob("generateFirstMonthStatsJobHandler")
    public void generateFirstMonthStatsJobHandler() throws Exception {
        XxlJobHelper.log("XXL-JOB generateFirstMonthStatsJobHandler, start.");
        statsManager.generateFirstMonthStats();
        XxlJobHelper.log("XXL-JOB generateFirstMonthStatsJobHandler, end.");
    }

    /**
     * 定时生成月份统计报表
     *
     * @throws Exception
     */
    @XxlJob("generateMonthStatsJobHandler")
    public void generateMonthStatsJobHandler() throws Exception {
        XxlJobHelper.log("XXL-JOB generateMonthStatsJobHandler, start.");
        // 获取参数
        String param = XxlJobHelper.getJobParam();
        XxlJobHelper.log("接收調度中心参数...[{}]", param);
        Date monthDate = DateUtils.parseDate(param);
        statsManager.generateMonthStats(monthDate);
        XxlJobHelper.log("XXL-JOB generateMonthStatsJobHandler, end.");
    }

}
