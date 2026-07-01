package com.park.job.service.jiaPu;

import com.park.biz.manager.DeviceManager;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @Description: 设备数据同步定时任务
 * @Author: whl
 * @Date: 2024/12/5
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DeviceDataSyncJob {

    private final DeviceManager deviceManager;

    /**
     * 夹浦雨量计设备数据同步
     */

    @XxlJob("syncFlowmeterDeviceData")
    public void syncFlowmeterDeviceData() throws Exception {
        XxlJobHelper.log("XXL-JOB syncFlowmeterDeviceData, start.");
        deviceManager.syncFlowmeterDeviceData();
        XxlJobHelper.log("XXL-JOB syncFlowmeterDeviceData, end.");
    }


    /**
     * 夹浦雨量计设备1、2传感器数据同步
     */
    @XxlJob("syncFlowmeterDeviceSensorData")
    public void syncFlowmeterDeviceSensorData() throws Exception {
        XxlJobHelper.log("XXL-JOB syncFlowmeterDeviceSensorData, start.");
        deviceManager.syncFlowmeterOneDeviceSensorData();
        deviceManager.syncFlowmeterTwoDeviceSensorData();
        XxlJobHelper.log("XXL-JOB syncFlowmeterDeviceSensorData, end.");
    }



    /**
     * 夹浦雨水设备数据同步
     */
    @XxlJob("syncJPRainWaterPipeDevice")
    public void syncJPRainWaterPipeDevice() throws Exception {
        XxlJobHelper.log("XXL-JOB syncJPRainWaterPipeDevice, start.");
        deviceManager.syncJPRainWaterPipeDevice();
        XxlJobHelper.log("XXL-JOB syncJPRainWaterPipeDevice, end.");
    }


    /**
     * 夹浦雨水设备传感器数据同步
     */
    @XxlJob("syncJPRainWaterPipeDeviceSensor")
    public void syncJPRainWaterPipeDeviceSensor() throws Exception {
        XxlJobHelper.log("XXL-JOB syncJPRainWaterPipeDeviceSensor, start.");
        deviceManager.syncJPRainWaterPipeDeviceSensor();
        XxlJobHelper.log("XXL-JOB syncJPRainWaterPipeDeviceSensor, end.");
    }


    /**
     * 夹浦污水设备数据同步
     */
    @XxlJob("syncJPSewagePipeDevice")
    public void syncJPSewagePipeDevice() throws Exception {
        XxlJobHelper.log("XXL-JOB syncJPSewagePipeDevice, start.");
        deviceManager.syncJPSewagePipeDevice();
        XxlJobHelper.log("XXL-JOB syncJPSewagePipeDevice, end.");
    }


    /**
     * 夹浦污水设备传感器数据同步
     */
    @XxlJob("syncJPSewagePipeDeviceSensor")
    public void syncJPSewagePipeDeviceSensor() throws Exception {
        XxlJobHelper.log("XXL-JOB syncJPSewagePipeDeviceSensor, start.");
        deviceManager.syncJPSewagePipeDeviceSensor();
        XxlJobHelper.log("XXL-JOB syncJPSewagePipeDeviceSensor, end.");
    }
}
