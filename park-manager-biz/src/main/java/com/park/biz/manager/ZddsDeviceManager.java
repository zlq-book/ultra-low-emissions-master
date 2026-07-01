package com.park.biz.manager;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.mapper.DrainDeviceMapper;
import com.park.biz.third.zdds.ZddsApiManager;
import com.park.biz.third.zdds.resp.ZddsBaseResp;
import com.park.biz.third.zdds.resp.ZddsGetDevicesListResp;
import com.park.biz.third.zdds.resp.ZddsGetDevicesResp;
import com.park.common.constant.PointConstants;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.DeviceStatusEnum;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * @Description: 污水零直排 设备数据处理
 * @Author: 王海林
 * @Date: 2023/5/30
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ZddsDeviceManager {

    private final ZddsApiManager zddsApiManager;
    private final DrainDeviceMapper drainDeviceMapper;




    /**
     * 污水零直排智慧河道 同步设备数据
     */
//    public void syncRiverLengthDevice() {
//        ZddsBaseResp<ZddsGetDevicesListResp> listRespZddsBaseResp
//            = zddsApiManager.sendApi_getDevices();
//
//        if (listRespZddsBaseResp == null || listRespZddsBaseResp.getDataList() == null) {
//            return;
//        }
//        listRespZddsBaseResp.getDataList().getDataList().forEach(item ->{
//            //更新设备信息
//            syncGwhjRiverLengthDevice(item);
//        });
//    }




    /**
     * 同步污水零直排智慧河道设备
     */
    private DrainDevice syncGwhjRiverLengthDevice(ZddsGetDevicesResp zddsDevice) {
        try {
            //解析数据
            BigDecimal lat = null;
            BigDecimal lon = null;
            if (zddsDevice.getLng() != null && zddsDevice.getLat() != null) {
                lat = BigDecimal.valueOf(Long.parseLong(zddsDevice.getLat()));
                lon = BigDecimal.valueOf(Long.parseLong(zddsDevice.getLng()));
            }
            //更新设备数据,根据设备编号与逻辑删除查询出唯一的设备
            DrainDevice drainDevice = drainDeviceMapper.selectOne(
                Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceSerial, zddsDevice.getDeviceNo())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            );
            //如果设备不为null，则说明我们的数据库表中已有该数值，我们只需要对其修改就行
            if (drainDevice != null) {
                DrainDevice editDrainDevice = new DrainDevice();
                editDrainDevice.setId(drainDevice.getId());
                if (drainDevice.getLon() == null) {
                    editDrainDevice.setLon(lon);
                }
                if (drainDevice.getLat() == null) {
                    editDrainDevice.setLat(lat);
                }
                //设置LocationName
                if (StringUtils.isBlank(drainDevice.getLocationName()) && lon != null && lat != null) {
                    editDrainDevice.setLocationName(
                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
                }
                editDrainDevice.setDeviceName(zddsDevice.getDeviceName());
                //设置设备在线状态 1：在线 否则离线
                editDrainDevice.setDeviceStatus("1".equals(zddsDevice.getIsLine()) ?
                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
                drainDeviceMapper.updateById(editDrainDevice);
//            } else {
//                String sensorNames = ThirdDeviceSensorConstants.GWHJ_RIVER_LENGTH_DEVICE.stream()
//                    .map(sensorUnitEnum -> sensorUnitEnum.getName())
//                    .collect(Collectors.joining(","));
//                DrainDevice addDrainDevice = new DrainDevice();
//                addDrainDevice.setDeviceName(gmhjDevice.getName());
//                addDrainDevice.setDeviceSerial(gmhjDevice.getId());
//                addDrainDevice.setCameraSerial(gmhjDevice.getCamera());
//                addDrainDevice.setDeviceType(DeviceTypeEnum.PUMP_STATION.getCode());
//                addDrainDevice.setLon(lon);
//                addDrainDevice.setLat(lat);
//                addDrainDevice.setDeviceStatus("1".equals(gmhjDevice.getOnline()) ?
//                    DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.OFFLINE.getCode());
//                addDrainDevice.setActiveTime(DateUtils.dateTimeForT(gmhjDevice.getActiveDt()));
//                addDrainDevice.setSensorNames(sensorNames);
//                if (lon != null && lat != null) {
//                    addDrainDevice.setLocationName(
//                        StrUtil.format(PointConstants.LAT_LON_LOCATION_TEMPLATE, lon, lat));
//                }
//                drainDeviceMapper.insert(addDrainDevice);
//                drainDevice = addDrainDevice;
//
//                //新增传感器
//                sensorManager.addGwhjRiverLengthDeviceSensor(drainDevice);
            }
            return drainDevice;
        } catch (Exception e) {
            log.error("同步设备数据 -> 管迈河长设备 -> 异常", e);
        }
        return null;
    }

}
