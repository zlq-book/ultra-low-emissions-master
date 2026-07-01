package com.park.biz.domain.dto;

import lombok.Data;

/**
 * 河道水质对象
 *
 * @author park
 * @date 2022-01-04
 */
@Data
public class WaterQualityDto {

    private static final long serialVersionUID = 1L;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 河道
     */
    private String wadi;

    /**
     * 水质类别
     */
    private Integer waterQuality;

}
