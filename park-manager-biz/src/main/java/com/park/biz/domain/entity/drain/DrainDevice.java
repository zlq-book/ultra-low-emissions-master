package com.park.biz.domain.entity.drain;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 智慧排水-雨污管网监控-排水设施智慧化感知抽象对象 drain_device
 *
 * @author yz
 * @date 2022-01-05
 */
@Data
@Accessors(chain = true)
@TableName("drain_device")
public class DrainDevice extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 所属河道
     */
    private String belongRiverCourse;
    /**
     * 目标水质
     */
    private Integer targetWaterQuality;
    /**
     * 设备编号
     */
    private String deviceSerial;
    /**
     * 摄像头编号
     */
    private String cameraSerial;
    /**
     * 设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控
     */
    private Integer deviceType;
    /**
     * 传感器名称(多个以,隔开)
     */
    private String sensorNames;

    /**
     * 关联目标名称(多个以,隔开)
     */
    private String relationName;
    /**
     * 阀门状态:0.关,1.开
     */
    private Integer valveStatus;
    /**
     * 经度
     */
    private BigDecimal lon;
    /**
     * 纬度
     */
    private BigDecimal lat;
    /**
     * 位置名称
     */
    private String locationName;
    /**
     * 设备状态:1.离线,2.正常,3.报警,4.故障
     */
    private Integer deviceStatus;
    /**
     * 数据上报时间
     */
    private Date dataReportTime;
    /**
     * 最后连接时间
     */
    private Date activeTime;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

    /**
     * 预警开关：0关闭 1开启（默认开启为0）
     */
    private Integer earlyWarning;


    /**
     * 设备负责人（关联用户id，默认为1 admin用户）
     */
    private String deviceDirector;

}
