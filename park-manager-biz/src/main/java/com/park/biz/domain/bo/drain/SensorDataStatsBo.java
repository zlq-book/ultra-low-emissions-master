package com.park.biz.domain.bo.drain;

import java.util.List;

import com.park.common.core.domain.BaseEntity;

import lombok.Data;

/**
 * 智慧排水-传感器-统计查询入参
 */
@Data
public class SensorDataStatsBo extends BaseEntity {

    /**
     * 设备id
     */
    private Long deviceId;

    /**
     * 设备id列表
     */
    private List<Long> deviceIdList;

    /**
     * 传感器编码
     */
    private String sensorCode;
}
