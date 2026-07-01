package com.park.biz.domain.bo.drain;

import javax.validation.constraints.NotNull;

import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 智慧排水-雨污管网监控-排水设施智慧化感知抽象业务对象 drain_device
 *
 * @author yz
 * @date 2022-01-05
 */

@Data
@ApiModel("智慧设备-列表查询入参")
public class DrainDeviceListBo extends BaseEntity {

    /**
     * 设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控
     */
    @ApiModelProperty(value = "设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控", required = true)
    @NotNull(message = "设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deviceType;

    /**
     * 传感器名称(多个以,隔开)
     */
    @ApiModelProperty(value = "传感器名称(多个以,隔开)")
    private String sensorNames;

    /**
     * 关联目标名称(多个以,隔开)
     */
    @ApiModelProperty(value = "关联目标名称(多个以,隔开)")
    private String relationName;

    /**
     * 设备状态:1.离线,2.正常,3.报警,4.故障
     */
    @ApiModelProperty("设备状态:1.离线,2.正常,3.报警,4.故障")
    private Integer deviceStatus;

}
