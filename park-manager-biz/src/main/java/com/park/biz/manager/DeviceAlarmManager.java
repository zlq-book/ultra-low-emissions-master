package com.park.biz.manager;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;

import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.FlAlarmInfo;
import com.park.activiti.domain.dto.AlarmModuleFlowParam;
import com.park.activiti.mapper.FlAlarmInfoMapper;
import com.park.activiti.service.AlarmModuleStartFlowService;
import com.park.biz.domain.dto.SensorReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.biz.domain.dto.SensorWarnRecordDto;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.entity.drain.DrainSensor;
import com.park.biz.mapper.DrainDeviceMapper;
import com.park.biz.mapper.DrainSensorMapper;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.SysConfigConstants;
import com.park.common.core.service.ConfigService;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.FlAlarmDataTypeEnum;
import com.park.common.enums.FlAlarmNameEnum;
import com.park.common.enums.PointTypeEnum;
import com.park.common.enums.device.DeviceStatusEnum;
import com.park.common.enums.device.DeviceTypeEnum;
import com.park.common.enums.eventCenter.FlAlarmInfoOrReportInfoState;
import com.park.common.utils.DateUtils;
import com.park.common.utils.DoubleUtil;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 设备预警处理
 * @Author: park
 * @Date: 2022/1/11
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DeviceAlarmManager {

    private final DrainDeviceMapper drainDeviceMapper;
    private final DrainSensorMapper drainSensorMapper;
    private final FlAlarmInfoMapper flAlarmInfoMapper;

    private final AlarmModuleStartFlowService alarmModuleStartFlowService;
    private final InfluxDbManager influxDbManager;
    private final ConfigService configService;
    private final DeviceSewageWaterAlarmManager sewageWaterAlarmManager;

    /**
     * 设备传感器数据报警
     */
    @Async
    public void deviceSensorDataAlarm(DrainDevice device, SensorReportDataDto dto) {
        try {
            //设备离线判断，若设备处于离线状态，则不做报警处理
            if(device.getDeviceStatus().equals(1)){
                return;
            }
            boolean isNormal = true;
            for (SensorAndValveReportDataContentDto content : dto.getContentList()) {
                //获取传感器
                DrainSensor sensor = drainSensorMapper.selectOne(
                    Wrappers.<DrainSensor>query().lambda()
                        .eq(DrainSensor::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(DrainSensor::getDeviceId, device.getId())
                        .eq(DrainSensor::getSensorName, content.getSensorName())
                );
                if (sensor == null) {
                    return;
                }
                //判断是否符合设备报警规则
//                boolean isAlarm = dataIsAlarm(content.getSensorValue(), sensor.getSensorWarningMinValue(),
//                    sensor.getSensorWarningMaxValue());
                //根据不同设备传感器的报警设置规则，判断是否符合设备报警规则
                boolean isAlarm = dataIsAlarmByRule(content.getSensorValue(), sensor);
                //isAlarm = true时说明该设备需要报警
                if (isAlarm) {
                    isNormal = false;
                    deviceAlarmHandle(device, sensor, content.getSensorValue(), dto.getReportTime());
                }

                //判断是否触发雨水规则预警
                sewageWaterAlarmManager.waterRuleAlarm(device, sensor,
                    content.getSensorValue(), dto.getReportTime());

                //判断是否触发污水规则预警
                sewageWaterAlarmManager.sewageRuleAlarm(device, sensor,
                    content.getSensorValue(), dto.getReportTime());
            }

            //更新设备信息
            DrainDevice editDrainDevice = new DrainDevice();
            editDrainDevice.setId(device.getId());
            editDrainDevice.setDeviceStatus(isNormal ?
                DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.ALARM.getCode());
            editDrainDevice.setDataReportTime(dto.getReportTime());
            editDrainDevice.setUpdateTime(DateUtils.getNowDate());
            drainDeviceMapper.updateById(editDrainDevice);
        } catch (Exception e) {
            log.error("设备传感器数据报警处理，异常 -> ", e);
        }
    }

    /**
     * 判断设备传感器数据是否预警
     */
    private boolean dataIsAlarm(Double reportValue, BigDecimal sensorWarningMinValue,
        BigDecimal sensorWarningMaxValue) {
        try {
            if (reportValue == null || reportValue == 0) {
                return false;
            }
            if (sensorWarningMinValue != null && reportValue < sensorWarningMinValue.doubleValue()) {
                return true;
            }
            if (sensorWarningMaxValue != null && reportValue > sensorWarningMaxValue.doubleValue()) {
                return true;
            }
        } catch (Exception e) {
            log.error("判断设备传感器数据是否预警，异常 -> ", e);
        }
        return false;
    }


    /**
     * 判断设备传感器数据是否预警(根据设置好的预警规则判断)
     */
    private boolean dataIsAlarmByRule(Double reportValue, DrainSensor sensor) {
        try {
            //
            if (reportValue == null || reportValue == 0) {
                return false;
            }
            //获取对应传感器所对应的预警规则，判断预警规则类型后，进行预警判断
            switch (sensor.getRuleType()){
                case 0:
                    //默认没有设置预警规则
                    return false;
                case 1:
                    //等于
                    if (reportValue == sensor.getSensorWarningMinValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 2:
                    //大于（包含）
                    if (reportValue >= sensor.getSensorWarningMinValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 3:
                    //大于（不包含）
                    if (reportValue > sensor.getSensorWarningMinValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 4:
                    //小于（包含）
                    if (reportValue <= sensor.getSensorWarningMinValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 5:
                    //小于（不包含）
                    if (reportValue < sensor.getSensorWarningMinValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 6:
                    //介于之间（包含）
                    if (reportValue >= sensor.getSensorWarningMinValue().doubleValue() &&
                    reportValue <= sensor.getSensorWarningMaxValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 7:
                    //介于之间（不包含）
                    if (reportValue > sensor.getSensorWarningMinValue().doubleValue() &&
                        reportValue < sensor.getSensorWarningMaxValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 8:
                    //介于之外（包含）
                    if (reportValue <= sensor.getSensorWarningMinValue().doubleValue() ||
                    reportValue >= sensor.getSensorWarningMaxValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 9:
                    //介于之外（不包含）
                    if (reportValue < sensor.getSensorWarningMinValue().doubleValue() ||
                        reportValue > sensor.getSensorWarningMaxValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                default:
                    log.info("传感器预警规则不规范");
            }
        } catch (Exception e) {
            log.error("判断设备传感器数据是否预警，异常 -> ", e);
        }
        return false;
    }

    /**
     * 设备传感器数据触发预警
     * 将设备传感器报警数据，存储到数据库中
     */
    private synchronized void deviceAlarmHandle(DrainDevice drainDevice,
        DrainSensor drainSensor, Double reportValue, Date reportTime) {
        try {
            if (drainDevice == null || drainSensor == null) {
                return;
            }
            //获取该设备传感器最近X分钟的设备预警
            FlAlarmInfo flAlarmInfo = flAlarmInfoMapper.selectOne(
                Wrappers.<FlAlarmInfo>query().lambda()
                    .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(FlAlarmInfo::getDeviceId, drainDevice.getId())
                    .eq(FlAlarmInfo::getDataType, FlAlarmDataTypeEnum.DEVICE.getCode())
                    .eq(FlAlarmInfo::getSensor, drainSensor.getSensorName())
                    .in(FlAlarmInfo::getState, Arrays.asList(
                        FlAlarmInfoOrReportInfoState.WAIT.getCode(),
                        FlAlarmInfoOrReportInfoState.WELL.getCode()
                    ))
                    .orderByDesc(FlAlarmInfo::getLastReportTime)
                    .last("limit 1")
            );
            //过滤过期数据
            if (flAlarmInfo != null && reportTime.before(flAlarmInfo.getLastReportTime())) {
                return;
            }
            //sys_Config表中查询出报警正常间隔时间
            int alarmNormalIntervalValue = Integer.valueOf(configService.getConfigValue(
                SysConfigConstants.ALARM_NORMAL_INTERVAL_VALUE));
            Long warnId;
            if (flAlarmInfo != null
                && DateUtil.between(flAlarmInfo.getLastReportTime(), reportTime, DateUnit.MINUTE)
                < alarmNormalIntervalValue) {
                warnId = flAlarmInfo.getId();
                //更新设备报警信息
                FlAlarmInfo editFlAlarmInfo = new FlAlarmInfo();
                editFlAlarmInfo.setId(flAlarmInfo.getId());
                editFlAlarmInfo.setLastReportTime(reportTime);
                editFlAlarmInfo.setAlarmData(String.valueOf(DoubleUtil.rounding(reportValue)));
                editFlAlarmInfo.setAlarmSize(flAlarmInfo.getAlarmSize() + 1);
                flAlarmInfoMapper.updateById(editFlAlarmInfo);
            } else {
                //新增设备报警
                String flowId;
                if (DeviceTypeEnum.PUMP_STATION.getCode().equals(drainDevice.getDeviceType())) {
                    // 启动流程2
                    //获取流程2 Id
                    flowId = FlowConstants.FLOW_TWO_ID;
                } else {
                    // 启动流程1
                    flowId = FlowConstants.FLOW_ONE_ID;
                }
                //设置设备告警模块流程参数
                AlarmModuleFlowParam flowParam = new AlarmModuleFlowParam();
                flowParam.setAlarmContent(drainDevice.getDeviceName() + drainSensor.getSensorName());
                flowParam.setDataType(FlAlarmDataTypeEnum.DEVICE.getCode());
                flowParam.setDeviceId(drainDevice.getId());
                flowParam.setDeviceName(drainDevice.getDeviceName());
                flowParam.setSerialNumber(drainDevice.getDeviceSerial());
                flowParam.setDeviceType((long) drainDevice.getDeviceType());
                flowParam.setDevicePlace(drainDevice.getLocationName());
                flowParam.setSensor(drainSensor.getSensorName());
                flowParam.setUnit(drainSensor.getSensorUnit());
                flowParam.setAlarmData(String.valueOf(reportValue));
                flowParam.setAlarmName(StrUtil.format(
                    FlAlarmNameEnum.DATA_ALARM.getAlarmName(), drainSensor.getSensorName()));
                flowParam.setReportTime(reportTime);
                flowParam.setLastReportTime(reportTime);
                flowParam.setPointSerialNumber(drainDevice.getDeviceSerial());
                flowParam.setPointName(drainDevice.getDeviceName());
                flowParam.setPointPlace(drainDevice.getLocationName());
                flowParam.setPointMark(drainSensor.getSensorName());
                flowParam.setPointType(PointTypeEnum.getPointTypeByDeviceType(drainDevice.getDeviceType()));
                flowParam.setPointLongitude(drainDevice.getLon());
                flowParam.setPointLatitude(drainDevice.getLat());
                flowParam.setFlowId(flowId);
                //启动流程，同时返回报警id
                warnId = alarmModuleStartFlowService.startFlow(flowParam);
            }

            //新增设备报警记录(influxDb)
            SensorWarnRecordDto record = new SensorWarnRecordDto();
            record.setCreateTime(reportTime);
            record.setTimestamp(String.valueOf(reportTime.getTime()));
            record.setWarnId(StrUtil.toStringOrNull(warnId));
            record.setDeviceId(StrUtil.toStringOrNull(drainDevice.getId()));
            record.setDeviceType(StrUtil.toStringOrNull(drainDevice.getDeviceType()));
            record.setDeviceSerial(drainDevice.getDeviceSerial());
            record.setSensorId(StrUtil.toStringOrNull(drainSensor.getId()));
            record.setSensorName(drainSensor.getSensorName());
            record.setReportTime(StrUtil.toStringOrNull(reportTime.getTime()));
            record.setSensorValue(reportValue);
            influxDbManager.insertSensorWarnRecord(record);
        } catch (Exception e) {
            log.error("设备传感器数据触发预警，异常 -> ", e);
        }
    }
}
