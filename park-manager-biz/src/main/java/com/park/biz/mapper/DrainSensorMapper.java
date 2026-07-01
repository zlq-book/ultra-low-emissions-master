package com.park.biz.mapper;

import com.park.biz.domain.entity.drain.DrainSensor;
import com.park.biz.domain.vo.drain.SensorUnitVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * 智慧排水-传感器-排水设施智慧化感知抽象Mapper接口
 *
 * @author yz
 * @date 2022-01-05
 */
public interface DrainSensorMapper extends BaseMapperPlus<DrainSensor> {

    Long updateLatestValueById(@Param("id") Long id, @Param("sensorLatestValue") BigDecimal sensorLatestValue);

    Long updateLatestValueByDeviceIdAndSensorName(@Param("deviceId") Long deviceId,
        @Param("sensorName") String sensorName,
        @Param("sensorLatestValue") BigDecimal sensorLatestValue);

    Long updateWarnMinValueByDeviceTyoeAndValue(
        @Param("deviceType") Integer deviceType,
        @Param("sensorCode") String sensorCode,
        @Param("oldValue") BigDecimal oldValue,
        @Param("newValue") BigDecimal newValue);

    Long updateWarnMaxValueByDeviceTyoeAndValue(
        @Param("deviceType") Integer deviceType,
        @Param("sensorCode") String sensorCode,
        @Param("oldValue") BigDecimal oldValue,
        @Param("newValue") BigDecimal newValue);

    List<SensorUnitVo> getSensorUnitList(Integer deviceId);
}
