package com.park.biz.manager;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.park.biz.domain.entity.drain.DrainCamera;
import com.park.biz.domain.entity.standard.AvgWaterQualityStandards;
import com.park.biz.domain.vo.drain.*;
import com.park.biz.mapper.*;
import com.park.biz.third.daixiRiver.DaixiRiverApiManager;
import com.park.biz.third.daixiRiver.constant.DaixiCacheConstant;
import com.park.biz.third.daixiRiver.resp.DaixiRiverDeviceResp;
import com.park.biz.third.daixiRiver.resp.DaixiRiverListResp;
import com.park.biz.third.dtuip.DtuipApiManager;
import com.park.biz.third.dtuip.req.DtuipSwitcherControllerReq;
import com.park.biz.third.dtuip.resp.DtuipDeviceResp;
import com.park.biz.third.dtuip.resp.DtuipListResp;
import com.park.biz.third.dtuip.resp.DtuipSwitcherResp;
import com.park.biz.third.haiNing.buoy.BuoyApiManager;
import com.park.biz.third.haiNing.buoy.resp.BuoyDeviceResp;
import com.park.biz.third.haiNing.buoy.resp.BuoyListResp;
import com.park.biz.third.haiNing.pipe.PipeApiManager;
import com.park.biz.third.haiNing.pipe.resp.PipeDeviceResp;
import com.park.biz.third.haiNing.pipe.resp.PipeListResp;
import com.park.biz.third.haiNing.rain.RainApiManager;
import com.park.biz.third.haiNing.rain.resp.RainDeviceResp;
import com.park.biz.third.haiNing.rain.resp.RainListResp;
import com.park.biz.third.haiNing.river.RiverApiManager;
import com.park.biz.third.haiNing.river.resp.RiverDeviceResp;
import com.park.biz.third.haiNing.river.resp.RiverListResp;
import com.park.biz.third.haiNing.valve.ValveApiManager;
import com.park.biz.third.haiNing.valve.constant.ValveCacheConstant;
import com.park.biz.third.haiNing.valve.req.ValveSwitcherControllerReq;
import com.park.biz.third.haiNing.valve.resp.ValveDeviceResp;
import com.park.biz.third.haiNing.valve.resp.ValveListResp;
import com.park.biz.third.haiNing.valve.resp.ValveSwitcherResp;
import com.park.biz.third.jiapu.flowmeter.FlowmeterDataApiManager;
import com.park.biz.third.jiapu.flowmeter.resp.FlowmeterDataOneListResp;
import com.park.biz.third.jiapu.flowmeter.resp.FlowmeterDataTwoListResp;
import com.park.biz.third.jiapu.henLanYun.HLYDeviceApiManager;
import com.park.biz.third.jiapu.henLanYun.resp.HLYDeviceListResp;
import com.park.biz.third.jiapu.henLanYun.resp.HLYDeviceResp;
import com.park.biz.third.jiapu.henLanYun.resp.HLYDeviceSensorDataResp;
import com.park.biz.third.jiapu.rainWaterPipe.JPRainWaterPipeApiManager;
import com.park.biz.third.jiapu.rainWaterPipe.resp.JPRainWaterPipeDeviceResp;
import com.park.biz.third.jiapu.rainWaterPipe.resp.JPRainWaterPipeListResp;
import com.park.biz.third.jiapu.sewagePipe.JPSewagePipeApiManager;
import com.park.biz.third.jiapu.sewagePipe.resp.JPSewagePipeDeviceResp;
import com.park.biz.third.jiapu.sewagePipe.resp.JPSewagePipeListResp;
import com.park.biz.third.shaoxing.rainWaterPipe.RainWaterPipeApiManager;
import com.park.biz.third.shaoxing.rainWaterPipe.resp.RainWaterPipeDeviceResp;
import com.park.biz.third.shaoxing.rainWaterPipe.resp.RainWaterPipeListResp;
import com.park.biz.third.shaoxing.river.SXRiverApiManager;
import com.park.biz.third.shaoxing.river.resp.SXRiverDataDeviceSensorResp;
import com.park.biz.third.shaoxing.river.resp.SXRiverDeviceResp;
import com.park.biz.third.shaoxing.river.resp.SXRiverListResp;
import com.park.biz.third.shaoxing.sewagePipe.SewagePipeApiManager;
import com.park.biz.third.shaoxing.sewagePipe.resp.SewagePipeDeviceResp;
import com.park.biz.third.shaoxing.sewagePipe.resp.SewagePipeListResp;
import com.park.biz.third.shaoxing.wasteWater.SXWasteWaterApiManager;
import com.park.biz.third.shaoxing.wasteWater.resp.SXWasteWaterDataDeviceSensorResp;
import com.park.biz.third.shaoxing.wasteWater.resp.SXWasteWaterDeviceResp;
import com.park.biz.third.shaoxing.wasteWater.resp.SXWasteWaterListResp;
import com.park.biz.third.video.HIKVISIONManager;
import com.park.biz.third.video.resp.HIKVISIONCameraResp;
import com.park.biz.third.video.resp.HIKVISIONDeviceResp;
import com.park.common.enums.OnOfflineEnum;
import com.park.common.enums.device.*;
import com.park.common.utils.*;
import com.park.system.domain.SysOss;
import com.park.system.mapper.SysOssMapper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.biz.domain.bo.drain.DeviceSwitchEmValveBo;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.entity.drain.DrainSensor;
import com.park.biz.third.gmhj.GmhjApiManager;
import com.park.biz.third.gmhj.req.GmhjBizMonitorReportReq;
import com.park.biz.third.gmhj.req.GmhjGetValveStatusReq;
import com.park.biz.third.gmhj.req.GmhjGetViodeAddressReq;
import com.park.biz.third.gmhj.req.GmhjSetValveStatusReq;
import com.park.biz.third.gmhj.req.GmhjYzWellDataReportReq;
import com.park.biz.third.gmhj.resp.GmhjBaseResp;
import com.park.biz.third.gmhj.resp.GmhjGetValveStatusResp;
import com.park.biz.third.gmhj.resp.GmhjGetViodeAddressResp;
import com.park.biz.third.gmhj.resp.GmhjQueryBaseFacilityResp;
import com.park.biz.third.gmhj.resp.GmhjQueryYzWellFacilityResp;
import com.park.common.constant.PointConstants;
import com.park.common.constant.SysConfigConstants;
import com.park.common.constant.ThirdDeviceSensorConstants;
import com.park.common.core.service.ConfigService;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.YesNoEnum;
import com.park.common.exception.ServiceException;

import cn.hutool.core.util.StrUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 设备数据处理
 * @Author: 王海林
 * @Date: 2023/6/1
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DeviceManager {

    private final DrainDeviceMapper drainDeviceMapper;
    private final SysOssMapper sysOssMapper;
    private final DrainSensorMapper drainSensorMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;
    private final DrainCameraMapper drainCameraMapper;

    private final GmhjApiManager gmhjApiManager;
    private final DeviceAlarmManager deviceAlarmManager;
    private final AlarmManager alarmManager;
    private final SensorManager sensorManager;
    private final ConfigService configService;
    //阀门开关数据
    private final DrainValveMapper drainValveMapper;

    //污水零直排-智慧河道-埭溪数据雨水
    private final DtuipApiManager dtuipApiManager;

    //污水零直排-智慧河道-埭溪数据河道
    private final DaixiRiverApiManager daixiRiverApiManager;

    //水质量标准表-用于维护表 水环境质量标准基本项目标准限值
    private final AvgWaterQualityStandardsMapper avgWaterQualityStandardsMapper;

    //====================================海宁===================================================

    //管网设备
    private final PipeApiManager pipeApiManager;
    //浮标站
    private final BuoyApiManager buoyApiManager;
    //河道微站
    private final RiverApiManager riverApiManager;
    //瞬时降雨量
    private final RainApiManager rainApiManager;
    //企业雨排口阀门监测
    private final ValveApiManager valveApiManager;



    //====================================海宁===================================================


    //=========绍兴黄酒小镇===========

    //河道水质监测
    private final SXRiverApiManager sxRiverApiManager;
    //河道水质监测
    private final SXWasteWaterApiManager sxWasteWaterApiManager;
    //雨水管网监测（绍兴黄酒小镇）
    private final RainWaterPipeApiManager rainWaterPipeApiManager;
    //污水管网监测（绍兴黄酒小镇）
    private final SewagePipeApiManager sewagePipeApiManager;



    //=========绍兴黄酒小镇===========


    //=============夹浦================

    //第三方流量计
    private final FlowmeterDataApiManager flowmeterDataApiManager;

    //雨水管网监测
    private final JPRainWaterPipeApiManager jpRainWaterPipeApiManager;
    //污水管网监测
    private final JPSewagePipeApiManager jpSewagePipeApiManager;
    //海康视频设备
    private final HIKVISIONManager hikvisionManager;
    //恒蓝云设备
    private final HLYDeviceApiManager hlyDeviceApiManager;

    //=============夹浦================

    //===========恒蓝云设备对接===========

    /**
     *同步 污水零直排-智慧河道-雨水管控数据接口 设备数据
     */
    public void syncHLYDevice() {
        //获取物联网 设备数据，此时只有设备数据
        HLYDeviceListResp<HLYDeviceResp> resp = hlyDeviceApiManager.api_getDeviceList();
        if (resp == null || resp.getData() == null) {
            return;
        }
        resp.getData().forEach(item -> {
            //更新设备信息
            syncHLYDeviceData(item);
        });
    }




    /**
     *同步 污水零直排-智慧河道-埭溪数据接口-设备数据保存在本地数据库中
     */
    private DrainDevice syncHLYDeviceData(HLYDeviceResp resp) {
        try {
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDevGId())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
//                editDrainDevice.setDeviceName(resp.getDeviceName());
                editDrainDevice.setDeviceStatus(OnOfflineEnum.ONLINE.getInfo().equals(resp.getDevStatus()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                editDrainDevice.setActiveTime(OnOfflineEnum.ONLINE.getInfo().equals(resp.getDevStatus()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                String sensorNames = ThirdDeviceSensorConstants.HLY_Device.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDevName());
                addDrainDevice.setDeviceSerial(resp.getDevGId());
                addDrainDevice.setDeviceStatus(OnOfflineEnum.ONLINE.getInfo().equals(resp.getDevStatus()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                addDrainDevice.setDeviceType(DeviceTypeEnum.HLY_Device.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;
                sensorManager.addHLYDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     *同步污水零直排-智慧河道-测试数据接口-更新传感器数据
     *用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncHLYDeviceSensor() {
        HLYDeviceListResp<HLYDeviceResp> resp = hlyDeviceApiManager.api_getDeviceList();
        if (resp == null || resp.getData() == null) {
            return;
        }
        resp.getData().forEach(device -> {
            HLYDeviceListResp<HLYDeviceSensorDataResp> sensorResp = hlyDeviceApiManager.api_getDeviceSensorDataList(device.getDevGId());
            if (sensorResp == null || sensorResp.getData() == null) {
                return;
            }
            device.setSensorsList(sensorResp.getData());
            //获取到设备与传感器数据
        });
        resp.getData().forEach(item -> syncHLYDeviceSensorData(item));
    }


    /**
     *同步传感器数据
     */
    private void syncHLYDeviceSensorData(HLYDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = HLYDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


    //===========恒蓝云设备对接===========

    //===========雨水管网监测（夹浦）===========
    /**
     *同步 污水零直排-智慧河道-雨水管控数据接口 设备数据
     */
    public void syncJPRainWaterPipeDevice() {
        //获取物联网 设备数据，此时只有设备数据
        JPRainWaterPipeListResp<JPRainWaterPipeDeviceResp> resp = jpRainWaterPipeApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncJPRainWaterPipeDeviceData(item);
        });
    }




    /**
     *同步 污水零直排-智慧河道-埭溪数据接口-设备数据保存在本地数据库中
     */
    private DrainDevice syncJPRainWaterPipeDeviceData(JPRainWaterPipeDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //第一次对设备信息进行本地存储
                //获取传感器名称
                //获取List<SensorUnitEnum>数据流中的传感器名称，拼接为一个String
                // 下列代码设计逻辑：
                //设备数据只需要存储一次，为了后续减少该设备传感器字段信息的修改，
                //故在第一次存储设备时，将同类型设备下的所有传感器名称，
                //拼接为字符串存储在设备列表中
                /* 污水零直排-智慧河道-埭溪数据接口中 的传感器类型全部在在 DTUIP_DEVICE中 */
                String sensorNames = ThirdDeviceSensorConstants.JiaPu_RainWaterPipe.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.JiaPu_RainWaterPipe.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addJPRainWaterPipeCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     *同步污水零直排-智慧河道-测试数据接口-更新传感器数据
     *用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncJPRainWaterPipeDeviceSensor() {
        JPRainWaterPipeListResp<JPRainWaterPipeDeviceResp> resp = jpRainWaterPipeApiManager.api_getDeviceSensorDataList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        //获取到设备与传感器数据
        resp.getDataList().forEach(item -> syncJPRainWaterPipeDeviceSensorData(item));
    }


    /**
     *同步传感器数据
     */
    private void syncJPRainWaterPipeDeviceSensorData(JPRainWaterPipeDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = JPRainWaterPipeDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


    //==========雨水管网监测（夹浦）===========

    //===========污水管网监测（夹浦）===========
    /**
     *同步 污水零直排-智慧河道-雨水管控数据接口 设备数据
     */
    public void syncJPSewagePipeDevice() {
        //获取物联网 设备数据，此时只有设备数据
        JPSewagePipeListResp<JPSewagePipeDeviceResp> resp = jpSewagePipeApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncJPSewagePipeDeviceData(item);
        });
    }




    /**
     *同步 污水零直排-智慧河道-埭溪数据接口-设备数据保存在本地数据库中
     */
    private DrainDevice syncJPSewagePipeDeviceData(JPSewagePipeDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //第一次对设备信息进行本地存储
                //获取传感器名称
                //获取List<SensorUnitEnum>数据流中的传感器名称，拼接为一个String
                // 下列代码设计逻辑：
                //设备数据只需要存储一次，为了后续减少该设备传感器字段信息的修改，
                //故在第一次存储设备时，将同类型设备下的所有传感器名称，
                //拼接为字符串存储在设备列表中
                /* 污水零直排-智慧河道-埭溪数据接口中 的传感器类型全部在在 DTUIP_DEVICE中 */
                String sensorNames = ThirdDeviceSensorConstants.JiaPu_SewagePipe.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.JiaPu_SewagePipe.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addJPSewagePipeCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     *同步污水零直排-智慧河道-测试数据接口-更新传感器数据
     *用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncJPSewagePipeDeviceSensor() {
        JPSewagePipeListResp<JPSewagePipeDeviceResp> resp = jpSewagePipeApiManager.api_getDeviceSensorDataList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        //获取到设备与传感器数据
        resp.getDataList().forEach(item -> syncJPSewagePipeDeviceSensorData(item));
    }


    /**
     *同步传感器数据
     */
    private void syncJPSewagePipeDeviceSensorData(JPSewagePipeDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = JPSewagePipeDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


    //=============污水管网监测（夹浦）=================

    /**
     * 夹浦流量计设备1 设备
     *
     * */
    public void syncFlowmeterDeviceData(){
        List<DrainDevice> deviceList = drainDeviceMapper.selectList(Wrappers.<DrainDevice>query().lambda()
            .in(DrainDevice::getDeviceType,
                Arrays.asList(DeviceTypeEnum.JiaPu_Rainfall.getCode())));
        deviceList.forEach(device->{
            if (Objects.isNull(device.getSensorNames())){
                String sensorNames = null;
                if (device.getDeviceType().equals(DeviceTypeEnum.JiaPu_Rainfall.getCode())){
                    sensorNames = ThirdDeviceSensorConstants.JiaPu_Rainfall.stream()
                        .map(sensorUnitEnum -> sensorUnitEnum.getName())
                        .collect(Collectors.joining(","));
                    //新增传感器
                    sensorManager.addFlowmeterOneDeviceSensor(device);
                }
                device.setSensorNames(sensorNames);
                drainDeviceMapper.updateById(device);
            }
        });
    }

    /**
     * 夹浦流量计设备1 传感器
     */
    public void syncFlowmeterOneDeviceSensorData() {
        List<DrainDevice> deviceList = drainDeviceMapper.selectList(Wrappers.<DrainDevice>query().lambda()
            .eq(DrainDevice::getDeviceSerial,"3305220127JPYLJA")
            .in(DrainDevice::getDeviceType,
                Arrays.asList(DeviceTypeEnum.JiaPu_Rainfall.getCode())));
        deviceList.forEach(device->{
            FlowmeterDataOneListResp resp = flowmeterDataApiManager.getFlowmeterDataOne();
            if (resp == null || resp.getData() == null) {
                return;
            }
            //获取到设备与传感器数据
            syncFlowmeterOneDeviceSensorData(device,resp);
        });
    }


    /**
     * 夹浦流量计设备1
     */
    private void syncFlowmeterOneDeviceSensorData(DrainDevice device, FlowmeterDataOneListResp resp) {
        //解析数据
        SensorReportDataDto dto = FlowmeterDataOneListResp.convertToSensorReportDataDto(device,resp);
        this.deviceDataReport(dto);
    }



    /**
     * 夹浦流量计设
     */
    public void syncFlowmeterTwoDeviceSensorData() {
        List<DrainDevice> deviceList = drainDeviceMapper.selectList(Wrappers.<DrainDevice>query().lambda()
            .eq(DrainDevice::getDeviceSerial,"3305220127JPYLJB")
            .in(DrainDevice::getDeviceType,
                Arrays.asList(DeviceTypeEnum.JiaPu_Rainfall.getCode())));
        deviceList.forEach(device->{
            FlowmeterDataTwoListResp resp = flowmeterDataApiManager.getFlowmeterDataTwo();
            if (resp == null || resp.getData() == null) {
                return;
            }
            //获取到设备与传感器数据
            syncFlowmeterTwoDeviceSensorData(device,resp);
        });
    }


    /**
     * 夹浦流量计设备2
     */
    private void syncFlowmeterTwoDeviceSensorData(DrainDevice device, FlowmeterDataTwoListResp resp) {
        //解析数据
        SensorReportDataDto dto = FlowmeterDataTwoListResp.convertToSensorReportDataDto(device,resp);
        this.deviceDataReport(dto);
    }

    //===========污水管网监测（绍兴黄酒小镇）===========
    /**
     *同步 污水零直排-智慧河道-雨水管控数据接口 设备数据
     */
    public void syncSewagePipeDevice() {
        //获取物联网 设备数据，此时只有设备数据
        SewagePipeListResp<SewagePipeDeviceResp> resp = sewagePipeApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncSewagePipeDeviceData(item);
        });
    }




    /**
     *同步 污水零直排-智慧河道-埭溪数据接口-设备数据保存在本地数据库中
     */
    private DrainDevice syncSewagePipeDeviceData(SewagePipeDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //第一次对设备信息进行本地存储
                //获取传感器名称
                //获取List<SensorUnitEnum>数据流中的传感器名称，拼接为一个String
                // 下列代码设计逻辑：
                //设备数据只需要存储一次，为了后续减少该设备传感器字段信息的修改，
                //故在第一次存储设备时，将同类型设备下的所有传感器名称，
                //拼接为字符串存储在设备列表中
                /* 污水零直排-智慧河道-埭溪数据接口中 的传感器类型全部在在 DTUIP_DEVICE中 */
                String sensorNames = ThirdDeviceSensorConstants.Shaoxing_SewagePipe.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.Shaoxing_SewagePipe.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addSewagePipeCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     *同步污水零直排-智慧河道-测试数据接口-更新传感器数据
     *用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncSewagePipeDeviceSensor() {
        SewagePipeListResp<SewagePipeDeviceResp> resp = sewagePipeApiManager.api_getDeviceSensorDataList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        //获取到设备与传感器数据
        resp.getDataList().forEach(item -> syncSewagePipeDeviceSensorData(item));
    }


    /**
     *同步传感器数据
     */
    private void syncSewagePipeDeviceSensorData(SewagePipeDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = SewagePipeDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


    //=============污水管网监测（绍兴黄酒小镇）=================




    //===========雨水管网监测（绍兴黄酒小镇）===========
    /**
     *同步 污水零直排-智慧河道-雨水管控数据接口 设备数据
     */
    public void syncRainWaterPipeDevice() {
        //获取物联网 设备数据，此时只有设备数据
        RainWaterPipeListResp<RainWaterPipeDeviceResp> resp = rainWaterPipeApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncRainWaterPipeDeviceData(item);
        });
    }




    /**
     *同步 污水零直排-智慧河道-埭溪数据接口-设备数据保存在本地数据库中
     */
    private DrainDevice syncRainWaterPipeDeviceData(RainWaterPipeDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //第一次对设备信息进行本地存储
                //获取传感器名称
                //获取List<SensorUnitEnum>数据流中的传感器名称，拼接为一个String
                // 下列代码设计逻辑：
                //设备数据只需要存储一次，为了后续减少该设备传感器字段信息的修改，
                //故在第一次存储设备时，将同类型设备下的所有传感器名称，
                //拼接为字符串存储在设备列表中
                /* 污水零直排-智慧河道-埭溪数据接口中 的传感器类型全部在在 DTUIP_DEVICE中 */
                String sensorNames = ThirdDeviceSensorConstants.Shaoxing_RainWaterPipe.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.Shaoxing_RainWaterPipe.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addRainWaterPipeCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     *同步污水零直排-智慧河道-测试数据接口-更新传感器数据
     *用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncRainWaterPipeDeviceSensor() {
        RainWaterPipeListResp<RainWaterPipeDeviceResp> resp = rainWaterPipeApiManager.api_getDeviceSensorDataList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        //获取到设备与传感器数据
        resp.getDataList().forEach(item -> syncRainWaterPipeDeviceSensorData(item));
    }


    /**
     *同步传感器数据
     */
    private void syncRainWaterPipeDeviceSensorData(RainWaterPipeDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = RainWaterPipeDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


    //=============雨水管网监测（绍兴黄酒小镇）=================




    //===========企业废水监测======================
    /**
     *同步 污水零直排-智慧河道-企业废水监测 设备数据
     */
    public void syncSXWasteWaterDevice() {
        //获取物联网 设备数据，此时只有设备数据
        SXWasteWaterListResp<SXWasteWaterDeviceResp> resp = sxWasteWaterApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncSXWasteWaterDeviceData(item);
        });
    }

    /**
     *同步 污水零直排-智慧河道-企业废水监测接口(小时接口通用)
     */
    public void syncSXWasteWaterHourDataDevice() {
        //获取物联网 设备数据，此时只有设备数据
        List<SXWasteWaterDataDeviceSensorResp> resp = sxWasteWaterApiManager.api_getZxjkHourData();
        if (resp == null || resp.size() < 0) {
            return;
        }
        resp.forEach(item -> {
            //更新设备信息
            syncSXWasteWaterDeviceData(item);
        });
    }

    /**
     *同步 污水零直排-智慧河道-企业废水监测接口(日接口通用)
     */
    public void syncSXWasteWaterDayDataDevice() {
        //获取物联网 设备数据，此时只有设备数据
        List<SXWasteWaterDataDeviceSensorResp> resp = sxWasteWaterApiManager.api_getZxjkDayData();
        if (resp == null || resp.size() < 0) {
            return;
        }
        resp.forEach(item -> {
            //更新设备信息
            syncSXWasteWaterDeviceData(item);
        });
    }

    /**
     * 水质自动站小时数据接口(会稽山绍兴酒股份有限公司)携参
     */
    public void syncSXWasteWaterHourDataWithParameterDevice() {
        List<SXWasteWaterDataDeviceSensorResp> resp = sxWasteWaterApiManager.api_getZxjkHourDataWithParameter();
        if (resp == null || resp.size() < 0) {
            return;
        }
        resp.forEach(item -> {
            //更新设备信息
            syncSXWasteWaterDeviceData(item);
        });
    }

    /**
     *同步 污水零直排-智慧河道-企业废水
     */
    private DrainDevice syncSXWasteWaterDeviceData(SXWasteWaterDataDeviceSensorResp resp) {
        try {
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getOUTPUTCODE())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                String sensorNames = ThirdDeviceSensorConstants.ShaoXing_WasteWater.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getPsname());
                addDrainDevice.setDeviceSerial(resp.getOUTPUTCODE());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.ShaoXing_WasteWater.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;
                //新增传感器
                sensorManager.addSXWasteWaterCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> 获取企业废水接口 -> 异常", e);
        }
        return null;
    }

    /**
     *同步 污水零直排-智慧河道-企业废水接口
     */
    private DrainDevice syncSXWasteWaterDeviceData(SXWasteWaterDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                String sensorNames = ThirdDeviceSensorConstants.ShaoXing_WasteWater.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.ShaoXing_WasteWater.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addSXWasteWaterCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> 获取企业废水接口 -> 异常", e);
        }
        return null;
    }




    /**
     *同步污水零直排-智慧河道-企业废水接口
     *用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncSXWasteWaterHourDataDeviceSensor() {
        List<SXWasteWaterDataDeviceSensorResp> resp = sxWasteWaterApiManager.api_getZxjkHourData();
        if (resp == null || resp.size() < 0) {
            return;
        }
        //获取到设备与传感器数据
        resp.forEach(item -> syncSXWasteWaterDeviceSensorData(item));
    }


    /**
     *同步污水零直排-智慧河道-企业废水接口
     *用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncSXWasteWaterHourDataWithParameterDeviceSensor() {
        List<SXWasteWaterDataDeviceSensorResp> resp = sxWasteWaterApiManager.api_getZxjkHourDataWithParameter();
        if (resp == null || resp.size() < 0) {
            return;
        }
        //获取到设备与传感器数据
        resp.forEach(item -> syncSXWasteWaterDeviceSensorData(item));
    }

    /**
     *同步污水零直排-智慧河道-企业废水接口
     *用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncSXWasteWaterDayDataDeviceSensor() {
        List<SXWasteWaterDataDeviceSensorResp> resp = sxWasteWaterApiManager.api_getZxjkDayData();
        if (resp == null || resp.size() < 0) {
            return;
        }
        //获取到设备与传感器数据
        resp.forEach(item -> syncSXWasteWaterDeviceSensorData(item));
    }


    /**
     *同步传感器数据
     */
    private void syncSXWasteWaterDeviceSensorData(SXWasteWaterDataDeviceSensorResp resp) {
        //解析数据
        SensorReportDataDto dto = SXWasteWaterDataDeviceSensorResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }

    /**
     *同步传感器数据
     */
    private void syncSXWasteWaterDataDayDeviceSensorData(SXWasteWaterDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = SXWasteWaterDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


//=============河道水质监测===================================


    //===========河道水质监测======================
    /**
     *同步 污水零直排-智慧河道-河道水质监测 设备数据
     */
    public void syncSXRiverDevice() {
        //获取物联网 设备数据，此时只有设备数据
        SXRiverListResp<SXRiverDeviceResp> resp = sxRiverApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncSXRiverDeviceData(item);
        });
    }

    /**
     *同步 污水零直排-智慧河道-水质自动站日数据接口
     */
    public void syncSXRiverDataDayDevice() {
        //获取物联网 设备数据，此时只有设备数据
        List<SXRiverDataDeviceSensorResp> resp = sxRiverApiManager.api_getZdjcHourData();
        if (resp == null || resp.size() < 0) {
            return;
        }
        resp.forEach(item -> {
            //更新设备信息
            syncSXRiverDataDayDeviceData(item);
        });
    }

    /**
     *同步 污水零直排-智慧河道-河道水质接口-设备数据保存在本地数据库中
     */
    private DrainDevice syncSXRiverDataDayDeviceData(SXRiverDataDeviceSensorResp resp) {
        try {
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getZDID())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                String sensorNames = ThirdDeviceSensorConstants.ShaoXing_River.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getZdmc());
                addDrainDevice.setDeviceSerial(resp.getZDID());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.ShaoXing_River.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;
                //新增传感器
                sensorManager.addSXRiverCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }

    /**
     *同步 污水零直排-智慧河道-河道水质接口-设备数据保存在本地数据库中
     */
    private DrainDevice syncSXRiverDeviceData(SXRiverDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //第一次对设备信息进行本地存储
                //获取传感器名称
                //获取List<SensorUnitEnum>数据流中的传感器名称，拼接为一个String
                // 下列代码设计逻辑：
                //设备数据只需要存储一次，为了后续减少该设备传感器字段信息的修改，
                //故在第一次存储设备时，将同类型设备下的所有传感器名称，
                //拼接为字符串存储在设备列表中
                /* 污水零直排-智慧河道-埭溪数据接口中 的传感器类型全部在在 DTUIP_DEVICE中 */
                String sensorNames = ThirdDeviceSensorConstants.ShaoXing_River.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.ShaoXing_River.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addSXRiverCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     *同步污水零直排-智慧河道-河道水质接口-更新传感器数据
     *用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncSXRiverDeviceSensor() {
        SXRiverListResp<SXRiverDeviceResp> resp = sxRiverApiManager.api_getDeviceSensorDataList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        //获取到设备与传感器数据
        resp.getDataList().forEach(item -> syncSXRiverDeviceSensorData(item));
    }

    /**
     * 水质自动站小时数据接口
     */
    public void syncSXRiverDataHourDeviceSensor() {
        List<SXRiverDataDeviceSensorResp> resp = sxRiverApiManager.api_getZdjcHourData();
        if (resp == null || resp.size() < 0) {
            return;
        }
        //获取到设备与传感器数据
        resp.forEach(item -> syncSXRiverDataHourDeviceSensorData(item));
    }

    /**
     *同步传感器数据
     */
    private void syncSXRiverDataHourDeviceSensorData(SXRiverDataDeviceSensorResp resp) {
        //解析数据
        SensorReportDataDto dto = SXRiverDataDeviceSensorResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }

    /**
     *同步传感器数据
     */
    private void syncSXRiverDeviceSensorData(SXRiverDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = SXRiverDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


//=============河道水质监测===================================










    //===========企业雨排口阀门监测======================
    /**
     *同步 污水零直排-智慧河道-雨水管控数据接口 设备数据
     */
    public void syncValveDevice() {
        //获取物联网 设备数据，此时只有设备数据
        ValveListResp<ValveDeviceResp> resp = valveApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncValveDeviceData(item);
        });
    }




    /**
     *同步 污水零直排-智慧河道-埭溪数据接口-设备数据保存在本地数据库中
     */
    private DrainDevice syncValveDeviceData(ValveDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //第一次对设备信息进行本地存储
                //获取传感器名称
                //获取List<SensorUnitEnum>数据流中的传感器名称，拼接为一个String
                // 下列代码设计逻辑：
                //设备数据只需要存储一次，为了后续减少该设备传感器字段信息的修改，
                //故在第一次存储设备时，将同类型设备下的所有传感器名称，
                //拼接为字符串存储在设备列表中
                /* 污水零直排-智慧河道-埭溪数据接口中 的传感器类型全部在在 DTUIP_DEVICE中 */
                String sensorNames = ThirdDeviceSensorConstants.HaiNing_Valve.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.HaiNing_Valve.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addValveCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     *同步污水零直排-智慧河道-测试数据接口-更新传感器数据
     *用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncValveDeviceSensor() {
        ValveListResp<ValveDeviceResp> resp = valveApiManager.api_getDeviceSensorDataList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        //获取到设备与传感器数据
        resp.getDataList().forEach(item -> syncValveDeviceSensorData(item));
    }


    /**
     *同步传感器数据
     */
    private void syncValveDeviceSensorData(ValveDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = ValveDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


//=============企业雨排口阀门监测===================================


    //====================================海宁管网===================================================
    /**
     * 同步 污水零直排-智慧河道-雨水管控数据接口 设备数据
     */
    public void syncPipeDevice() {
        //获取物联网 设备数据，此时只有设备数据
        PipeListResp<PipeDeviceResp> resp = pipeApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncPipeDeviceData(item);
        });
    }




    /**
     * 同步 污水零直排-智慧河道-埭溪数据接口   - 设备数据保存在本地数据库中
     */
    private DrainDevice syncPipeDeviceData(PipeDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //第一次对设备信息进行本地存储
                //获取传感器名称
                //获取List<SensorUnitEnum>数据流中的传感器名称，拼接为一个String
                // 下列代码设计逻辑：
                //设备数据只需要存储一次，为了后续减少该设备传感器字段信息的修改，
                //故在第一次存储设备时，将同类型设备下的所有传感器名称，
                //拼接为字符串存储在设备列表中
                /* 污水零直排-智慧河道-埭溪数据接口中 的传感器类型全部在在 DTUIP_DEVICE中 */
                String sensorNames = ThirdDeviceSensorConstants.HaiNing_Pipe.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.HaiNing_PIPE.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addPipeCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     * 同步污水零直排-智慧河道-测试数据接口  - 更新传感器数据
     * 用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncPipeDeviceSensor() {
        PipeListResp<PipeDeviceResp> resp = pipeApiManager.api_getDeviceSensorDataList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        //获取到设备与传感器数据
        resp.getDataList().forEach(item -> syncPipeDeviceSensorData(item));
    }


    /**
     * 同步传感器数据
     */
    private void syncPipeDeviceSensorData(PipeDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = PipeDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


//====================================海宁管网===================================================



    //====================================海宁浮标站===================================================
    /**
     * 同步 污水零直排-智慧河道-雨水管控数据接口 设备数据
     */
    public void syncBuoyDevice() {
        //获取物联网 设备数据，此时只有设备数据
        BuoyListResp<BuoyDeviceResp> resp = buoyApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncBuoyDeviceData(item);
        });
    }




    /**
     * 同步 污水零直排-智慧河道-埭溪数据接口   - 设备数据保存在本地数据库中
     */
    private DrainDevice syncBuoyDeviceData(BuoyDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //第一次对设备信息进行本地存储
                //获取传感器名称
                //获取List<SensorUnitEnum>数据流中的传感器名称，拼接为一个String
                // 下列代码设计逻辑：
                //设备数据只需要存储一次，为了后续减少该设备传感器字段信息的修改，
                //故在第一次存储设备时，将同类型设备下的所有传感器名称，
                //拼接为字符串存储在设备列表中
                /* 污水零直排-智慧河道-埭溪数据接口中 的传感器类型全部在在 DTUIP_DEVICE中 */
                String sensorNames = ThirdDeviceSensorConstants.HaiNing_Buoy.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.HaiNing_Buoy.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addBuoyCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     * 同步污水零直排-智慧河道-测试数据接口  - 更新传感器数据
     * 用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncBuoyDeviceSensor() {
        BuoyListResp<BuoyDeviceResp> resp = buoyApiManager.api_getDeviceSensorDataList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        //获取到设备与传感器数据
        resp.getDataList().forEach(item -> syncBuoyDeviceSensorData(item));
    }


    /**
     * 同步传感器数据
     */
    private void syncBuoyDeviceSensorData(BuoyDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = BuoyDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


//====================================海宁浮标站===================================================



//============河道微站===============
    /**
     * 同步 污水零直排-智慧河道-雨水管控数据接口 设备数据
     */
    public void syncRiverDevice() {
        //获取物联网 设备数据，此时只有设备数据
        RiverListResp<RiverDeviceResp> resp = riverApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncRiverDeviceData(item);
        });
    }




    /**
     * 同步 污水零直排-智慧河道-埭溪数据接口   - 设备数据保存在本地数据库中
     */
    private DrainDevice syncRiverDeviceData(RiverDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //第一次对设备信息进行本地存储
                //获取传感器名称
                //获取List<SensorUnitEnum>数据流中的传感器名称，拼接为一个String
                // 下列代码设计逻辑：
                //设备数据只需要存储一次，为了后续减少该设备传感器字段信息的修改，
                //故在第一次存储设备时，将同类型设备下的所有传感器名称，
                //拼接为字符串存储在设备列表中
                /* 污水零直排-智慧河道-埭溪数据接口中 的传感器类型全部在在 DTUIP_DEVICE中 */
                String sensorNames = ThirdDeviceSensorConstants.HaiNing_River.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.HaiNing_River.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addHnRiverCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     * 同步污水零直排-智慧河道-测试数据接口  - 更新传感器数据
     * 用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncRiverDeviceSensor() {
        RiverListResp<RiverDeviceResp> resp = riverApiManager.api_getDeviceSensorDataList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        //获取到设备与传感器数据
        resp.getDataList().forEach(item -> syncRiverDeviceSensorData(item));
    }


    /**
     * 同步传感器数据
     */
    private void syncRiverDeviceSensorData(RiverDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = RiverDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


//===============河道微站=============


    //============雨量计===============
    /**
     * 同步 污水零直排-智慧河道-雨水管控数据接口 设备数据
     */
    public void syncHnRainDevice() {
        //获取物联网 设备数据，此时只有设备数据
        RainListResp<RainDeviceResp> resp = rainApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncHnRainDeviceData(item);
        });
    }




    /**
     * 同步 污水零直排-智慧河道-埭溪数据接口   - 设备数据保存在本地数据库中
     */
    private DrainDevice syncHnRainDeviceData(RainDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //第一次对设备信息进行本地存储
                //获取传感器名称
                //获取List<SensorUnitEnum>数据流中的传感器名称，拼接为一个String
                // 下列代码设计逻辑：
                //设备数据只需要存储一次，为了后续减少该设备传感器字段信息的修改，
                //故在第一次存储设备时，将同类型设备下的所有传感器名称，
                //拼接为字符串存储在设备列表中
                /* 污水零直排-智慧河道-埭溪数据接口中 的传感器类型全部在在 DTUIP_DEVICE中 */
                String sensorNames = ThirdDeviceSensorConstants.HaiNing_Rainfall.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.HaiNing_Rainfall.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addHnRainCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     * 同步污水零直排-智慧河道-测试数据接口  - 更新传感器数据
     * 用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncHnRainDeviceSensor() {
        RainListResp<RainDeviceResp> resp = rainApiManager.api_getDeviceSensorDataList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        //获取到设备与传感器数据
        resp.getDataList().forEach(item -> syncHnRainDeviceSensorData(item));
    }


    /**
     * 同步传感器数据
     */
    private void syncHnRainDeviceSensorData(RainDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = RainDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


//===============雨量计=============





//====================================智慧河道===================================================
    /**
     * 同步 污水零直排-智慧河道-雨水管控数据接口 设备数据
     */
    public void syncDaixiRiverDevice() {
        //获取物联网 设备数据，此时只有设备数据
        DaixiRiverListResp<DaixiRiverDeviceResp> resp = daixiRiverApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncDaixiRiverDeviceData(item);
        });
    }




    /**
     * 同步 污水零直排-智慧河道-埭溪数据接口   - 设备数据保存在本地数据库中
     */
    private DrainDevice syncDaixiRiverDeviceData(DaixiRiverDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //第一次对设备信息进行本地存储
                //获取传感器名称
                //获取List<SensorUnitEnum>数据流中的传感器名称，拼接为一个String
                // 下列代码设计逻辑：
                //设备数据只需要存储一次，为了后续减少该设备传感器字段信息的修改，
                //故在第一次存储设备时，将同类型设备下的所有传感器名称，
                //拼接为字符串存储在设备列表中
                /* 污水零直排-智慧河道-埭溪数据接口中 的传感器类型全部在在 DTUIP_DEVICE中 */
                String sensorNames = ThirdDeviceSensorConstants.DaiXi_DEVICE.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为智慧河道设备
                addDrainDevice.setDeviceType(DeviceTypeEnum.DTUIP.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addRiverCourseDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     * 同步污水零直排-智慧河道-测试数据接口  - 更新传感器数据
     * 用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncDaixiRiverDeviceSensor() {
        DaixiRiverListResp<DaixiRiverDeviceResp> resp = daixiRiverApiManager.api_getDeviceSensorDataList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        //获取到设备与传感器数据
        resp.getDataList().forEach(item -> syncDaixiRiverDeviceSensorData(item));
    }


    /**
     * 同步传感器数据
     */
    private void syncDaixiRiverDeviceSensorData(DaixiRiverDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = DaixiRiverDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


//====================================智慧河道===================================================





//====================================雨水管控===================================================
    /**
     * 同步 污水零直排-雨水管控-雨水管控数据接口 设备数据
     */
    public void syncRainDevice() {
        //获取 雨水管控   物联网 设备数据，此时只有设备数据
        DtuipListResp<DtuipDeviceResp> resp = dtuipApiManager.api_getDeviceList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        resp.getDataList().forEach(item -> {
            //更新设备信息
            syncRainDeviceData(item);
        });
    }




    /**
     * 同步 污水零直排-雨水管控-埭溪数据接口   - 设备数据保存在本地数据库中
     */
    private DrainDevice syncRainDeviceData(DtuipDeviceResp resp) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (StringUtils.isNotBlank(resp.getLat()) && StringUtils.isNotBlank(resp.getLng())) {
                //坐标系转换
                double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(
                    Double.valueOf(resp.getLat()), Double.valueOf(resp.getLng()));
                lat = BigDecimal.valueOf(wgsGpsList[0]);
                lon = BigDecimal.valueOf(wgsGpsList[1]);
            }
            //在我们的本地库中查询是否有该设备信息，有则更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, resp.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                //更新设备经纬度
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //如果位置名称不为空，且经纬度不为null
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    //更新经纬度
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                //关闭设备名称字段的更新
                //editDrainDevice.setDeviceName(resp.getDeviceName());
                //判断设备在线状态，如果在线 则2：正常 否则 1：离线
//                if(resp.getIsLine().equals(0)){
//                    System.out.println(resp.getDeviceName());
//                }
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置最后连接时间，如果在线最后连接时间就是 设备当前的在线时间
                editDrainDevice.setActiveTime(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DateUtils.getNowDate() : null);
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //第一次对设备信息进行本地存储
                //获取传感器名称
                //获取List<SensorUnitEnum>数据流中的传感器名称，拼接为一个String
                // 下列代码设计逻辑：
                //设备数据只需要存储一次，为了后续减少该设备传感器字段信息的修改，
                //故在第一次存储设备时，将同类型设备下的所有传感器名称，
                //拼接为字符串存储在设备列表中
                /* 污水零直排-雨水管控-埭溪数据接口中 的传感器类型全部在在 PIPE_DEVICE 中 */
                String sensorNames = ThirdDeviceSensorConstants.PIPE_DEVICE.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(resp.getDeviceName());
                addDrainDevice.setDeviceSerial(resp.getDeviceNo());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(resp.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                //设置设备类型为雨水管控类型
                addDrainDevice.setDeviceType(DeviceTypeEnum.PIPE.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addRainDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> TVOC设备 -> 异常", e);
        }
        return null;
    }




    /**
     * 同步污水零直排-雨水管控-测试数据接口  - 更新传感器数据
     * 用来更新mysql中传感器value的值，与Influxdb中的实时传感器数据
     */
    public void syncRainDeviceSensor() {
        DtuipListResp<DtuipDeviceResp> resp = dtuipApiManager.api_getDeviceSensorDataList();
        if (resp == null || resp.getDataList() == null) {
            return;
        }
        //获取到设备与传感器数据
        resp.getDataList().forEach(item -> syncRainDeviceSensorData(item));
    }


    /**
     * 同步传感器数据
     */
    private void syncRainDeviceSensorData(DtuipDeviceResp resp) {
        //解析数据
        SensorReportDataDto dto = DtuipDeviceResp.convertToSensorReportDataDto(resp);
        this.deviceDataReport(dto);
    }


    /**
     * 埭溪雨水阀门控制-设备开关下行控制
     */
    public Boolean daixiSwitcherController(DtuipSwitcherControllerReq bo) {
        //判断缓存中是否存在
        Object valveSwitch = RedisUtils.getCacheObject(DaixiCacheConstant.DAIXI_VALVE_SWITCH + bo.getSensorId());
        if(Objects.isNull(valveSwitch)){
            DtuipSwitcherResp switcherResp = dtuipApiManager.api_switcherController(bo);
            //判断设备开关下行控制 是否请求成功，
            if(switcherResp.getFlag().equals("00")){
                // 成功，则设置redis
                //设置阀门操作为2，前端显示为操作中
                RedisUtils.setCacheObject(DaixiCacheConstant.DAIXI_VALVE_SWITCH+bo.getSensorId(), 2);
                RedisUtils.setCacheObject(DaixiCacheConstant.DAIXI_VALVE_STATUS+bo.getSensorId(), 2);
                boolean flag1 = RedisUtils.expire(DaixiCacheConstant.DAIXI_VALVE_SWITCH+bo.getSensorId(), DaixiCacheConstant.REFRESH_EXPIRES_IN, TimeUnit.SECONDS);
                boolean flag2 = RedisUtils.expire(DaixiCacheConstant.DAIXI_VALVE_STATUS+bo.getSensorId(), DaixiCacheConstant.REFRESH_EXPIRES_IN, TimeUnit.SECONDS);
                if(flag1 && flag2){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 雨水阀门控制-设备开关下行控制
     */
    public Boolean valveSwitcherController(ValveSwitcherControllerReq bo) {
        //判断缓存中是否存在
        Object valveSwitch = RedisUtils.getCacheObject(ValveCacheConstant.VALVE_SWITCH + bo.getSensorId());
        if(Objects.isNull(valveSwitch)){
            DrainDevice drainDevice = drainDeviceMapper.selectOne(Wrappers.<DrainDevice>query().lambda()
                .eq(bo.getDeviceNo() != null, DrainDevice::getDeviceSerial, bo.getDeviceNo()));
            DrainSensor valveStateOpen = drainSensorMapper.selectOne(Wrappers.<DrainSensor>query().lambda()
                .eq(drainDevice.getId() != null, DrainSensor::getDeviceId, drainDevice.getId())
                .eq(DrainSensor::getSensorCode, "valve_state_open"));
            DrainSensor valveStateClosed = drainSensorMapper.selectOne(Wrappers.<DrainSensor>query().lambda()
                .eq(drainDevice.getId() != null, DrainSensor::getDeviceId, drainDevice.getId())
                .eq(DrainSensor::getSensorCode, "valve_state_closed"));
            ValveSwitcherResp switcherResp = valveApiManager.api_switcherController(bo);
            //判断设备开关下行控制 是否请求成功，
            if(switcherResp.getFlag().equals("00")){
                // 成功，则设置redis
                //设置阀门操作为2，前端显示为操作中
                RedisUtils.setCacheObject(ValveCacheConstant.VALVE_SWITCH+bo.getSensorId(), 2);
                RedisUtils.setCacheObject(ValveCacheConstant.VALVE_STATUS+valveStateOpen.getId(), 2);
                RedisUtils.setCacheObject(ValveCacheConstant.VALVE_STATUS+valveStateClosed.getId(), 2);
                boolean flag1 = RedisUtils.expire(ValveCacheConstant.VALVE_SWITCH+bo.getSensorId(), ValveCacheConstant.REFRESH_EXPIRES_IN, TimeUnit.SECONDS);
                boolean flag2 = RedisUtils.expire(ValveCacheConstant.VALVE_STATUS+valveStateOpen.getId(), ValveCacheConstant.REFRESH_EXPIRES_IN, TimeUnit.SECONDS);
                boolean flag3 = RedisUtils.expire(ValveCacheConstant.VALVE_STATUS+valveStateClosed.getId(), ValveCacheConstant.REFRESH_EXPIRES_IN, TimeUnit.SECONDS);
                if(flag1 && flag2 && flag3){
                    return true;
                }
            }
        }
        return false;
    }
//====================================雨水管控===================================================


//
//
//    /**
//     * 同步河长设备数据
//     */
//    public void syncRiverLengthDevice() {
//        GmhjBaseResp<GmhjQueryBaseFacilityListResp> gmhjBaseResp
//            = gmhjApiManager.sendApi_queryBaseFacilityList();
//        if (gmhjBaseResp == null || gmhjBaseResp.getData() == null) {
//            return;
//        }
//        gmhjBaseResp.getData().getItems().forEach(item -> {
//            //更新设备信息
//            syncGwhjRiverLengthDevice(item);
//        });
//    }
//
//    /**
//     * 同步井下设备数据
//     */
//    public void syncWellDevice() {
//        GmhjBaseResp<GmhjQueryYzWellFacilityListResp> gmhjBaseResp
//            = gmhjApiManager.sendApi_queryYzWellFacilityList();
//        if (gmhjBaseResp == null || gmhjBaseResp.getData() == null) {
//            return;
//        }
//        gmhjBaseResp.getData().getItems().forEach(item -> {
//            //更新设备信息
//            syncGwhjDownholeDevice(item);
//        });
//    }

    /**
     * 同步管迈河长设备
     */
    private DrainDevice syncGwhjRiverLengthDevice(GmhjQueryBaseFacilityResp gmhjDevice) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            double[] gpsList = handleGps(gmhjDevice.getGps());
            if (gpsList != null) {
                lat = BigDecimal.valueOf(gpsList[0]);
                lon = BigDecimal.valueOf(gpsList[1]);
            }
            //更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, gmhjDevice.getId())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                editDrainDevice.setDeviceName(gmhjDevice.getName());
                editDrainDevice.setCameraSerial(gmhjDevice.getCamera());
                editDrainDevice.setDeviceStatus("1".equals(gmhjDevice.getOnline()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                editDrainDevice.setActiveTime(DateUtils.dateTimeForT(gmhjDevice.getActiveDt()));
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                String sensorNames = ThirdDeviceSensorConstants.GWHJ_RIVER_LENGTH_DEVICE.stream()
                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
                    .collect(Collectors.joining(","));
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(gmhjDevice.getName());
                addDrainDevice.setDeviceSerial(gmhjDevice.getId());
                addDrainDevice.setCameraSerial(gmhjDevice.getCamera());
                addDrainDevice.setDeviceType(DeviceTypeEnum.PUMP_STATION.getCode());
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                addDrainDevice.setDeviceStatus("1".equals(gmhjDevice.getOnline()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                addDrainDevice.setActiveTime(DateUtils.dateTimeForT(gmhjDevice.getActiveDt()));
                addDrainDevice.setSensorNames(sensorNames);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addGwhjRiverLengthDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> 管迈河长设备 -> 异常", e);
        }
        return null;
    }

    /**
     * 同步管迈井下设备
     */
    private DrainDevice syncGwhjDownholeDevice(GmhjQueryYzWellFacilityResp gmhjDevice) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            double[] gpsList = handleGps(gmhjDevice.getGps());
            if (gpsList != null) {
                lat = BigDecimal.valueOf(gpsList[0]);
                lon = BigDecimal.valueOf(gpsList[1]);
            }
            //更新设备数据
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, gmhjDevice.getId())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                editDrainDevice.setDeviceName(gmhjDevice.getName());
                editDrainDevice.setDeviceStatus("1".equals(gmhjDevice.getOnline()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                editDrainDevice.setActiveTime(DateUtils.dateTimeForT(gmhjDevice.getActiveDt()));
                drainDeviceMapper.updateById(editDrainDevice);
            } else {
                //获取传感器名称
                String sensorNames = null;
                GwhjDownholeDeviceTypeEnum gwhjDownholeDeviceTypeEnum
                    = GwhjDownholeDeviceTypeEnum.getByType(Integer.valueOf(gmhjDevice.getType()));
                if (gwhjDownholeDeviceTypeEnum != null) {
                    sensorNames = gwhjDownholeDeviceTypeEnum.getSensorUnitEnumList().stream()
                        .map(sensorUnitEnum -> sensorUnitEnum.getName())
                        .collect(Collectors.joining(","));
                }
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(gmhjDevice.getName());
                addDrainDevice.setDeviceSerial(gmhjDevice.getId());
                addDrainDevice.setDeviceStatus("1".equals(gmhjDevice.getOnline()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                addDrainDevice.setDeviceType(DeviceTypeEnum.getCodeByGmType(gmhjDevice.getType()));
                addDrainDevice.setActiveTime(DateUtils.dateTimeForT(gmhjDevice.getActiveDt()));
                addDrainDevice.setSensorNames(sensorNames);
                addDrainDevice.setLon(lon);
                addDrainDevice.setLat(lat);
                if (lon != null && lat != null) {
                    addDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                drainDeviceMapper.insert(addDrainDevice);
                drainDevice = addDrainDevice;

                //新增传感器
                sensorManager.addGwhjDownholeDeviceSensor(drainDevice, Integer.valueOf(gmhjDevice.getType()));
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> 管迈井下设备 -> 异常", e);
        }
        return null;
    }

    /**
     * 同步生态环境厅-废水设备
     */
    public DrainDevice syncSjmhWasteWaterDevice(String pkbh, String pkmc) {
        try {
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, pkbh)
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                return drainDevice;
            }
            String sensorNames = ThirdDeviceSensorConstants.SJMH_WASTEWATER_DEVICE.stream()
                .map(sensorUnitEnum -> sensorUnitEnum.getName())
                .collect(Collectors.joining(","));
            DrainDevice addDrainDevice = new DrainDevice();
            addDrainDevice.setDeviceSerial(pkbh);
            addDrainDevice.setDeviceType(DeviceTypeEnum.WASTEWATER_STANDARD_OUTLET.getCode());
            addDrainDevice.setDeviceName(pkmc);
            addDrainDevice.setDeviceStatus(DeviceStatusEnum.NORMAL.getCode());
            addDrainDevice.setActiveTime(DateUtils.getNowDate());
            addDrainDevice.setSensorNames(sensorNames);
            addDrainDevice.setLocationName("无");
            drainDeviceMapper.insert(addDrainDevice);
            drainDevice = addDrainDevice;

            //新增传感器
            sensorManager.addSjmhWasteWaterDeviceSensor(drainDevice);
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> 生态环境厅-废水设备 -> 异常", e);
        }
        return null;
    }

    /**
     * 处理经纬度数据
     *
     * @param gps
     * @return
     */
    private double[] handleGps(String gps) {
        try {
            if (StringUtils.isBlank(gps)) {
                return null;
            }
            //解析数据
            Double lon = null;
            Double lat = null;
            List<String> gpsList = Stream.of(gps.split(",")).collect(Collectors.toList());
            lon = Double.valueOf(gpsList.get(0));
            lat = Double.valueOf(gpsList.get(1));
            //高德坐标转为天地图坐标
            double[] wgsGpsList = GPSUtil.gcj02_To_Gps84(lat, lon);
            if (wgsGpsList != null && wgsGpsList.length > 1) {
                lat = wgsGpsList[0];
                lon = wgsGpsList[1];
            }
            return new double[] { lat, lon };
        } catch (Exception e) {
            log.error("处理经纬度数据异常", e);
        }
        return null;
    }

    /**
     * 管迈设备开关电磁阀门
     */
    public Boolean guhjDeviceSwitchEmValve(DeviceSwitchEmValveBo bo) {
        GmhjSetValveStatusReq req = new GmhjSetValveStatusReq();
        req.setId(bo.getDeviceSerial());
        if (DeviceValveStatusEnum.CLOSE.getCode().equals(Integer.valueOf(bo.getStatus()))) {
            req.setStatus("16");
        } else {
            req.setStatus("8");
        }
        GmhjBaseResp gmhjBaseResp = gmhjApiManager.sendApi_setValveStatus(req);
        return gmhjBaseResp.getSuccess();
    }

    /**
     * 获取管迈设备视频
     */
    public DeviceVideoVo guhjDeviceVideo(Long id) {
        DrainDevice drainDevice = drainDeviceMapper.selectById(id);
        if (drainDevice == null) {
            return null;
        }
        GmhjGetViodeAddressReq req = new GmhjGetViodeAddressReq();
        req.setCamera(drainDevice.getCameraSerial());
        GmhjBaseResp<GmhjGetViodeAddressResp> gmhjBaseResp = gmhjApiManager.sendApi_getViodeAddress(req);
        if (gmhjBaseResp == null) {
            throw new ServiceException("管迈接口无返回");
        }
        if (!gmhjBaseResp.getSuccess() || gmhjBaseResp.getData() == null) {
            throw new ServiceException(gmhjBaseResp.getMsg());
        }
        DeviceVideoVo vo = new DeviceVideoVo();
        vo.setDeviceId(drainDevice.getId());
        vo.setDeviceSerial(drainDevice.getDeviceSerial());
        vo.setAccessToken(gmhjBaseResp.getData().getAccessToken());
        vo.setUrl(gmhjBaseResp.getData().getUrl());
        return vo;
    }

    /**
     * 设备数据上报
     */
    public void deviceDataReport(SensorReportDataDto dto) {
        //获取设备信息
        DrainDevice drainDevice = drainDeviceMapper.selectOne(
            Wrappers.<DrainDevice>query().lambda()
                .eq(DrainDevice::getDeviceSerial, dto.getDeviceSerial())
                .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
        );
        if (drainDevice == null) {
            return;
        }
        //传感器数值重复判断
//        if (!sensorManager.dataRepeatJudgment(drainDevice,dto)) {
            //储存传感器数据
            sensorManager.insertSensorHistoryData(drainDevice, dto);
//        }
        //将数据存储到influxdb的后，对存储数据进行预警处理
        //报警处理
        //判断给设备是否开启预警
        if (drainDevice.getEarlyWarning().equals(1)){
            //预警开关为1时，开启预警
//            deviceAlarmManager.deviceSensorDataAlarm(drainDevice, dto);
            alarmManager.deviceAlarm(drainDevice, dto);
        }
    }

    public DrainDeviceVo convertToDrainDeviceVo(DrainDevice data) {
        DrainDeviceVo vo = BeanCopyUtils.copy(data, DrainDeviceVo.class);
        return convertToDrainDeviceVo(vo);
    }

    //根据传感器数据获取水质类型、水质状态
    public Map<String,Integer> waterCategoryStatus(List<DrainSensorVo> sensorVoList){
        //水质类别
        Integer waterClassification = 1;
        //水质状态
        Integer waterStatus = 0;
        Map<String, Integer> map = new HashMap<>();
        //可以通过遍历 sensorVoList 拿到该设备下的所有传感器类型名
        for (DrainSensorVo drainSensor:
            sensorVoList) {
            //记录值
            //水质类别 用于做判断变量
            Integer standard = -1;
            //获取传感器类型，根据传感器类型，查找对应标准库中的值，进行比对
            QueryWrapper<AvgWaterQualityStandards> queryWrapper = new QueryWrapper<>();
            if (drainSensor.getSensorCode().equals("coduv")){
                System.out.println(drainSensor.getSensorCode()+"==============");
            }
            queryWrapper.eq("type", drainSensor.getSensorCode());
            AvgWaterQualityStandards avgWaterQualityStandards = avgWaterQualityStandardsMapper.selectOne(queryWrapper);
            if(avgWaterQualityStandards != null && drainSensor.getSensorLatestValue() != null){
                //判断该标准的比较类型
                switch (avgWaterQualityStandards.getCompareTypes()) {
                    case ">=":
                        if(drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryOne()) >= 0){
                            //说明满足1类标准
                            standard = 1;
                        }else if (drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryOne()) < 0
                            && drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryTwo()) >= 0){
                            //说明满足2类标准
                            standard = 2;
                        }else if (drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryTwo()) < 0
                            && drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryThree()) >= 0){
                            //说明满足3类标准
                            standard = 3;
                        }else if (drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryThree()) < 0
                            && drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryFour()) >= 0){
                            //说明满足4类标准
                            standard = 4;
                        }else if (drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryFour()) < 0
                            && drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryFive()) >= 0){
                            //说明满足5类标准
                            standard = 5;
                        }else {
                            standard = 6; // 说明没有达标
                        }
                        break;
                    case "<=":
                        if(drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryOne()) <= 0){
                            //说明满足1类标准
                            standard = 1;
                        }else if (drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryOne()) > 0
                            && drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryTwo()) <= 0){
                            //说明满足2类标准
                            standard = 2;
                        }else if (drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryTwo()) > 0
                            && drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryThree()) <= 0){
                            //说明满足3类标准
                            standard = 3;
                        }else if (drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryThree()) > 0
                            && drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryFour()) <= 0){
                            //说明满足4类标准
                            standard = 4;
                        }else if (drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryFour()) > 0
                            && drainSensor.getSensorLatestValue().compareTo(avgWaterQualityStandards.getCategoryFive()) <= 0){
                            //说明满足5类标准
                            standard = 5;
                        }else {
                            standard = 6; // 说明没有达标
                        }
                        break;
                    default:
                        log.info("[{}]标准的比较类型未被定义",avgWaterQualityStandards.getCompareTypes());
                }
                //记录变量值
                if (standard >= waterClassification){
                    waterClassification = standard;
                }
            }
        }
        //此时 waterClassification 的值就是对应的是该设备传感器中最差的水质等级
        if(!sensorVoList.isEmpty() && StringUtils.isNotEmpty(sensorVoList.get(0).getDeviceId())){
            QueryWrapper<DrainDevice> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("id",sensorVoList.get(0).getDeviceId());
            DrainDevice drainDevice = drainDeviceMapper.selectOne(queryWrapper);
            if (drainDevice != null){
                if(waterClassification <= drainDevice.getTargetWaterQuality()){
                    waterStatus = 1;//水质状态达标
                }else {
                    waterStatus = 0;
                }
            }
        }

        map.put("waterClassification",waterClassification);
        map.put("waterStatus",waterStatus);
        return map;
    }

    public DrainDeviceVo mobileConvertToDrainDeviceVo(DrainDeviceVo vo) {
        //查询传感器列表,对应为一个设备下的所有传感器列表
        List<DrainSensorVo> sensorVoList = drainSensorMapper.selectVoList(
            Wrappers.<DrainSensor>query().lambda()
                .eq(DrainSensor::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainSensor::getDeviceId, vo.getId()),
            DrainSensorVo.class
        );
        //设置设备水质类型与水质状态
        Map<String, Integer> integerMap = waterCategoryStatus(sensorVoList);
        Integer waterClassification = integerMap.get("waterClassification");
        Integer waterStatus = integerMap.get("waterStatus");
        if (waterClassification != null && waterStatus != null){
            vo.setWaterCategory(waterClassification);
            vo.setWaterStatus(waterStatus);
        }
        //查询关联列表
        List<DrainDeviceRelationVo> deviceRelationVoList = drainDeviceRelationMapper.selectVoList(
            Wrappers.<DrainDeviceRelation>query().lambda()
                .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainDeviceRelation::getDeviceId, vo.getId()),
            DrainDeviceRelationVo.class
        );
        vo.setSensorVoList(sensorVoList);
        vo.setDeviceRelationVoList(deviceRelationVoList);
        return vo;
    }

    /**
     * 降雨量分页数据处理
     * @param vo
     * @return
     */
    public DrainDeviceVo convertToRainfall(DrainDeviceVo vo) {

        //查询传感器列表,对应为一个设备下的所有传感器列表
        List<DrainSensorVo> sensorVoList = drainSensorMapper.selectVoList(
            Wrappers.<DrainSensor>query().lambda()
                .eq(DrainSensor::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainSensor::getDeviceId, vo.getId())
                .eq(DrainSensor::getSensorCode,SensorUnitEnum.PARK_RAINFALL.getCode()),
            DrainSensorVo.class
        );

        //查询关联列表
        List<DrainDeviceRelationVo> deviceRelationVoList = drainDeviceRelationMapper.selectVoList(
            Wrappers.<DrainDeviceRelation>query().lambda()
                .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainDeviceRelation::getDeviceId, vo.getId()),
            DrainDeviceRelationVo.class
        );

        vo.setSensorVoList(sensorVoList);
        vo.setDeviceRelationVoList(deviceRelationVoList);
        return vo;
    }

    public DrainDeviceVo convertToDrainDeviceVo(DrainDeviceVo vo) {

        //查询传感器列表,对应为一个设备下的所有传感器列表
        List<DrainSensorVo> sensorVoList = drainSensorMapper.selectVoList(
            Wrappers.<DrainSensor>query().lambda()
                .eq(DrainSensor::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainSensor::getDeviceId, vo.getId())
                .ne(DrainSensor::getSensorCode,SensorUnitEnum.PARK_RAINFALL.getCode())
                .ne(DrainSensor::getSensorCode,SensorUnitEnum.VALVE_STATE_OPEN.getCode())
                .ne(DrainSensor::getSensorCode,SensorUnitEnum.VALVE_STATE_CLOSED.getCode())
                .ne(DrainSensor::getSensorCode,SensorUnitEnum.VALVE_SWITCH_OPEN.getCode())
                .ne(DrainSensor::getSensorCode,SensorUnitEnum.VALVE_SWITCH_CLOSED.getCode()),
            DrainSensorVo.class
        );
//        //阀门开关数据
//        List<DrainValve> drainValves = drainValveMapper.selectList(Wrappers.<DrainValve>query().lambda()
//            .eq(DrainValve::getDelFlag, DelFlagEnum.OK.getCode())
//            .eq(DrainValve::getDeviceId, vo.getId())
//            .orderByDesc(DrainValve::getCreateTime));
//        if(!drainValves.isEmpty() && drainValves.size() >=2){
//            drainValves.subList(0, 1);
//        }
        if(vo.getDeviceType().equals(DeviceTypeEnum.HaiNing_Valve.getCode())){
            //获取该设备阀门状态
            DrainSensor valveStateOpen = drainSensorMapper.selectOne(Wrappers.<DrainSensor>query().lambda()
                .eq(DrainSensor::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainSensor::getSensorCode, "valve_state_open")
                .eq(DrainSensor::getDeviceId, vo.getId()));
            DrainSensor valveStateClosed = drainSensorMapper.selectOne(Wrappers.<DrainSensor>query().lambda()
                .eq(DrainSensor::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainSensor::getSensorCode, "valve_state_closed")
                .eq(DrainSensor::getDeviceId, vo.getId()));
            //获取阀门操作
            DrainSensor valveSwitchOpen = drainSensorMapper.selectOne(Wrappers.<DrainSensor>query().lambda()
                .eq(DrainSensor::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainSensor::getSensorCode, "valve_switch_open")
                .eq(DrainSensor::getDeviceId, vo.getId()));
            DrainSensor valveSwitchClosed = drainSensorMapper.selectOne(Wrappers.<DrainSensor>query().lambda()
                .eq(DrainSensor::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainSensor::getSensorCode, "valve_switch_closed")
                .eq(DrainSensor::getDeviceId, vo.getId()));
            DrainSensorVo valveSwitchOpenVo = BeanCopyUtils.copy(valveSwitchOpen, DrainSensorVo.class);
            DrainSensorVo valveSwitchClosedVo = BeanCopyUtils.copy(valveSwitchClosed, DrainSensorVo.class);
            valveSwitchOpenVo.setSensorCode("valveSwitchOpen");
            valveSwitchClosedVo.setSensorCode("valveSwitchClosed");
            DrainSensorVo valveState = valveStatusJudgment(valveStateOpen, valveStateClosed);
//        ArrayList<DrainValve> drainValves = new ArrayList<>();
//        drainValves.forEach((valve) -> {
//            DrainSensorVo sensorVo = new DrainSensorVo();
//            //判断缓存中是否存在
//            sensorVo.setId(valve.getId());
//            sensorVo.setDeviceId(valve.getDeviceId());
//            sensorVo.setDeviceName(valve.getDeviceName());
//            sensorVo.setSensorId(valve.getSensorId());
//            sensorVo.setSensorName(valve.getValveName());
//            sensorVo.setSensorCode(valve.getValveCode());
//            sensorVo.setSensorLatestValue(BigDecimal.valueOf(Double.parseDouble(valve.getSwitcher())));
//            sensorVoList.add(sensorVo);
//        });
            sensorVoList.add(valveState);
            sensorVoList.add(valveSwitchOpenVo);
            sensorVoList.add(valveSwitchClosedVo);
        }
        //设置设备水质类型与水质状态
        Map<String, Integer> integerMap = waterCategoryStatus(sensorVoList);
        Integer waterClassification = integerMap.get("waterClassification");
        Integer waterStatus = integerMap.get("waterStatus");
        if (waterClassification != null && waterStatus != null){
            vo.setWaterCategory(waterClassification);
            vo.setWaterStatus(waterStatus);
        }

        //查询关联列表
        List<DrainDeviceRelationVo> deviceRelationVoList = drainDeviceRelationMapper.selectVoList(
            Wrappers.<DrainDeviceRelation>query().lambda()
                .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainDeviceRelation::getDeviceId, vo.getId()),
            DrainDeviceRelationVo.class
        );

        //入河排口监控图片信息
        if (DeviceTypeEnum.RIVER_DRAIN.getCode().equals(vo.getDeviceType())) {
            SysOss picture = sysOssMapper.selectOne(Wrappers.<SysOss>query().lambda()
                .le(SysOss::getCreateTime, vo.getDataReportTime())
                .likeRight(SysOss::getOriginalName,vo.getDeviceSerial()).last("limit 1")
                .orderByDesc(SysOss::getCreateTime));
            if(picture!=null && picture.getUrl()!=null){
                vo.setPicture(picture.getUrl());
            }
        }

        //雨排口设备更新阀门信息
        if (DeviceTypeEnum.DRAIN.getCode().equals(vo.getDeviceType())) {
            GmhjGetValveStatusReq gmhjGetValveStatusReq = new GmhjGetValveStatusReq();
            gmhjGetValveStatusReq.setId(vo.getDeviceSerial());
            GmhjBaseResp<GmhjGetValveStatusResp> gmhjBaseResp = gmhjApiManager.sendApi_getValveStatus(
                gmhjGetValveStatusReq);
            if (gmhjBaseResp != null && gmhjBaseResp.getData() != null
                && StringUtils.isNotBlank(gmhjBaseResp.getData().getValveStatus())
                && !Integer.valueOf(gmhjBaseResp.getData().getValveStatus()).equals(vo.getValveStatus())) {
                vo.setValveStatus(Integer.valueOf(gmhjBaseResp.getData().getValveStatus()));

                //更新设备信息
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(vo.getId());
                editDrainDevice.setValveStatus(Integer.valueOf(gmhjBaseResp.getData().getValveStatus()));
                drainDeviceMapper.updateById(editDrainDevice);
            }
        }


        vo.setSensorVoList(sensorVoList);
        vo.setDeviceRelationVoList(deviceRelationVoList);
        return vo;
    }

    //阀门状态逻辑判断
    private DrainSensorVo valveStatusJudgment(DrainSensor valveStateOpen,DrainSensor valveStateClosed){
        DrainDevice drainDevice = drainDeviceMapper.selectById(valveStateOpen.getDeviceId());
        DrainSensorVo valveStatus = new DrainSensorVo();
        if (drainDevice.getDeviceStatus().equals(1)){
            valveStatus.setDeviceId(valveStateOpen.getDeviceId());
            valveStatus.setDeviceName(valveStateOpen.getDeviceName());
            valveStatus.setSensorName("阀门状态");
            valveStatus.setSensorCode("valveStatus");
            valveStatus.setSensorLatestValue(BigDecimal.valueOf(Double.parseDouble("3")));
            return valveStatus;
        }
        if (valveStateOpen != null && valveStateClosed != null){
            if(valveStateOpen.getId() != null && valveStateClosed.getId() != null){
               Object stateOpen = RedisUtils.getCacheObject(ValveCacheConstant.VALVE_SWITCH + valveStateOpen.getId());
               Object stateClosed = RedisUtils.getCacheObject(ValveCacheConstant.VALVE_SWITCH + valveStateClosed.getId());
               if(stateOpen != null && stateClosed != null){ //说明操作过，且在5分钟内
                   if(stateOpen.toString().equals("2") && stateClosed.toString().equals("2")){
                       //valveStatus.setId(valve.getId());
                       valveStatus.setDeviceId(valveStateOpen.getDeviceId());
                       valveStatus.setDeviceName(valveStateOpen.getDeviceName());
                       valveStatus.setSensorName("阀门状态");
                       valveStatus.setSensorCode("valveStatus");
                       valveStatus.setSensorLatestValue(BigDecimal.valueOf(Double.parseDouble("2")));
                       return valveStatus;
                   }
                }else { //说明没操作过
                   if (valveStateOpen.getSensorLatestValue() != null && valveStateClosed.getSensorLatestValue() != null){
                       valveStatus.setDeviceId(valveStateOpen.getDeviceId());
                       valveStatus.setDeviceName(valveStateOpen.getDeviceName());
                       valveStatus.setSensorName("阀门状态");
                       valveStatus.setSensorCode("valveStatus");
                       if (valveStateOpen.getSensorLatestValue().compareTo(BigDecimal.valueOf(1)) == 0 &&
                       valveStateClosed.getSensorLatestValue().compareTo(BigDecimal.valueOf(0)) == 0){
                           valveStatus.setSensorLatestValue(BigDecimal.valueOf(Double.parseDouble("1")));
                       } else if (valveStateOpen.getSensorLatestValue().compareTo(BigDecimal.valueOf(0)) == 0 &&
                           valveStateClosed.getSensorLatestValue().compareTo(BigDecimal.valueOf(1)) == 0) {
                           valveStatus.setSensorLatestValue(BigDecimal.valueOf(Double.parseDouble("0")));
                       } else if (valveStateOpen.getSensorLatestValue().compareTo(BigDecimal.valueOf(0)) == 0 &&
                           valveStateClosed.getSensorLatestValue().compareTo(BigDecimal.valueOf(0)) == 0) {
                           valveStatus.setSensorLatestValue(BigDecimal.valueOf(Double.parseDouble("1")));
                       }
                       return valveStatus;
                   }
               }

            }
        }
//        if(vSwitch != null && vStatus != null){
//            if(vSwitch.getSensorId() != null && vStatus.getSensorId() != null){
//                Object valveSwitch = RedisUtils.getCacheObject(ValveCacheConstant.VALVE_SWITCH + vSwitch.getSensorId());
//                Object valveStatus = RedisUtils.getCacheObject(ValveCacheConstant.VALVE_STATUS + vStatus.getSensorId());
//                if(valveSwitch != null && valveStatus != null){
//                    vSwitch.setSwitcher(valveSwitch.toString());
//                    vStatus.setSwitcher(valveStatus.toString());
//                }
//                drainValves.add(vStatus);
//                drainValves.add(vSwitch);
//            }else {
//                vSwitch.setSwitcher("2");
//                vStatus.setSwitcher("2");
//                drainValves.add(vStatus);
//                drainValves.add(vSwitch);
//            }
//        }
        return null;
    }

    /**
     * 数据转发
     *
     * @param req
     */
    @Async
    public void dataForward(GmhjBizMonitorReportReq req) {
        try {
            String forwardSwitch =
                configService.getConfigValue(SysConfigConstants.DEVICE_GMHJ_DATA_FORWARD_SWITCH);
            if (forwardSwitch == null || !YesNoEnum.YES.getCode().equals(Integer.valueOf(forwardSwitch))) {
                return;
            }
            HttpRequest.post("http://123.60.14.93:8000/third/gmhj/bizMonitorDataReport")
                .header(Header.CONTENT_TYPE, "application/json")
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
        } catch (Exception e) {
            //            log.error("数据转发异常", e);
        }
    }

    /**
     * 数据转发
     *
     * @param req
     */
    @Async
    public void dataForward(GmhjYzWellDataReportReq req) {
        try {
            String forwardSwitch =
                configService.getConfigValue(SysConfigConstants.DEVICE_GMHJ_DATA_FORWARD_SWITCH);
            if (forwardSwitch == null || !YesNoEnum.YES.getCode().equals(Integer.valueOf(forwardSwitch))) {
                return;
            }
            HttpRequest.post("http://123.60.14.93:8000/third/gmhj/wellFacilityDataReport")
                .header(Header.CONTENT_TYPE, "application/json")
                .body(JsonUtils.toJsonString(req))
                .timeout(20000)
                .execute().body();
        } catch (Exception e) {
            //            log.error("数据转发异常", e);
        }
    }

    /**
     * @param
     * return void
     * @author fanxq
     * @date 2024/12/3
     * @description 获取海康设备数据
     */
    public void HikVisionDevice(){
        List<HIKVISIONDeviceResp> resp = hikvisionManager.deviceListData();
        if (resp == null){
            return;
        }
        for(HIKVISIONDeviceResp r : resp){
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, r.getDeviceIndexCode())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                editDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(r.getStatus()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                editDrainDevice.setDeviceName(r.getDeviceName());
                drainDeviceMapper.updateById(editDrainDevice);
            }else{
                DrainDevice addDrainDevice = new DrainDevice();
                addDrainDevice.setDeviceName(r.getDeviceName());
                addDrainDevice.setDeviceSerial(r.getDeviceIndexCode());
                addDrainDevice.setDeviceStatus(YesNoEnum.YES.getCode().equals(r.getStatus()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                addDrainDevice.setDeviceType(DeviceTypeEnum.JiaPu_Video.getCode());
                addDrainDevice.setActiveTime(DateUtils.getNowDate());
                drainDeviceMapper.insert(addDrainDevice);
            }
        }
    }

    /**
     * @param
     * return void
     * @author fanxq
     * @date 2024/12/4
     * @description 获取海康设备通道数据
     */
    public void HikVisionCamera(){
        List<HIKVISIONCameraResp> resp = hikvisionManager.cameraListData();
        if (resp == null){
            return;
        }
        for(HIKVISIONCameraResp r : resp){
            DrainCamera drainCamera = drainCameraMapper.selectOne(
                Wrappers.<DrainCamera>query().lambda()
                    .eq(DrainCamera::getCameraIndexCode, r.getCameraIndexCode())
                    .eq(DrainCamera::getDelFlag, DelFlagEnum.OK.getCode())
            );
            if (drainCamera == null) {
                DrainCamera camera = new DrainCamera(r);
                drainCameraMapper.insert(camera);
            }
        }
    }

    public List<DrainCameraVo> getCameras(String deviceIndexCode){
        List<DrainCameraVo> drainCameraVos = drainCameraMapper.selectVoList(
            Wrappers.<DrainCamera>query().lambda()
                .eq(DrainCamera::getDeviceIndexCode, deviceIndexCode)
                .eq(DrainCamera::getDelFlag, DelFlagEnum.OK.getCode()),
            DrainCameraVo.class);
        return drainCameraVos;
    }

    public List<DrainCameraVo> getPlayBackList(){
        List<DrainCameraVo> playBackList = drainCameraMapper.getPlayBackList(DeviceTypeEnum.JiaPu_PlayBackVideo.getCode());
        return playBackList;
    }
}
