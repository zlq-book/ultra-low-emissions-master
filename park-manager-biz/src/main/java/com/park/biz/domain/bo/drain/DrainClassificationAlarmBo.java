package com.park.biz.domain.bo.drain;

import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * @ClassName DrainClassificationAlarmBo
 * @Description 智能监控业务实体类
 * @Author fanxq
 * @Date 2024/9/12 17:05
 * @Version 1.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("智能监控业务实体类")
public class DrainClassificationAlarmBo extends BaseEntity {
    /**
     * 主建
     */
    @ApiModelProperty(value = "id")
    private Long id;
    /**
     * 报警信息id
     */
    @ApiModelProperty(value = "报警信息id")
    private Long alarmId;
    /**
     * 问题类型
     */
    @ApiModelProperty(value = "问题类型")
    private Integer deviceType;
    /**
     * id
     */
    @ApiModelProperty(value = "设备id")
    private Long deviceId;
    /**
     * 设备名称
     */
    @ApiModelProperty(value = "设备名称")
    private String deviceName;
    /**
     * 排口id
     */
    @ApiModelProperty(value = "排口id")
    private Long drainId;
    /**
     * 排口名称
     */
    @ApiModelProperty(value = "排口名称")
    private String drainName;
    /**
     * 报警内容
     */
    @ApiModelProperty(value = "报警内容")
    private String alarmContent;
    /**
     * 上报时间
     */
    @ApiModelProperty(value = "上报时间")
    private Date reportTime;
    /**
     * 确认时间
     */
    @ApiModelProperty(value = "确认时间")
    private Date affirmTime;
    /**
     * 是否确认(0否，1是)
     */
    @ApiModelProperty(value = "是否确认(0否，1是)")
    private Integer isConfirm;
    /**
     * 信息状态
     * 1:待处置，2：误报，3：处置中：4：已完成
     */
    @ApiModelProperty(value = "状态 1:待处置，2：误报，3：处置中：4：已完成")
    private Long state;
}
