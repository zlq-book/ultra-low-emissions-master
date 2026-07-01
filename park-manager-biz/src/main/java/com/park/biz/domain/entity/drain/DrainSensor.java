package com.park.biz.domain.entity.drain;

import java.math.BigDecimal;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 智慧排水-传感器-排水设施智慧化感知抽象对象 drain_sensor
 *
 * @author yz
 * @date 2022-01-05
 */
@Data
@Accessors(chain = true)
@TableName("drain_sensor")
public class DrainSensor extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 设备id
     */
    private Long deviceId;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 传感器名称
     */
    private String sensorName;
    /**
     * 传感器编码
     */
    private String sensorCode;
    /**
     * 传感器最新值
     */
    private BigDecimal sensorLatestValue;
    /**
     * 传感器预警值最小值
     */
    private BigDecimal sensorWarningMinValue;
    /**
     * 传感器预警值最大值
     */
    private BigDecimal sensorWarningMaxValue;
    /**
     * 传感器单位
     */
    private String sensorUnit;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

    /**
     * 预警规则
     */
    private Integer ruleType;


    /**
     * 预警内容
     */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String rule;

    /**
     * 传感器类型 1：模拟类型 2：开关类型
     */
    private String sensorType;

}
