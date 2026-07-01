package com.park.biz.scheduled;

import com.park.biz.manager.AlarmManager;
import com.park.biz.manager.DeviceManager;
import com.park.biz.service.emission.ILowDcsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * @Description: 设备数据同步定时任务
 * @Author: wanghailin
 * @Date: 2024/8/12
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Component
public class DeviceDataScheduled {
    private final DeviceManager deviceManager;
    private final AlarmManager alarmManager;
    private final ILowDcsService iLowDcsService;
    /**
     * 夹浦雨量计设备数据同步
     */
//    @Scheduled(cron="0 0 */1 * * ?")   //每小时执行一次 0 0 */1 * * ?
//    public void syncFlowmeterDeviceData() throws Exception {
//        log.info("XXL-JOB syncFlowmeterDeviceData, start.");
//        deviceManager.syncFlowmeterDeviceData();
//        log.info("XXL-JOB syncFlowmeterDeviceData, end.");
//    }
//
//
//    /**
//     * 夹浦雨量计设备1、2传感器数据同步
//     */
//    @Scheduled(cron="0 0 */1 * * ?")   //每小时执行一次
//    public void syncFlowmeterDeviceSensorData() throws Exception {
//        log.info("XXL-JOB syncFlowmeterDeviceSensorData, start.");
//        deviceManager.syncFlowmeterOneDeviceSensorData();
//        deviceManager.syncFlowmeterTwoDeviceSensorData();
//        log.info("XXL-JOB syncFlowmeterDeviceSensorData, end.");
//    }
//
//
//
//    /**
//     * 夹浦雨水设备数据同步
//     */
//    @Scheduled(cron="0 0 */1 * * ?")   //每小时执行一次 0 0 */1 * * ?
//    public void syncJPRainWaterPipeDevice() throws Exception {
//        log.info("XXL-JOB syncJPRainWaterPipeDevice, start.");
//        deviceManager.syncJPRainWaterPipeDevice();
//        log.info("XXL-JOB syncJPRainWaterPipeDevice, end.");
//    }
//
//
//    /**
//     * 夹浦雨水设备传感器数据同步
//     */
//    @Scheduled(cron="0 0/15 * * * ?")   //每15分钟执行一次
//    public void syncJPRainWaterPipeDeviceSensor() throws Exception {
//        log.info("XXL-JOB syncJPRainWaterPipeDeviceSensor, start.");
//        deviceManager.syncJPRainWaterPipeDeviceSensor();
//        log.info("XXL-JOB syncJPRainWaterPipeDeviceSensor, end.");
//    }
//
//
//    /**
//     * 夹浦污水设备数据同步
//     */
//    @Scheduled(cron="0 0/30 * * * ?")   //每小时执行一次 0 0/30 * * * ?
//    public void syncJPSewagePipeDevice() throws Exception {
//        log.info("XXL-JOB syncJPSewagePipeDevice, start.");
//        deviceManager.syncJPSewagePipeDevice();
//        log.info("XXL-JOB syncJPSewagePipeDevice, end.");
//    }
//
//
//    /**
//     * 夹浦污水设备传感器数据同步
//     */
//    @Scheduled(cron="0 0/1 * * * ? ")   //每30分钟执行一次 0 0/30 * * * ?
//    public void syncJPSewagePipeDeviceSensor() throws Exception {
//        log.info("XXL-JOB syncJPSewagePipeDeviceSensor, start.");
//        deviceManager.syncJPSewagePipeDeviceSensor();
//        log.info("XXL-JOB syncJPSewagePipeDeviceSensor, end.");
//    }
//
//    @Scheduled(cron="0 0 0/2 * * ?")   //每隔2小时执行一次
//    public void syncAlarmHikVisionData() throws Exception {
//        log.info("XXL-JOB syncSewagePipeCourseDeviceSensorJobHandler, start.");
//        alarmManager.syncAlarmHikVisionData();
//        log.info("XXL-JOB syncSewagePipeCourseDeviceSensorJobHandler, end.");
//    }
//
//    /**
//     * 恒蓝云设备数据同步
//     */
//    @Scheduled(cron="0 0 */1 * * ?")   //每小时执行一次 0 0 */1 * * ?
//    public void syncHLYDevice() throws Exception {
//        log.info("XXL-JOB syncHLYDevice, start.");
//        deviceManager.syncHLYDevice();
//        log.info("XXL-JOB syncHLYDevice, end.");
//    }
//
//
//    /**
//     * 恒蓝云设备传感器数据同步
//     */
//    @Scheduled(cron="0 0/30 * * * ?")   //每30分钟执行一次
//    public void syncHLYDeviceSensor() throws Exception {
//        log.info("XXL-JOB syncHLYDeviceSensor, start.");
//        deviceManager.syncHLYDeviceSensor();
//        log.info("XXL-JOB syncHLYDeviceSensor, end.");
//    }

    @Scheduled(cron="0 */1 * * * ?")   //每1分钟执行一次
    public void synBluetronCurrentData() throws Exception {
        log.info("XXL-JOB synBluetronCurrentData, start.");
        iLowDcsService.synBluetronCurrentData();
        log.info("XXL-JOB synBluetronCurrentData, end.");
    }

    @Scheduled(cron = "0 0 0 * * ?")   //每0点执行
    public void synBluetronAttributeData() throws Exception {
        log.info("XXL-JOB synBluetronAttributeData, start.");
        iLowDcsService.synBluetronAttributeData();
        log.info("XXL-JOB synBluetronAttributeData, end.");
    }
}
