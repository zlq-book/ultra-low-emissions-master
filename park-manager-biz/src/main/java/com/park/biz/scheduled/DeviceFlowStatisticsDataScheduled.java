package com.park.biz.scheduled;

import com.park.biz.manager.DeviceTotalFlowManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * @Description: 流量统计
 * @Author: wanghailin
 * @Date: 2024/12/05
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Component
public class DeviceFlowStatisticsDataScheduled {
    private final DeviceTotalFlowManager deviceTotalFlowManager;
    /**
     * 每日流量统计
     */
    @Scheduled(cron="0 55 23 * * ? ")   //每日23点55分执行
    public void syncDeviceTotalFlowTodayData() throws Exception {
        log.info("XXL-JOB syncDeviceTotalFlowTodayData, start.");
        deviceTotalFlowManager.syncDeviceTotalFlowTodayData();
        log.info("XXL-JOB syncDeviceTotalFlowTodayData, end.");
    }

}
