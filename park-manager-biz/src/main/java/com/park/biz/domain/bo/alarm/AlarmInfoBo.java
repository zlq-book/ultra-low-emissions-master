package com.park.biz.domain.bo.alarm;

import cn.hutool.core.date.DateUtil;
import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 告警信息业务对象 alarm_info
 *
 * @author bigtrack
 * @date 2023-12-11
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("告警信息业务对象")
public class AlarmInfoBo extends BaseEntity {

    /**
     *
     */
    @ApiModelProperty(value = "", required = true)
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 预警名称
     */
    @ApiModelProperty(value = "预警名称", required = true)
    private String alarmName;
    /**
     * 设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控
     */
    @ApiModelProperty(value = "设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控", required = true)
    private Integer deviceType;

    /**
     * 设备id
     */
    @ApiModelProperty(value = "设备id", required = true)
    private Long deviceId;

    /**
     * 设备名称
     */
    @ApiModelProperty(value = "设备名称", required = true)
    private String deviceName;

    /**
     * 序列号
     */
    @ApiModelProperty(value = "序列号", required = true)
    private String serialNumber;

    /**
     * 设备位置
     */
    @ApiModelProperty(value = "设备位置", required = true)
    private String devicePlace;

    /**
     * 传感器名称
     */
    @ApiModelProperty(value = "传感器名称", required = true)
    private String sensorName;

    /**
     * 报警数值
     */
    @ApiModelProperty(value = "报警数值", required = true)
    private String alarmData;

    /**
     * 报警单位
     */
    @ApiModelProperty(value = "报警单位", required = true)
    private String unit;

    /**
     * 报警内容
     */
    @ApiModelProperty(value = "报警内容", required = true)
    private String alarmContent;

    /**
     * 设备告警次数
     */
    @ApiModelProperty(value = "设备告警次数", required = true)
    private Long alarmSize;

    /**
     * 确认时间
     */
    @ApiModelProperty(value = "确认时间", required = true)
    private Date affirmTime;

    /**
     * 最后上报时间
     */
    @ApiModelProperty(value = "最后上报时间", required = true)
    private Date lastReportTime;

    /**
     * 流程归档时间
     */
    @ApiModelProperty(value = "流程归档时间", required = true)
    private Date filingTime;

    /**
     * 信息状态
     0:待处置，1：误报，2：处置中：3：已完成
     */
    @ApiModelProperty(value = "信息状态 0:待处置，1：误报，2：处置中：3：已完成 ", required = true)
    private Long state;

    /**
     * 点位类型
     */
    @ApiModelProperty(value = "点位类型", required = true)
    private Integer pointType;

    /**
     * 上报时间
     */
    @ApiModelProperty(value = "上报时间", required = true)
    private Date reportTime;

    /**
     * 点位经度
     */
    @ApiModelProperty(value = "点位经度", required = true)
    private Long deviceLongitude;

    /**
     * 点位纬度
     */
    @ApiModelProperty(value = "点位纬度", required = true)
    private Long deviceLatitude;



    /**
     * 关联巡检任务点位id
     */
    @ApiModelProperty(value = "关联巡检任务点位id", required = true)
    private Long taskPointId;

    /**
     * 企业id
     */
    @ApiModelProperty(value = "企业id", required = true)
    private Long companyId;
    /**
     * 水平衡统计月份
     */
    @ApiModelProperty(value = "水平衡统计月份", required = true)
    private String recordMonth;
}
