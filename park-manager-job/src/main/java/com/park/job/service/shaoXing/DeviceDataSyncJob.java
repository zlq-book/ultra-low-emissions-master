//package com.park.job.service.shaoXing;
//
//import com.park.biz.manager.DeviceManager;
//import com.xxl.job.core.context.XxlJobHelper;
//import com.xxl.job.core.handler.annotation.XxlJob;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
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
//     * 绍兴水质监测设备数据同步
//     */
//    @XxlJob("syncSXRiverCourseDeviceJobHandler")
//    public void syncSXRiverCourseDevice() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncSXRiverCourseDeviceJobHandler, start.");
//        deviceManager.syncSXRiverDevice();
//        deviceManager.syncSXRiverDataDayDevice();
//        XxlJobHelper.log("XXL-JOB syncSXRiverCourseDeviceJobHandler, end.");
//    }
//
//
//    /**
//     * 绍兴水质监测设备传感器数据同步
//     */
//    @XxlJob("syncSXRiverCourseDeviceSensorJobHandler")
//    public void syncSXRiverCourseDeviceSensor() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncSXRiverCourseDeviceSensorJobHandler, start.");
//        deviceManager.syncSXRiverDeviceSensor();
//        deviceManager.syncSXRiverDataHourDeviceSensor();
//        XxlJobHelper.log("XXL-JOB syncSXRiverCourseDeviceSensorJobHandler, end.");
//    }
//
//
//    /**
//     * 企业废水监测设备数据同步(小时数据同步)
//     */
//    @XxlJob("syncSXWasteWaterHourDataCourseDeviceJobHandler")
//    public void syncSXWasteWaterHourDataCourseDevice() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncSXWasteWaterHourDataCourseDeviceJobHandler, start.");
//        deviceManager.syncSXWasteWaterHourDataDevice();//通用小时数据
//        deviceManager.syncSXWasteWaterHourDataWithParameterDevice();//会稽山
//        XxlJobHelper.log("XXL-JOB syncSXWasteWaterHourDataCourseDeviceJobHandler, end.");
//    }
//
//
//    /**
//     * 企业废水监测设备传感器数据同步(小时数据同步)
//     */
//    @XxlJob("syncSXWasteWaterHourDataCourseDeviceSensorJobHandler")
//    public void syncSXWasteWaterHourDataCourseDeviceSensor() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncSXWasteWaterHourDataCourseDeviceSensorJobHandler, start.");
//        deviceManager.syncSXWasteWaterHourDataDeviceSensor();
//        deviceManager.syncSXWasteWaterHourDataWithParameterDeviceSensor();
//        XxlJobHelper.log("XXL-JOB syncSXWasteWaterHourDataCourseDeviceSensorJobHandler, end.");
//    }
//
//    /**
//     * 企业废水监测设备数据同步(日数据同步) 每天0点执行一次
//     */
//    @XxlJob("syncSXWasteWaterDayDataCourseDeviceJobHandler")
//    public void syncSXWasteWaterDayDataCourseDevice() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncSXWasteWaterDayDataCourseDeviceJobHandler, start.");
//        deviceManager.syncSXWasteWaterDayDataDevice();//通用天数据
//        XxlJobHelper.log("XXL-JOB syncSXWasteWaterDayDataCourseDeviceJobHandler, end.");
//    }
//
//    /**
//     * 企业废水监测设备传感器数据同步(日数据同步) 每天0点执行一次
//     */
//    @XxlJob("syncSXWasteWaterDayDataCourseDeviceSensorJobHandler")
//    public void syncSXWasteWaterDayDataCourseDeviceSensor() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncSXWasteWaterDayDataCourseDeviceSensorJobHandler, start.");
//        deviceManager.syncSXWasteWaterDayDataDeviceSensor();
//        XxlJobHelper.log("XXL-JOB syncSXWasteWaterDayDataCourseDeviceSensorJobHandler, end.");
//    }
//
//    /**
//     * 雨水管网设备数据同步
//     */
//    @XxlJob("syncRainWaterPipeCourseDeviceJobHandler")
//    public void syncRainWaterPipeCourseDevice() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncRainWaterPipeCourseDeviceJobHandler, start.");
//        deviceManager.syncRainWaterPipeDevice();
//        XxlJobHelper.log("XXL-JOB syncRainWaterPipeCourseDeviceJobHandler, end.");
//    }
//
//    /**
//     * 雨水管网设备传感器数据同步
//     */
//    @XxlJob("syncRainWaterPipeCourseDeviceSensorJobHandler")
//    public void syncRainWaterPipeCourseDeviceSensor() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncRainWaterPipeCourseDeviceSensorJobHandler, start.");
//        deviceManager.syncRainWaterPipeDeviceSensor();
//        XxlJobHelper.log("XXL-JOB syncRainWaterPipeCourseDeviceSensorJobHandler, end.");
//    }
//    /**
//     * 污水管网设备数据同步
//     */
//    @XxlJob("syncSewagePipeCourseDeviceJobHandler")
//    public void syncSewagePipeCourseDevice() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncSewagePipeCourseDeviceJobHandler, start.");
//        deviceManager.syncSewagePipeDevice();
//        XxlJobHelper.log("XXL-JOB syncSewagePipeCourseDeviceJobHandler, end.");
//    }
//
//    /**
//     * 污水管网设备传感器数据同步
//     */
//    @XxlJob("syncSewagePipeCourseDeviceSensorJobHandler")
//    public void syncSewagePipeCourseDeviceSensor() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncSewagePipeCourseDeviceSensorJobHandler, start.");
//        deviceManager.syncSewagePipeDeviceSensor();
//        XxlJobHelper.log("XXL-JOB syncSewagePipeCourseDeviceSensorJobHandler, end.");
//    }
//}
