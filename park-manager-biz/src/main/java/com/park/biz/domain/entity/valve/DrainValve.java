package com.park.biz.domain.entity.valve;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 智慧排水-阀门设备-阀门变换历史数据记录表
 *
 * @author whl
 * @date 2023-09-18
 */
@Data
@Accessors(chain = true)
@TableName("drain_valve")
public class DrainValve extends BaseEntity {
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
     * 阀门控制传感器id
     */
    private String sensorId;
    /**
     * 传感器名称
     */
    private String valveName;
    /**
     * 传感器编码
     */
    private String valveCode;
    /**
     * 阀门开关量（阀门状态 0：开 1：关 ）（阀门开关 0：开 1：关）
     */
    private String switcher;
    /**
     * 传感器单位
     */
    private String sensorType;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
