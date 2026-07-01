//package com.park.job.service;
//
//import org.springframework.stereotype.Service;
//
//import com.park.biz.manager.DeviceManager;
//import com.xxl.job.core.context.XxlJobHelper;
//import com.xxl.job.core.handler.annotation.XxlJob;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//
///**
// * @Description: 设备数据同步定时任务
// * @Author: park
// * @Date: 2022/1/13
// */
//@Slf4j
//@Service
//@RequiredArgsConstructor
//public class DeviceDataSyncJob {
//
//    private final DeviceManager deviceManager;
//
//
//
//    /**
//     * 同步污水零直排-智慧河道-埭溪设备数据同步
//     */
//    @XxlJob("syncRiverCourseDeviceJobHandler")
//    public void syncRiverCourseDevice() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncRiverCourseDeviceJobHandler, start.");
//        deviceManager.syncDaixiRiverDevice();
//        XxlJobHelper.log("XXL-JOB syncRiverCourseDeviceJobHandler, end.");
//    }
//
//
//    /**
//     * 同步污水零直排-智慧河道-埭溪设备传感器数据同步
//     */
//    @XxlJob("syncRiverCourseDeviceSensorJobHandler")
//    public void syncRiverCourseDeviceSensor() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncRiverCourseDeviceSensorJobHandler, start.");
//        deviceManager.syncDaixiRiverDeviceSensor();
//        XxlJobHelper.log("XXL-JOB syncRiverCourseDeviceSensorJobHandler, end.");
//    }
//
//
//
//    /**
//     * 同步污水零直排-雨水管控-埭溪设备数据同步
//     */
//    @XxlJob("syncRainControllerDeviceJobHandler")
//    public void syncRainControllerDevice() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncRainControllerDeviceJobHandler, start.");
//        deviceManager.syncRainDevice();
//        XxlJobHelper.log("XXL-JOB syncRainControllerDeviceJobHandler, end.");
//    }
//
//
//    /**
//     * 同步污水零直排-雨水管控-埭溪设备传感器数据同步
//     */
//    @XxlJob("syncRainControllerDeviceSensorJobHandler")
//    public void syncRainControllerDeviceSensor() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncRainControllerDeviceSensorJobHandler, start.");
//        deviceManager.syncRainDeviceSensor();
//        XxlJobHelper.log("XXL-JOB syncRainControllerDeviceSensorJobHandler, end.");
//    }
//}
