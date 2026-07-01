package com.park.biz.manager;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.park.biz.domain.bo.drain.SensorDataLatestBo;
import com.park.biz.domain.entity.valve.DrainValve;
import com.park.biz.mapper.DrainDeviceMapper;
import com.park.biz.mapper.DrainValveMapper;
import com.park.common.enums.device.DeviceStatusEnum;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.biz.domain.dto.SensorDataDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.entity.drain.DrainSensor;
import com.park.biz.mapper.DrainSensorMapper;
import com.park.common.constant.SysConfigConstants;
import com.park.common.constant.ThirdDeviceSensorConstants;
import com.park.common.core.service.ConfigService;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.DeviceTypeEnum;
import com.park.common.enums.device.GwhjDownholeDeviceTypeEnum;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.utils.StringUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 传感器处理服务
 * @Author: park
 * @Date: 2022/2/19
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SensorManager {

    private final DrainSensorMapper drainSensorMapper;
    private final DrainDeviceMapper drainDeviceMapper;


    private final ConfigService configService;
    private final InfluxDbManager influxDbManager;

    private final DrainValveMapper drainValveMapper;

    /**
     * 新增管迈河长设备传感器
     *
     * @param device
     * @return
     */
    public void addGwhjRiverLengthDeviceSensor(DrainDevice device) {
        ThirdDeviceSensorConstants.GWHJ_RIVER_LENGTH_DEVICE.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            String warnMinKey = SysConfigConstants.ALARM_SETTING_WATER_QUALITY_MONITORING_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            String warningMinValue = configService.getConfigValue(warnMinKey);
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_WATER_QUALITY_MONITORING_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }

    /**
     * 新增管迈井下设备传感器
     *
     * @param device
     * @return
     */
    public void addGwhjDownholeDeviceSensor(DrainDevice device, Integer gwhjDownholeDevice) {
        //获取传感器列表
        GwhjDownholeDeviceTypeEnum gwhjDownholeDeviceTypeEnum
            = GwhjDownholeDeviceTypeEnum.getByType(gwhjDownholeDevice);
        if (gwhjDownholeDeviceTypeEnum == null) {
            return;
        }
        //获取设备预警设置字典前缀
        String warnKeyPrefix = null;
        if (DeviceTypeEnum.PIPE.getCode().equals(device.getDeviceType())) {
            warnKeyPrefix = SysConfigConstants.ALARM_SETTING_RAIN_PIPELINE_MONITORING_PREFIX;
        } else if (DeviceTypeEnum.DRAIN.getCode().equals(device.getDeviceType())) {
            warnKeyPrefix = SysConfigConstants.ALARM_SETTING_RAIN_DRAIN_CONTROL_PREFIX;
        } else if (DeviceTypeEnum.WELL.getCode().equals(device.getDeviceType())) {
            warnKeyPrefix = SysConfigConstants.ALARM_SETTING_SEWER_PIPELINE_MONITORING_PREFIX;
        }

        for (SensorUnitEnum sensorUnitEnum : gwhjDownholeDeviceTypeEnum.getSensorUnitEnumList()) {
            //获取传感器预警配置
            String warnMinKey = warnKeyPrefix
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            String warningMinValue = configService.getConfigValue(warnMinKey);
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            String warnMaxKey = warnKeyPrefix
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        }
    }

    /**
     * 新增生态环境厅-废水设备传感器
     */
    public void addSjmhWasteWaterDeviceSensor(DrainDevice device) {
        ThirdDeviceSensorConstants.SJMH_WASTEWATER_DEVICE.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            String warnMinKey = SysConfigConstants.ALARM_SETTING_FSBPK_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            String warningMinValue = configService.getConfigValue(warnMinKey);
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_FSBPK_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }

    //===================================雨水管控===================================================

    /**
     * 设置污水零直排-雨水管控-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     * 该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addRainDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.PIPE_DEVICE.forEach(sensorUnitEnum -> {
            //设置默认值
            BigDecimal sensorWarningMinValue = BigDecimal.valueOf(0);
            BigDecimal sensorWarningMaxValue = BigDecimal.valueOf(0);
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            if(sensorUnitEnum.getCode().equals(SensorUnitEnum.PH.getCode()) ||
                sensorUnitEnum.getCode().equals(SensorUnitEnum.EC.getCode()) ||
                sensorUnitEnum.getCode().equals(SensorUnitEnum.ORP.getCode()) ||
                sensorUnitEnum.getCode().equals(SensorUnitEnum.WALE.getCode()) ||
                sensorUnitEnum.getCode().equals(SensorUnitEnum.PARK_RAINFALL.getCode())){
                String warnMinKey = SysConfigConstants.ALARM_SETTING_RAIN_PREFIX
                    + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
                //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
                String warningMinValue = configService.getConfigValue(warnMinKey);
                //转化为BigDecimal值
                sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                    new BigDecimal(warningMinValue) : null;

                //传感器预警值最大值拼接设置
                String warnMaxKey = SysConfigConstants.ALARM_SETTING_RAIN_PREFIX
                    + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
                String warningMaxValue = configService.getConfigValue(warnMaxKey);
                sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                    new BigDecimal(warningMaxValue) : null;
                //新增传感器
                insertSensorDX(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
            }else if(sensorUnitEnum.getCode().equals(SensorUnitEnum.VALVE_STATE.getCode()) ||
                sensorUnitEnum.getCode().equals(SensorUnitEnum.VALVE_SWITCH.getCode())){
                //新增阀门开关传感器
                insertSensorValve(device, sensorUnitEnum);
            }

        });
    }


    /**
     * 新增阀门开关传感器信息-设置污水零直排-埭溪接口（雨水管控）
     */
    private void insertSensorValve(DrainDevice device, SensorUnitEnum sensorUnitEnum) {
        //查询数据库中是否已经存有该数据，有则更新数据
        DrainValve drainValve = drainValveMapper.selectOne(
            Wrappers.<DrainValve>query().lambda()
                .eq(DrainValve::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainValve::getDeviceId, device.getId())
                .eq(DrainValve::getValveName, sensorUnitEnum.getName())
        );
        //没有就直接新增
        if (drainValve == null) {
            DrainValve addValve = new DrainValve();
            addValve.setDeviceId(device.getId());
            addValve.setDeviceName(device.getDeviceName());
            addValve.setValveCode(sensorUnitEnum.getCode());
            //传感器类型（传感器类型 1：模拟类型 2：开关类型），并进行数据标识
            addValve.setSensorType("2");
            addValve.setValveName(sensorUnitEnum.getName());
            addValve.setSwitcher(null);
            drainValveMapper.insert(addValve);
        }
    }


    /**
     * 新增传感器信息-设置污水零直排-埭溪接口（雨水管控）
     */
    private void insertSensorDX(DrainDevice device, SensorUnitEnum sensorUnitEnum,
                              BigDecimal sensorWarningMinValue, BigDecimal sensorWarningMaxValue) {
        //查询数据库中是否已经存有该数据，有则更新数据
        DrainSensor drainSensor = drainSensorMapper.selectOne(
            Wrappers.<DrainSensor>query().lambda()
                .eq(DrainSensor::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainSensor::getDeviceId, device.getId())
                .eq(DrainSensor::getSensorName, sensorUnitEnum.getName())
        );
        //没有就直接新增
        if (drainSensor == null) {
            DrainSensor addSensor = new DrainSensor();
            addSensor.setDeviceId(device.getId());
            addSensor.setDeviceName(device.getDeviceName());
            addSensor.setSensorCode(sensorUnitEnum.getCode());
            //判断该传感器类型（传感器类型 1：模拟类型 2：开关类型），并进行数据标识
            addSensor.setSensorType("1");
            addSensor.setSensorName(sensorUnitEnum.getName());
            addSensor.setSensorUnit(sensorUnitEnum.getUnit());
            addSensor.setSensorLatestValue(null);
            addSensor.setSensorWarningMinValue(sensorWarningMinValue);
            addSensor.setSensorWarningMaxValue(sensorWarningMaxValue);
            drainSensorMapper.insert(addSensor);
        }
    }

    //===================================雨水管控===================================================


    //===================================智慧河道===================================================

    /**
     * 设置污水零直排-智慧河道-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     * 该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addRiverCourseDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.DaiXi_DEVICE.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
                String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                    + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
                //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
                String warningMinValue = configService.getConfigValue(warnMinKey);
                //转化为BigDecimal值
                BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                    new BigDecimal(warningMinValue) : null;
                //传感器预警值最大值拼接设置
                String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                    + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
                String warningMaxValue = configService.getConfigValue(warnMaxKey);
                BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                    new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }


    /**
     * 新增传感器信息-设置污水零直排-埭溪接口（雨水管控、智慧河道）
     */
    private void insertSensor(DrainDevice device, SensorUnitEnum sensorUnitEnum,
                              BigDecimal sensorWarningMinValue, BigDecimal sensorWarningMaxValue) {
        //查询数据库中是否已经存有该数据，有则更新数据
        DrainSensor drainSensor = drainSensorMapper.selectOne(
            Wrappers.<DrainSensor>query().lambda()
                .eq(DrainSensor::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainSensor::getDeviceId, device.getId())
                .eq(DrainSensor::getSensorName, sensorUnitEnum.getName())
        );
        //没有就直接新增
        if (drainSensor == null) {
            DrainSensor addSensor = new DrainSensor();
            addSensor.setDeviceId(device.getId());
            addSensor.setDeviceName(device.getDeviceName());
            addSensor.setSensorCode(sensorUnitEnum.getCode());
            //判断该传感器类型（传感器类型 1：模拟类型 2：开关类型），并进行数据标识
            if(!sensorUnitEnum.getCode().equals(SensorUnitEnum.VALVE_STATE_OPEN.getCode()) &&
                !sensorUnitEnum.getCode().equals(SensorUnitEnum.VALVE_STATE_CLOSED.getCode()) &&
            !sensorUnitEnum.getCode().equals(SensorUnitEnum.VALVE_SWITCH_OPEN.getCode()) &&
            !sensorUnitEnum.getCode().equals(SensorUnitEnum.VALVE_SWITCH_CLOSED.getCode())){
                addSensor.setSensorType("1");
            }else {
                addSensor.setSensorType("2");
            }
            addSensor.setSensorName(sensorUnitEnum.getName());
            addSensor.setSensorUnit(sensorUnitEnum.getUnit());
            addSensor.setSensorLatestValue(null);
            addSensor.setSensorWarningMinValue(sensorWarningMinValue);
            addSensor.setSensorWarningMaxValue(sensorWarningMaxValue);
            drainSensorMapper.insert(addSensor);
        }
    }

    /**
     * 数值重复判断
     * @param device
     * @param req
     * @return
     */
    public Boolean dataRepeatJudgment(DrainDevice device, SensorReportDataDto req) {
        if (Objects.nonNull(device) && device.getId() != null) {
            SensorDataLatestBo sensorDataLatestBo = new SensorDataLatestBo();
            sensorDataLatestBo.setDeviceId(device.getId());
            //时序数据库中的数据
            SensorDataDto influxDBSensorData = influxDbManager.queryLatestData(sensorDataLatestBo);
            //系统获取的最新数据
            SensorDataDto upDatesensorData = SensorReportDataDto.convertToSensorDataDto(req);

            if (influxDBSensorData == null) {
                return false;
            }

            return compareFields(influxDBSensorData, upDatesensorData);
        }
        return false;
    }

    /**
     * 比较两个SensorDataDto对象的字段值
     */
    private boolean compareFields(SensorDataDto data1, SensorDataDto data2) {
        try {
            // 获取所有字段
            Field[] fields = SensorDataDto.class.getDeclaredFields();

            // 使用Stream API进行字段比较
            return Arrays.stream(fields)
                .filter(field -> !shouldSkipField(field.getName()))
                .allMatch(field -> {
                    try {
                        field.setAccessible(true);
                        return compareValues(field.get(data1), field.get(data2));
                    } catch (IllegalAccessException e) {
                        log.error("Compare field error: " + field.getName(), e);
                        return false;
                    }
                });
        } catch (Exception e) {
            log.error("Compare fields error", e);
            return false;
        }
    }

    /**
     * 判断是否需要跳过该字段的比较
     */
    private boolean shouldSkipField(String fieldName) {
        List<String> skipFields = Arrays.asList("createTime", "time", "timestamp","deviceId","deviceName","deviceSerial");
        return skipFields.contains(fieldName);
    }

    /**
     * 比较两个值是否相等
     */
    private boolean compareValues(Object value1, Object value2) {
        if (value1 == null && value2 == null) {
            return true;
        }
        if (value1 == null || value2 == null) {
            return false;
        }

        // 处理Double类型的比较
        if (value1 instanceof Double && value2 instanceof Double) {
            return doubleEquals((Double) value1, (Double) value2);
        }

        // 其他类型使用equals比较
        return value1.equals(value2);
    }

    /**
     * 比较两个Double值是否相等
     */
    private boolean doubleEquals(Double d1, Double d2) {
        return Math.abs(d1 - d2) < 0.000001;
    }

    /**
     * 储存设备传感器历史数据-设置污水零直排-埭溪接口（雨水管控、智慧河道）
     */
    public synchronized void insertSensorHistoryData(DrainDevice device, SensorReportDataDto req) {
        try {
            //更新设备数据,更新阀门数据
            req.getContentList().forEach(content ->{
                if (content == null) {
                    return;
                }
                if(!StringUtils.isEmpty(content.getSensorValue())) {
                    if(content.getSensorName().equals(SensorUnitEnum.VALVE_STATE_OPEN.getName()) ||
                        content.getSensorName().equals(SensorUnitEnum.VALVE_STATE_CLOSED.getName()) ||
                        content.getSensorName().equals(SensorUnitEnum.VALVE_SWITCH_OPEN.getName()) ||
                        content.getSensorName().equals(SensorUnitEnum.VALVE_SWITCH_CLOSED.getName())){
                        //拿到历史表中最近时间的数据，进行比对，若变化这插入，否则不插入
                        QueryWrapper<DrainValve> wrapper = new QueryWrapper<>();
                        wrapper.eq(device.getId() != null,"device_id",device.getId());
                        wrapper.eq(content.getSensorName() != null,"valve_name",content.getSensorName());
                        wrapper.orderByDesc("create_time");
                        DrainValve drainValve = drainValveMapper.selectList(wrapper).get(0);
                        if(!drainValve.equals(null)){
                            if(drainValve.getSwitcher() == null || drainValve.getSwitcher().equals(null)){
                                //如果有该阀门，但该数值为null，说明是第一次同步该阀门数据
                                //第一次阀门进行数值更新
                                //插入阀门数据
                                drainValveMapper.updateSwitcherByDeviceIdAndValveName(
                                device.getId(),content.getSensorId(),content.getSensorName(), String.valueOf(content.getSensorValue().intValue()));
                            }
                            if(drainValve.getSwitcher() != null){
                                if(!drainValve.getSwitcher().equals(String.valueOf(content.getSensorValue().intValue()))){
                                    DrainValve addValve = new DrainValve();
                                    addValve.setDeviceId(drainValve.getDeviceId());
                                    addValve.setDeviceName(device.getDeviceName());
                                    addValve.setSensorId(content.getSensorId());
                                    addValve.setValveName(content.getSensorName());
                                    addValve.setValveCode(content.getSensorCode());
                                    addValve.setSwitcher(String.valueOf(content.getSensorValue().intValue()));
                                    addValve.setSensorType("2");
                                    drainValveMapper.insert(addValve);
                                }
                            }
                        }
                    }
                    //更新传感器数据
                    drainSensorMapper.updateLatestValueByDeviceIdAndSensorName(
                        device.getId(), content.getSensorName(), new BigDecimal(content.getSensorValue()));
                }
                //更新设备数据上报时间
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId( device.getId());
//                //设备数据上报时间为当前系统的本地时间
//                editDrainDevice.setDataReportTime(new Date());
                //设备数据上报时间为物联网数据最后在线时间
                editDrainDevice.setDataReportTime(req.getReportTime());
                drainDeviceMapper.updateById(editDrainDevice);
            });
            if(!DeviceStatusEnum.OFFLINE.getCode().equals(device.getDeviceStatus())){
                //储存传感器数据
                SensorDataDto sensorData = SensorReportDataDto.convertToSensorDataDto(req);
                sensorData.setDeviceId(device.getId().toString());
                sensorData.setDeviceName(device.getDeviceName());
                sensorData.setDeviceSerial(device.getDeviceSerial());
                influxDbManager.insert(sensorData);
            }
        } catch (Exception e) {
            log.error("储存设备传感器历史数据，异常", e);
        }
    }

    //===================================智慧河道===================================================

    //================海宁管网水质监测=====================

    /**
     * 设置污水零直排-智慧河道-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     * 该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addPipeCourseDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.HaiNing_Pipe.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }

    //================海宁管网水质监测=====================

    //================海宁浮标站=====================

    /**
     * 设置污水零直排-智慧河道-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     * 该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addBuoyCourseDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.HaiNing_Buoy.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }

    //================海宁浮标站=====================


    //================海宁河道微站=====================

    /**
     * 设置污水零直排-智慧河道-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     * 该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addHnRiverCourseDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.HaiNing_River.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }

    //================海宁河道微站=====================



    //================雨量计=====================

    /**
     * 设置污水零直排-智慧河道-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     * 该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addHnRainCourseDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.HaiNing_Rainfall.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }

    //================雨量计=====================

    //================企业雨排口阀门监测=====================

    /**
     *设置污水零直排-智慧河道-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     *该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addValveCourseDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.HaiNing_Valve.forEach(sensorUnitEnum -> {
            //设置默认值
            BigDecimal sensorWarningMinValue = BigDecimal.valueOf(0);
            BigDecimal sensorWarningMaxValue = BigDecimal.valueOf(0);
            //获取传感器预警配置
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RAIN_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RAIN_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensorDX(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
            if(sensorUnitEnum.getCode().equals(SensorUnitEnum.VALVE_STATE_OPEN.getCode()) ||
                sensorUnitEnum.getCode().equals(SensorUnitEnum.VALVE_STATE_CLOSED.getCode()) ||
                sensorUnitEnum.getCode().equals(SensorUnitEnum.VALVE_SWITCH_OPEN.getCode()) ||
                sensorUnitEnum.getCode().equals(SensorUnitEnum.VALVE_SWITCH_CLOSED.getCode())){
                //新增阀门开关传感器
                insertSensorValve(device, sensorUnitEnum);
            }
        });
    }

    //================企业雨排口阀门监测=====================

    //================绍兴水质监测=====================


    /**
     *设置污水零直排-智慧河道-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     *该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addSXRiverCourseDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.ShaoXing_River.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }
    //================绍兴水质监测=====================

    //================企业废水监测=====================


    /**
     *设置污水零直排-智慧河道-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     *该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addSXWasteWaterCourseDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.ShaoXing_WasteWater.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }
    //================企业废水监测=====================



    //================雨水管网监测（绍兴黄酒小镇）=====================
    /**
     *设置污水零直排-智慧河道-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     *该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addRainWaterPipeCourseDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.Shaoxing_RainWaterPipe.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }
    //================雨水管网监测（绍兴黄酒小镇）=====================





    //================污水管网监测（绍兴黄酒小镇）=====================
    /**
     *设置污水零直排-智慧河道-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     *该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addSewagePipeCourseDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.Shaoxing_SewagePipe.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }
    //================污水管网监测（绍兴黄酒小镇）=====================



    //=======夹浦雨量计1第三方数据接入=========
    public void addFlowmeterOneDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.JiaPu_Rainfall.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }


    //=======夹浦雨量计2第三方数据接入=========
    public void addFlowmeterTwoDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.JiaPu_Rainfall.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }



    //================污水管网监测（夹浦）=====================
    /**
     *设置污水零直排-智慧河道-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     *该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addJPSewagePipeCourseDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.JiaPu_SewagePipe.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }
    //================污水管网监测（绍兴黄酒小镇）=====================



    //================雨水管网监测（绍兴黄酒小镇）=====================
    /**
     *设置污水零直排-智慧河道-埭溪数据中 传感器最大、最小预警值，将传感器数据保存在数据库中
     *
     *该方法设置传感器数据的最大、最小值，并没有获取到传感器数据的最新值
     */
    public void addJPRainWaterPipeCourseDeviceSensor(DrainDevice device) {
        //遍历List保存到数据库中
        ThirdDeviceSensorConstants.JiaPu_RainWaterPipe.forEach(sensorUnitEnum -> {
            //获取传感器预警配置
            //传感器预警值最小值拼接设置
            //拼接 warnMinKey 的值，通过该key在redis缓存中获取 key 所对应的value值
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            //getConfigValue 通过该方法 获取redis 缓存中的warningMinValue值
            String warningMinValue = configService.getConfigValue(warnMinKey);
            //转化为BigDecimal值
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            //传感器预警值最大值拼接设置
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            //新增传感器
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }
    //================雨水管网监测（绍兴黄酒小镇）=====================



    //===============恒蓝云设备同步=====================
    public void addHLYDeviceSensor(DrainDevice device) {
        ThirdDeviceSensorConstants.HLY_Device.forEach(sensorUnitEnum -> {
            String warnMinKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MIN_SUFFIX;
            String warningMinValue = configService.getConfigValue(warnMinKey);
            BigDecimal sensorWarningMinValue = StringUtils.isNotBlank(warningMinValue) ?
                new BigDecimal(warningMinValue) : null;
            String warnMaxKey = SysConfigConstants.ALARM_SETTING_RIVER_COURSE_PREFIX
                + sensorUnitEnum.getCode() + SysConfigConstants.ALARM_SETTING_MAX_SUFFIX;
            String warningMaxValue = configService.getConfigValue(warnMaxKey);
            BigDecimal sensorWarningMaxValue = StringUtils.isNotBlank(warningMaxValue) ?
                new BigDecimal(warningMaxValue) : null;
            insertSensor(device, sensorUnitEnum, sensorWarningMinValue, sensorWarningMaxValue);
        });
    }
    //================恒蓝云设备同步=====================
}
