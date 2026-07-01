package com.park.biz.manager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.biz.domain.bo.drain.SensorDataLatestBo;
import com.park.biz.domain.dto.SensorDataDto;
import com.park.biz.domain.dto.WaterQualityDto;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.mapper.DrainDeviceMapper;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.WaterQualityEnum;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 河道水质服务
 * @Author: park
 * @Date: 2022/02/04
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WaterQualityManager {

    private final DrainDeviceMapper drainDeviceMapper;

    private final InfluxDbManager influxDbManager;

    /**
     * 计算河道水质数据
     *
     * @return
     */
    public List<WaterQualityDto> computeWaterQuality() {

        //获取设备信息
        List<WaterQualityDto> dtoList = Arrays.stream(WaterQualityEnum.values())
            .map(waterQualityEnum -> {
                //获取水质类别
                Integer waterQuality = getWaterQuality(waterQualityEnum.getDeviceSerial());

                WaterQualityDto dto = new WaterQualityDto();
                dto.setDeviceName(waterQualityEnum.getDeviceName());
                dto.setWadi(waterQualityEnum.getWadi());
                dto.setWaterQuality(waterQuality);
                return dto;
            })
            .collect(Collectors.toList());
        return dtoList;
    }

    /**
     * 获取设备水质类别
     */
    private Integer getWaterQuality(String deviceSerial) {
        int waterQuality = 1;
        List<Integer> maxList = new ArrayList<>();

        DrainDevice drainDevice = drainDeviceMapper.selectOne(
            Wrappers.<DrainDevice>query().lambda()
                .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainDevice::getDeviceSerial, deviceSerial)
        );
        if (drainDevice == null) {
            return waterQuality;
        }

        //获取最新数据
        SensorDataLatestBo sensorDataLatestBo = new SensorDataLatestBo();
        sensorDataLatestBo.setDeviceId(drainDevice.getId());
        SensorDataDto latestData = influxDbManager.queryLatestData(sensorDataLatestBo);
        if (latestData == null) {
            return waterQuality;
        }

        //酸碱度
        //        int phWaterQuality;
        //        if (latestData.getPh() < 6 || latestData.getPh() > 9) {
        //            phWaterQuality = 6;
        //        } else {
        //            phWaterQuality = 1;
        //        }
        //        if (phWaterQuality > waterQuality) {
        //            waterQuality = phWaterQuality;
        //        }
//
//        //化学需氧量最大值
//        if (latestData.getCod() != null) {
//            int codWaterQuality;
//            if (latestData.getCod() > 40) {
//                codWaterQuality = 6;
//            } else if (latestData.getCod() > 30 && latestData.getCod() <= 40) {
//                codWaterQuality = 5;
//            } else if (latestData.getCod() > 20 && latestData.getCod() <= 30) {
//                codWaterQuality = 4;
//            } else if (latestData.getCod() > 15 && latestData.getCod() <= 20) {
//                codWaterQuality = 3;
//            } else {
//                codWaterQuality = 1;
//            }
//            if (codWaterQuality > waterQuality) {
//                waterQuality = codWaterQuality;
//            }
//        }
//
//        //氨氮最大值
//        if (latestData.getNh3n() != null) {
//            int nh3nWaterQuality;
//            if (latestData.getNh3n() > 2) {
//                nh3nWaterQuality = 6;
//            } else if (latestData.getNh3n() > 1.5 && latestData.getNh3n() <= 2.0) {
//                nh3nWaterQuality = 5;
//            } else if (latestData.getNh3n() > 1.0 && latestData.getNh3n() <= 1.5) {
//                nh3nWaterQuality = 4;
//            } else if (latestData.getNh3n() > 0.5 && latestData.getNh3n() <= 1.0) {
//                nh3nWaterQuality = 3;
//            } else if (latestData.getNh3n() > 0.15 && latestData.getNh3n() <= 0.5) {
//                nh3nWaterQuality = 2;
//            } else {
//                nh3nWaterQuality = 1;
//            }
//            if (nh3nWaterQuality > waterQuality) {
//                waterQuality = nh3nWaterQuality;
//            }
//        }
//
//        //溶解氧最大值
//        if (latestData.getDio() != null) {
//            int dioWaterQuality;
//            if (latestData.getDio() < 2) {
//                dioWaterQuality = 6;
//            } else if (latestData.getDio() >= 2 && latestData.getDio() < 3) {
//                dioWaterQuality = 5;
//            } else if (latestData.getDio() >= 3 && latestData.getDio() < 5) {
//                dioWaterQuality = 4;
//            } else if (latestData.getDio() >= 5 && latestData.getDio() < 6) {
//                dioWaterQuality = 3;
//            } else if (latestData.getDio() >= 6 && latestData.getDio() < 7.5) {
//                dioWaterQuality = 2;
//            } else {
//                dioWaterQuality = 1;
//            }
//            if (dioWaterQuality > waterQuality) {
//                waterQuality = dioWaterQuality;
//            }
//        }

        return waterQuality;
    }

}
