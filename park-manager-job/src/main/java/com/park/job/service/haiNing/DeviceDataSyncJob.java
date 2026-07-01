//package com.park.job.service.haiNing;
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
//     * 海宁管网水质监测设备数据同步
//     */
//    @XxlJob("syncPipeCourseDeviceJobHandler")
//    public void syncPipeCourseDevice() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncPipeCourseDeviceJobHandler, start.");
//        deviceManager.syncPipeDevice();
//        XxlJobHelper.log("XXL-JOB syncPipeCourseDeviceJobHandler, end.");
//    }
//
//
//    /**
//     * 海宁管网水质监测设备传感器数据同步
//     */
//    @XxlJob("syncPipeCourseDeviceSensorJobHandler")
//    public void syncPipeCourseDeviceSensor() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncPipeCourseDeviceSensorJobHandler, start.");
//        deviceManager.syncPipeDeviceSensor();
//        XxlJobHelper.log("XXL-JOB syncPipeCourseDeviceSensorJobHandler, end.");
//    }
//
//    /**
//     * 海宁浮标站设备数据同步
//     */
//    @XxlJob("syncBuoyCourseDeviceJobHandler")
//    public void syncBuoyCourseDevice() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncBuoyCourseDeviceJobHandler, start.");
//        deviceManager.syncBuoyDevice();
//        XxlJobHelper.log("XXL-JOB syncBuoyCourseDeviceJobHandler, end.");
//    }
//
//
//    /**
//     * 海宁浮标站设备传感器数据同步
//     */
//    @XxlJob("syncBuoyCourseDeviceSensorJobHandler")
//    public void syncBuoyCourseDeviceSensor() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncBuoyCourseDeviceSensorJobHandler, start.");
//        deviceManager.syncBuoyDeviceSensor();
//        XxlJobHelper.log("XXL-JOB syncBuoyCourseDeviceSensorJobHandler, end.");
//    }
//
//
//    /**
//     * 海宁河道微站设备数据同步
//     */
//    @XxlJob("syncRiverCourseDeviceJobHandler")
//    public void syncRiverDevice() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncRiverCourseDeviceJobHandler, start.");
//        deviceManager.syncRiverDevice();
//        XxlJobHelper.log("XXL-JOB syncRiverCourseDeviceJobHandler, end.");
//    }
//
//
//    /**
//     * 海宁河道微站设备传感器数据同步
//     */
//    @XxlJob("syncRiverCourseDeviceSensorJobHandler")
//    public void syncRiverCourseDeviceSensor() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncRiverCourseDeviceSensorJobHandler, start.");
//        deviceManager.syncRiverDeviceSensor();
//        XxlJobHelper.log("XXL-JOB syncRiverCourseDeviceSensorJobHandler, end.");
//    }
//
//
//    /**
//     * 海宁雨量计设备数据同步
//     */
//    @XxlJob("syncRainCourseDeviceJobHandler")
//    public void syncRainDevice() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncRainCourseDeviceJobHandler, start.");
//        deviceManager.syncHnRainDevice();
//        XxlJobHelper.log("XXL-JOB syncRainCourseDeviceJobHandler, end.");
//    }
//
//
//    /**
//     * 海宁雨量计设备传感器数据同步
//     */
//    @XxlJob("syncRainCourseDeviceSensorJobHandler")
//    public void syncRainCourseDeviceSensor() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncRainCourseDeviceSensorJobHandler, start.");
//        deviceManager.syncHnRainDeviceSensor();
//        XxlJobHelper.log("XXL-JOB syncRainCourseDeviceSensorJobHandler, end.");
//    }
//
//
//    /**
//     * 企业雨排口阀门监测设备数据同步
//     */
//    @XxlJob("syncValveCourseDeviceJobHandler")
//    public void syncValveDevice() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncValveCourseDeviceJobHandler, start.");
//        deviceManager.syncValveDevice();
//        XxlJobHelper.log("XXL-JOB syncValveCourseDeviceJobHandler, end.");
//    }
//
//
//    /**
//     * 企业雨排口阀门监测设备传感器数据同步
//     */
//    @XxlJob("syncValveCourseDeviceSensorJobHandler")
//    public void syncValveCourseDeviceSensor() throws Exception {
//        XxlJobHelper.log("XXL-JOB syncValveCourseDeviceSensorJobHandler, start.");
//        deviceManager.syncValveDeviceSensor();
//        XxlJobHelper.log("XXL-JOB syncValveCourseDeviceSensorJobHandler, end.");
//    }
//}
