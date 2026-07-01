package com.park.biz.manager;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.FlAlarmInfo;
import com.park.activiti.domain.dto.AlarmModuleFlowParam;
import com.park.activiti.mapper.FlAlarmInfoMapper;
import com.park.activiti.service.AlarmModuleStartFlowService;
import com.park.biz.domain.bo.drain.SensorDataStatsBo;
import com.park.biz.domain.dto.SensorMinMeanDto;
import com.park.biz.domain.dto.SensorWarnRecordDto;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.entity.drain.DrainPipeNetworkArchives;
import com.park.biz.domain.entity.drain.DrainSensor;
import com.park.biz.mapper.DrainDeviceMapper;
import com.park.biz.mapper.DrainDeviceRelationMapper;
import com.park.biz.mapper.DrainPipeNetworkArchivesMapper;
import com.park.biz.mapper.DrainSensorMapper;
import com.park.common.constant.FlowConstants;
import com.park.common.constant.SysConfigConstants;
import com.park.common.core.service.ConfigService;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.FlAlarmDataTypeEnum;
import com.park.common.enums.FlAlarmDeviceTypeEnum;
import com.park.common.enums.FlAlarmNameEnum;
import com.park.common.enums.PointTypeEnum;
import com.park.common.enums.device.DeviceRelationTypeEnum;
import com.park.common.enums.device.DeviceTypeEnum;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.enums.eventCenter.FlAlarmInfoOrReportInfoState;
import com.park.common.utils.DateUtils;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/*
 * @Description: 设备雨污水预警规则处理
 * @Date:  2022/3/8 - 15:49
 * @Author: fate
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DeviceSewageWaterAlarmManager {

    private final DrainDeviceMapper deviceMapper;
    private final DrainSensorMapper sensorMapper;
    private final DrainDeviceRelationMapper deviceRelationMapper;
    private final DrainPipeNetworkArchivesMapper pipeNetworkArchivesMapper;
    private final FlAlarmInfoMapper flAlarmInfoMapper;

    private final AlarmModuleStartFlowService alarmModuleStartFlowService;
    private final InfluxDbManager influxDbManager;
    private final ConfigService configService;

    /**
     * 雨水规则预警处理
     */
    public synchronized void waterRuleAlarm(DrainDevice device, DrainSensor drainSensor,
        Double reportValue, Date reportTime) {
        try {
            //获取设备关联管网档案
            List<DrainDeviceRelation> deviceRelationList = deviceRelationMapper.selectList(
                Wrappers.<DrainDeviceRelation>query().lambda()
                    .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.PIPE_ARCHIVE.getCode())
                    .eq(DrainDeviceRelation::getDeviceId, drainSensor.getDeviceId())
            );
            if (CollectionUtil.isEmpty(deviceRelationList)) {
                return;
            }
            deviceRelationList.forEach(drainDeviceRelation -> {
                //获取管网档案信息
                DrainPipeNetworkArchives networkArchive = pipeNetworkArchivesMapper.selectById(
                    drainDeviceRelation.getTargetId());
                if (networkArchive == null) {
                    return;
                }
                //查询管网档案关联的雨水管网监控设备
                List<DrainDeviceRelation> relationList = deviceRelationMapper.selectList(
                    Wrappers.<DrainDeviceRelation>query().lambda()
                        .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.PIPE_ARCHIVE.getCode())
                        .eq(DrainDeviceRelation::getTargetId, networkArchive.getId())
                        .eq(DrainDeviceRelation::getDeviceType, DeviceTypeEnum.PIPE.getCode())
                );
                if (CollectionUtil.isEmpty(relationList)) {
                    return;
                }
                List<Long> deviceIdList = relationList.stream()
                    .map(DrainDeviceRelation::getDeviceId).collect(Collectors.toList());
                //获取设备名称
                String deviceNames = deviceMapper.selectList(
                        Wrappers.<DrainDevice>query().lambda()
                            .in(DrainDevice::getId, deviceIdList)
                            .select(DrainDevice::getDeviceName)
                    ).stream()
                    .map(DrainDevice::getDeviceName)
                    .collect(Collectors.joining(","));
                device.setDeviceName(deviceNames);

                //雨天
                if (dateIsRainy(DateUtils.getNowDate())) {
                    //雨天水位电导率判断
                    if (judgeRainWaleEc(deviceIdList)) {
                        pipeNetworkArchiveDeviceAlarmHandle(networkArchive,
                            FlAlarmNameEnum.RAIN_SEWAGE_WALE_EC,
                            device, drainSensor, reportValue, reportTime);
                    }
                    //雨天水位酸碱度判断
                    if (judgeRainWalePh(deviceIdList)) {
                        pipeNetworkArchiveDeviceAlarmHandle(networkArchive,
                            FlAlarmNameEnum.RAIN_SEWAGE_WALE_PH,
                            device, drainSensor, reportValue, reportTime);
                    }
                }

                //晴天
                if (dateIsSunny(DateUtils.getNowDate())) {
                    //晴天水位电导率判断
                    if (judgeSunnyWaleEc(deviceIdList)) {
                        pipeNetworkArchiveDeviceAlarmHandle(networkArchive,
                            FlAlarmNameEnum.SUNNY_SEWAGE_WALE_EC,
                            device, drainSensor, reportValue, reportTime);
                    }

                    //晴天净水水位电导率判断
                    if (judgeSunnyCleanWaleEc(deviceIdList)) {
                        pipeNetworkArchiveDeviceAlarmHandle(networkArchive,
                            FlAlarmNameEnum.SUNNY_CLEAN_WALE_EC,
                            device, drainSensor, reportValue, reportTime);
                    }

                    //晴天水位酸碱度判断
                    if (judgeSunnyWalePh(deviceIdList)) {
                        pipeNetworkArchiveDeviceAlarmHandle(networkArchive,
                            FlAlarmNameEnum.SUNNY_SEWAGE_WALE_PH,
                            device, drainSensor, reportValue, reportTime);
                    }

                    //晴天净水水位酸碱度判断
                    if (judgeSunnyCleanWalePh(deviceIdList)) {
                        pipeNetworkArchiveDeviceAlarmHandle(networkArchive,
                            FlAlarmNameEnum.SUNNY_CLEAN_WALE_PH,
                            device, drainSensor, reportValue, reportTime);
                    }

                    //晴天水位判断
                    if (judgeSunnyWaterLevel(deviceIdList)) {
                        pipeNetworkArchiveDeviceAlarmHandle(networkArchive,
                            FlAlarmNameEnum.SUNNY_WALE_ABNORMAL,
                            device, drainSensor, reportValue, reportTime);
                    }
                }

            });

        } catch (Exception e) {
            log.error("雨水规则预警处理，异常 -> ", e);
        }
    }

    /**
     * 雨水预警规则_雨天水位电导率判断
     */
    private boolean judgeRainWaleEc(List<Long> deviceIdList) {
        //获取数据
        String waleLimit = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_RAIN_WALE_EC_WALE_LIMIT);
        String ecLimit = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_RAIN_WALE_EC_EC_LIMIT);
        Integer duration = Integer.valueOf(configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_RAIN_WALE_EC_DURATION));
        Date startTime = DateUtil.offsetMinute(DateUtil.date(), -(duration))
            .toJdkDate();
        Date endTime = DateUtils.getNowDate();

        //液位
        SensorDataStatsBo bo = new SensorDataStatsBo();
        bo.setDeviceIdList(deviceIdList);
        bo.setSearchStartTime(startTime);
        bo.setSearchEndTime(endTime);
        bo.setSensorCode(SensorUnitEnum.WALE.getCode());
        Double maxWale = influxDbManager.queryMax(bo);

        //电导率
        bo.setSensorCode(SensorUnitEnum.EC.getCode());
        Double minEc = influxDbManager.queryMin(bo);

        if (waleLimit == null || ecLimit == null || duration == null
            || maxWale == null || minEc == null) {
            return false;
        }

        if (maxWale > Double.valueOf(waleLimit) && minEc > Double.valueOf(ecLimit)) {
            return true;
        }

        return false;
    }

    /**
     * 雨水预警规则_晴天水位电导率判断
     */
    private boolean judgeSunnyWaleEc(List<Long> deviceIdList) {
        //获取数据
        String waleLimit = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_WALE_EC_WALE_LIMIT);
        String ecLimit = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_WALE_EC_EC_LIMIT);
        Integer duration = Integer.valueOf(configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_WALE_EC_DURATION));
        Date startTime = DateUtil.offsetMinute(DateUtil.date(), -(duration))
            .toJdkDate();
        Date endTime = DateUtils.getNowDate();

        //液位
        SensorDataStatsBo bo = new SensorDataStatsBo();
        bo.setDeviceIdList(deviceIdList);
        bo.setSearchStartTime(startTime);
        bo.setSearchEndTime(endTime);
        bo.setSensorCode(SensorUnitEnum.WALE.getCode());
        Double maxWale = influxDbManager.queryMax(bo);

        //电导率
        bo.setSensorCode(SensorUnitEnum.EC.getCode());
        Double minEc = influxDbManager.queryMin(bo);

        if (waleLimit == null || ecLimit == null || duration == null
            || maxWale == null || minEc == null) {
            return false;
        }

        if (maxWale > Double.valueOf(waleLimit) && minEc > Double.valueOf(ecLimit)) {
            return true;
        }

        return false;
    }

    /**
     * 雨水预警规则_晴天净水水位电导率判断
     */
    private boolean judgeSunnyCleanWaleEc(List<Long> deviceIdList) {
        //获取数据
        String waleLimit = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_EC_WALE_LIMIT);
        String ecLimit = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_EC_EC_LIMIT);
        Integer duration = Integer.valueOf(configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_EC_DURATION));
        Date startTime = DateUtil.offsetMinute(DateUtil.date(), -(duration))
            .toJdkDate();
        Date endTime = DateUtils.getNowDate();

        //液位
        SensorDataStatsBo bo = new SensorDataStatsBo();
        bo.setDeviceIdList(deviceIdList);
        bo.setSearchStartTime(startTime);
        bo.setSearchEndTime(endTime);
        bo.setSensorCode(SensorUnitEnum.WALE.getCode());
        Double maxWale = influxDbManager.queryMax(bo);

        //电导率
        bo.setSensorCode(SensorUnitEnum.EC.getCode());
        Double maxEc = influxDbManager.queryMax(bo);

        if (waleLimit == null || ecLimit == null || duration == null
            || maxWale == null || maxEc == null|| maxEc == 0) {
            return false;
        }

        if (maxWale > Double.valueOf(waleLimit) && maxEc < Double.valueOf(ecLimit)) {
            return true;
        }

        return false;
    }

    /**
     * 雨水预警规则_雨天水位酸碱度判断
     */
    private boolean judgeRainWalePh(List<Long> deviceIdList) {
        //获取数据
        String waleLimit = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_RAIN_WALE_PH_WALE_LIMIT);
        String phLimitMin = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_RAIN_WALE_PH_PH_LIMIT_MIN);
        String phLimitMax = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_RAIN_WALE_PH_PH_LIMIT_MAX);
        Integer duration = Integer.valueOf(configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_RAIN_WALE_PH_DURATION));
        Date startTime = DateUtil.offsetMinute(DateUtil.date(), -(duration))
            .toJdkDate();
        Date endTime = DateUtils.getNowDate();

        //液位判断
        SensorDataStatsBo bo = new SensorDataStatsBo();
        bo.setDeviceIdList(deviceIdList);
        bo.setSearchStartTime(startTime);
        bo.setSearchEndTime(endTime);
        bo.setSensorCode(SensorUnitEnum.WALE.getCode());
        Double maxWale = influxDbManager.queryMax(bo);

        //酸碱度判断
        bo.setSensorCode(SensorUnitEnum.PH.getCode());
        Double minPh = influxDbManager.queryMin(bo);
        Double maxPh = influxDbManager.queryMax(bo);

        if (waleLimit == null || phLimitMin == null || phLimitMax == null || duration == null
            || maxWale == null || minPh == null || maxPh == null|| maxPh == 0) {
            return false;
        }

        if (maxWale > Double.valueOf(waleLimit) &&
            (minPh > Double.valueOf(phLimitMax) || maxPh < Double.valueOf(phLimitMin))) {
            return true;
        }

        return false;
    }

    /**
     * 雨水预警规则_晴天水位酸碱度判断
     */
    private boolean judgeSunnyWalePh(List<Long> deviceIdList) {
        //获取数据
        String waleLimit = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_WALE_PH_WALE_LIMIT);
        String phLimitMin = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_WALE_PH_PH_LIMIT_MIN);
        String phLimitMax = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_WALE_PH_PH_LIMIT_MAX);
        Integer duration = Integer.valueOf(configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_WALE_PH_DURATION));
        Date startTime = DateUtil.offsetMinute(DateUtil.date(), -(duration))
            .toJdkDate();
        Date endTime = DateUtils.getNowDate();

        //液位判断
        SensorDataStatsBo bo = new SensorDataStatsBo();
        bo.setDeviceIdList(deviceIdList);
        bo.setSearchStartTime(startTime);
        bo.setSearchEndTime(endTime);
        bo.setSensorCode(SensorUnitEnum.WALE.getCode());
        Double maxWale = influxDbManager.queryMax(bo);

        //酸碱度判断
        bo.setSensorCode(SensorUnitEnum.PH.getCode());
        Double minPh = influxDbManager.queryMin(bo);
        Double maxPh = influxDbManager.queryMax(bo);

        if (waleLimit == null || phLimitMin == null || phLimitMax == null || duration == null
            || maxWale == null || minPh == null || maxPh == null|| maxPh == 0) {
            return false;
        }

        if (maxWale > Double.valueOf(waleLimit) &&
            (minPh > Double.valueOf(phLimitMax) || maxPh < Double.valueOf(phLimitMin))) {
            return true;
        }

        return false;
    }

    /**
     * 雨水预警规则_晴天净水水位酸碱度判断
     */
    private boolean judgeSunnyCleanWalePh(List<Long> deviceIdList) {
        //获取数据
        String waleLimit = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_PH_WALE_LIMIT);
        String phLimitMin = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_PH_PH_LIMIT_MIN);
        String phLimitMax = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_PH_PH_LIMIT_MAX);
        Integer duration = Integer.valueOf(configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_SUNNY_CLEAN_WALE_PH_DURATION));
        Date startTime = DateUtil.offsetMinute(DateUtil.date(), -(duration))
            .toJdkDate();
        Date endTime = DateUtils.getNowDate();

        //液位判断
        SensorDataStatsBo bo = new SensorDataStatsBo();
        bo.setDeviceIdList(deviceIdList);
        bo.setSearchStartTime(startTime);
        bo.setSearchEndTime(endTime);
        bo.setSensorCode(SensorUnitEnum.WALE.getCode());
        Double maxWale = influxDbManager.queryMax(bo);

        //酸碱度判断
        bo.setSensorCode(SensorUnitEnum.PH.getCode());
        Double minPh = influxDbManager.queryMin(bo);
        Double maxPh = influxDbManager.queryMax(bo);

        if (waleLimit == null || phLimitMin == null || phLimitMax == null || duration == null
            || maxWale == null || minPh == null || maxPh == null) {
            return false;
        }

        if (maxWale > Double.valueOf(waleLimit) &&
            (minPh <= Double.valueOf(phLimitMax) && maxPh >= Double.valueOf(phLimitMin))) {
            return true;
        }

        return false;
    }

    /**
     * 雨水预警规则_晴天水位判断
     */
    private boolean judgeSunnyWaterLevel(List<Long> deviceIdList) {
        //获取数据
        String waleLimit = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_WATER_WALE_LIMIT);
        Integer duration = Integer.valueOf(configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WATER_RULE_WATER_DURATION));
        Date startTime = DateUtil.offsetMinute(DateUtil.date(), -(duration))
            .toJdkDate();
        Date endTime = DateUtils.getNowDate();

        //液位判断
        SensorDataStatsBo bo = new SensorDataStatsBo();
        bo.setDeviceIdList(deviceIdList);
        bo.setSearchStartTime(startTime);
        bo.setSearchEndTime(endTime);
        bo.setSensorCode(SensorUnitEnum.WALE.getCode());
        Double minWale = influxDbManager.queryMin(bo);

        if (waleLimit == null || duration == null
            || minWale == null) {
            return false;
        }

        if (minWale > Double.valueOf(waleLimit)) {
            return true;
        }

        return false;
    }

    /**
     * 判断是否为晴天
     *
     * @return
     */
    private boolean dateIsSunny(Date date) {
        //天气判断降雨量标识
        String weatherRagaLimit = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WEATHER_RULE_RAGA_LIMIT);

        //天气设备
        String weatherDeviceSerial = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WEATHER_RULE_DEVICE_SERIAL);
        DrainDevice drainDevice = deviceMapper.selectOne(
            Wrappers.<DrainDevice>query().lambda()
                .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainDevice::getDeviceSerial, weatherDeviceSerial)
        );
        SensorDataStatsBo sensorDataStatsBo = new SensorDataStatsBo();
        sensorDataStatsBo.setDeviceId(drainDevice.getId());
        sensorDataStatsBo.setSearchStartTime(DateUtil.beginOfSecond(date));
        sensorDataStatsBo.setSearchEndTime(DateUtils.getEndTimeOfDay(date, true));
        sensorDataStatsBo.setSensorCode(SensorUnitEnum.RAGA.getCode());
        Double ragaMax = influxDbManager.queryMax(sensorDataStatsBo);

        if (weatherRagaLimit == null || ragaMax == null || ragaMax == 0) {
            return false;
        }

        if (ragaMax <= Double.valueOf(weatherRagaLimit)) {
            return true;
        }
        return false;
    }

    /**
     * 判断是否为雨天
     *
     * @return
     */
    private boolean dateIsRainy(Date date) {
        //天气判断降雨量标识
        String weatherRagaLimit = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WEATHER_RULE_RAGA_LIMIT);

        //天气设备
        String weatherDeviceSerial = configService.getConfigValue(
            SysConfigConstants.ALARM_SETTING_WEATHER_RULE_DEVICE_SERIAL);
        DrainDevice drainDevice = deviceMapper.selectOne(
            Wrappers.<DrainDevice>query().lambda()
                .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainDevice::getDeviceSerial, weatherDeviceSerial)
        );
        SensorDataStatsBo sensorDataStatsBo = new SensorDataStatsBo();
        sensorDataStatsBo.setDeviceId(drainDevice.getId());
        sensorDataStatsBo.setSearchStartTime(DateUtil.beginOfSecond(date));
        sensorDataStatsBo.setSearchEndTime(DateUtils.getEndTimeOfDay(date, true));
        sensorDataStatsBo.setSensorCode(SensorUnitEnum.RAGA.getCode());
        Double ragaMax = influxDbManager.queryMax(sensorDataStatsBo);

        if (weatherRagaLimit == null || ragaMax == null) {
            return false;
        }

        if (ragaMax > Double.valueOf(weatherRagaLimit)) {
            return true;
        }
        return false;
    }

    /**
     * 污水规则预警处理
     */
    public synchronized void sewageRuleAlarm(DrainDevice device, DrainSensor drainSensor,
        Double reportValue, Date reportTime) {
        try {
            //获取污水基础流量
            Double baseFlow = Double.valueOf(configService.getConfigValue(
                SysConfigConstants.ALARM_SETTING_SEWAGE_RULE_DEFAULT_BASE_FLOW));
            if (baseFlow == null || baseFlow == 0) {
                baseFlow = sewageBaseFlow();
            }
            if (baseFlow == 0) {
                return;
            }

            //预警判断
            Double alarmValue = Double.valueOf(configService.getConfigValue(
                SysConfigConstants.ALARM_SETTING_SEWAGE_RULE_ALARM_VALUE));
            if ((reportValue / baseFlow) <= alarmValue) {
                return;
            }

            //获取设备关联管网档案
            List<DrainDeviceRelation> deviceRelationList = deviceRelationMapper.selectList(
                Wrappers.<DrainDeviceRelation>query().lambda()
                    .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.PIPE_ARCHIVE.getCode())
                    .eq(DrainDeviceRelation::getDeviceId, drainSensor.getDeviceId())
            );
            if (CollectionUtil.isEmpty(deviceRelationList)) {
                return;
            }
            List<Long> deviceIdList = deviceRelationList.stream()
                .map(DrainDeviceRelation::getDeviceId).collect(Collectors.toList());
            //获取设备名称
            String deviceNames = deviceMapper.selectList(
                    Wrappers.<DrainDevice>query().lambda()
                        .in(DrainDevice::getId, deviceIdList)
                        .select(DrainDevice::getDeviceName)
                ).stream()
                .map(DrainDevice::getDeviceName)
                .collect(Collectors.joining(","));
            device.setDeviceName(deviceNames);

            deviceRelationList.forEach(drainDeviceRelation -> {
                //获取管网档案信息
                DrainPipeNetworkArchives networkArchive = pipeNetworkArchivesMapper.selectById(
                    drainDeviceRelation.getTargetId());
                if (networkArchive == null) {
                    return;
                }
                pipeNetworkArchiveDeviceAlarmHandle(networkArchive,
                    FlAlarmNameEnum.DIVERT_ABNORMAL,
                    device, drainSensor, reportValue, reportTime);
            });

        } catch (Exception e) {
            log.error("污水规则预警处理，异常 -> ", e);
        }
    }

    /**
     * 计算污水基础流量
     */
    public Double sewageBaseFlow() {
        Double baseFlow = 0.0;
        try {
            //获取数据
            String weatherDeviceSerial = configService.getConfigValue(
                SysConfigConstants.ALARM_SETTING_WEATHER_RULE_DEVICE_SERIAL);
            DrainDevice drainDevice = deviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(DrainDevice::getDeviceSerial, weatherDeviceSerial)
            );
            String baseFlowSunnyDay = configService.getConfigValue(
                SysConfigConstants.ALARM_SETTING_SEWAGE_RULE_BASE_FLOW_SUNNY_DAY);
            String weatherRagaLimit = configService.getConfigValue(
                SysConfigConstants.ALARM_SETTING_WEATHER_RULE_RAGA_LIMIT);

            //非空判断
            if(drainDevice != null){
                //获取近段时间晴天日期
                SensorDataStatsBo bo = new SensorDataStatsBo();
                bo.setDeviceId(drainDevice.getId());
                bo.setSensorCode(SensorUnitEnum.RAGA.getCode());
                List<SensorMinMeanDto> dtoList = influxDbManager.queryMinMeanGroupDay(bo);
                if (CollectionUtil.isEmpty(dtoList)) {
                    return baseFlow;
                }
                List<SensorMinMeanDto> dateList = dtoList.stream().filter(sensorStatsDto -> {
                        if (Double.valueOf(sensorStatsDto.getMin()) > Double.valueOf(weatherRagaLimit)) {
                            return true;
                        }
                        return false;
                    })
                    .limit(Long.valueOf(baseFlowSunnyDay))
                    .collect(Collectors.toList());
                if (CollectionUtil.isEmpty(dateList)) {
                    return baseFlow;
                }
                return dateList.stream().mapToDouble(dto -> Double.valueOf(dto.getMean()))
                    .average().orElse(0);
            }
        } catch (Exception e) {
            log.error("计算污水基础流量，异常 -> ", e);
        }

        return baseFlow;
    }

    /**
     * 管网档案设备数据触发预警
     */
    private void pipeNetworkArchiveDeviceAlarmHandle(
        DrainPipeNetworkArchives archive, FlAlarmNameEnum flAlarmNameEnum,
        DrainDevice drainDevice, DrainSensor drainSensor, Double reportValue, Date reportTime) {
        try {
            if (archive == null || drainDevice == null || drainSensor == null) {
                return;
            }
            //获取该数据最近X分钟的设备预警
            FlAlarmInfo flAlarmInfo = flAlarmInfoMapper.selectOne(
                Wrappers.<FlAlarmInfo>query().lambda()
                    .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(FlAlarmInfo::getDeviceId, archive.getId())
                    .eq(FlAlarmInfo::getDataType, FlAlarmDataTypeEnum.PIPE_ARCHIVE.getCode())
                    .eq(FlAlarmInfo::getSensor, flAlarmNameEnum.getSensor())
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
            int alarmNormalIntervalValue = Integer.valueOf(configService.getConfigValue(
                SysConfigConstants.ALARM_NORMAL_INTERVAL_VALUE));
            Long warnId;
            if (flAlarmInfo != null
                && DateUtil.between(flAlarmInfo.getLastReportTime(),
                DateUtils.getNowDate(), DateUnit.MINUTE)
                < alarmNormalIntervalValue) {
                warnId = flAlarmInfo.getId();
                //更新设备报警信息
                FlAlarmInfo editFlAlarmInfo = new FlAlarmInfo();
                editFlAlarmInfo.setId(flAlarmInfo.getId());
                editFlAlarmInfo.setLastReportTime(reportTime);
                //                editFlAlarmInfo.setAlarmData(String.valueOf(DoubleUtil.rounding(reportValue)));
                editFlAlarmInfo.setAlarmSize(flAlarmInfo.getAlarmSize() + 1);
                flAlarmInfoMapper.updateById(editFlAlarmInfo);
            } else {
                //新增设备报警
                String flowId = FlowConstants.FLOW_ONE_ID;
                AlarmModuleFlowParam flowParam = new AlarmModuleFlowParam();
                flowParam.setAlarmContent(archive.getPipeName() + flAlarmNameEnum.getSensor());
                flowParam.setDataType(FlAlarmDataTypeEnum.PIPE_ARCHIVE.getCode());
                flowParam.setDeviceId(archive.getId());
                flowParam.setDeviceName(drainDevice.getDeviceName());
                flowParam.setSerialNumber(archive.getPipeSerial());
                flowParam.setDeviceType(FlAlarmNameEnum.DIVERT_ABNORMAL.equals(flAlarmNameEnum) ?
                    (long) FlAlarmDeviceTypeEnum.PIPETYPE_SEWAGE.getCode() :
                    (long) FlAlarmDeviceTypeEnum.PIPETYPE_WATER.getCode());
                flowParam.setDevicePlace(archive.getLocationName());
                flowParam.setSensor(flAlarmNameEnum.getSensor());
                //                flowParam.setAlarmData(String.valueOf(reportValue));
                flowParam.setAlarmName(flAlarmNameEnum.getAlarmName());
                flowParam.setUnit(drainSensor.getSensorUnit());
                flowParam.setReportTime(reportTime);
                flowParam.setLastReportTime(reportTime);
                flowParam.setPointSerialNumber(archive.getPipeSerial());
                flowParam.setPointName(archive.getPipeName());
                flowParam.setPointPlace(archive.getLocationName());
                flowParam.setPointMark(flAlarmNameEnum.getPointMark());
                flowParam.setPointType(FlAlarmNameEnum.DIVERT_ABNORMAL.equals(flAlarmNameEnum) ?
                    PointTypeEnum.GW_SEWAGE_ARCHIVE.getCode() :
                    PointTypeEnum.GW_WATER_ARCHIVE.getCode());
                flowParam.setPointLongitude(archive.getLon());
                flowParam.setPointLatitude(archive.getLat());
                flowParam.setPointLongitudeEnd(archive.getLonEnd());
                flowParam.setPointLatitudeEnd(archive.getLatEnd());
                flowParam.setFlowId(flowId);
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
            log.error("管网档案设备数据触发预警，异常 -> ", e);
        }
    }
}
