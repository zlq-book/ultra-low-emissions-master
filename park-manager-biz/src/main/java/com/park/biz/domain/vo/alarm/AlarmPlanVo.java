package com.park.biz.domain.vo.alarm;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.park.biz.domain.bo.alarm.AlarmPlanDetailBo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @ClassName AlarmPlanVo
 * @Description 预警计划视图对象
 * @Author fanxq
 * @Date 2023/10/7 11:18
 * @Version 1.0
 */
@Data
@ApiModel("预警计划视图对象")
@ExcelIgnoreUnannotated
public class AlarmPlanVo {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;
    /**
     * 预警计划名称
     */
    @ApiModelProperty(value = "预警计划名称")
    private String planName;
    /**
     * 设备id
     */
    @ApiModelProperty(value = "设备id")
    private Long deviceId;
    /**
     * 设备名称
     */
    @ApiModelProperty(value = "设备名称")
    private String deviceName;
    /**
     * 设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控
     */
    @ApiModelProperty(value = "设备类型")
    private Integer deviceType;
    /**
     * 预警计划详情列表
     */
    @ApiModelProperty(value = "预警计划详情列表")
    private List<AlarmPlanDetailBo> planDetailBoList;
}
