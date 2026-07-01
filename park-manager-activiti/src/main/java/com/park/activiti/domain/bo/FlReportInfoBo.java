package com.park.activiti.domain.bo;

import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 问题上报业务对象 fl_report_info
 *
 * @author wenweijing
 * @date 2022-01-18
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("问题上报业务对象")
public class FlReportInfoBo extends BaseEntity {

    /**
     *
     */
    @ApiModelProperty(value = "", required = true)
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 问题位置
     */
    @ApiModelProperty(value = "问题位置", required = true)
    @NotBlank(message = "问题位置不能为空", groups = { AddGroup.class, EditGroup.class })
    private String problemPlace;

    /**
     * 问题类型
     1:巡检异常
        2:监管上报
     */
    @ApiModelProperty(value = "问题类型 1:巡检异常 2:监管上报", required = true)
    @NotNull(message = "问题类型 1:巡检异常 2:监管上报不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long problemType;

    /**
     * 问题描述
     */
    @ApiModelProperty(value = "问题描述", required = true)
    @NotBlank(message = "问题描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String problemDescribe;

    /**
     * 图片，多张图片逗号分隔
     */
    @ApiModelProperty(value = "图片，多张图片逗号分隔 ", required = true)
    @NotBlank(message = "图片，多张图片逗号分隔 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String image;

    /**
     * 上报用户
     */
    @ApiModelProperty(value = "上报用户", required = true)
    @NotNull(message = "上报用户不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long reportId;

    /**
     * 上报时间
     */
    @ApiModelProperty(value = "上报时间", required = true)
    @NotNull(message = "上报时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date reportTime;

    /**
     * 确认时间
     */
    @ApiModelProperty("确认时间")
    private Date affirmTime;

    /**
     * 流程归档时间
     */
    @ApiModelProperty(value = "流程归档时间", required = true)
    @NotNull(message = "流程归档时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date filingTime;

    /**
     * 信息状态
0:待处置，2：误报，3：处置中：4：已完成
     */
    @ApiModelProperty(value = "信息状态 0:待处置，1：误报，2：处置中：3：已完成 ", required = true)
    @NotNull(message = "信息状态 0:待处置，2：误报，3：处置中：4：已完成 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long state;

    /**
     * 数据来源表
     */
    @ApiModelProperty(value = "数据来源表 ")
    @NotNull(message = "数据来源表", groups = { AddGroup.class, EditGroup.class })
    private Long tableType;

    /**
     * 问题来源
     */
    @ApiModelProperty(value = "问题来源 ")
    @NotNull(message = "问题来源", groups = { AddGroup.class, EditGroup.class })
    private Long problemSource;

    /**
     * 表数据id
     */
    @ApiModelProperty(value = "表数据id ")
    @NotNull(message = "表数据id", groups = { AddGroup.class, EditGroup.class })
    private Long tableId;

    /**
     * 点位编号，展示统计表格字段，
    故障上报次数根据此字段统计
     */
    @ApiModelProperty(value = "点位编号，展示统计表格字段， 故障上报次数根据此字段统计", required = true)
    @NotBlank(message = "点位编号，展示统计表格字段， 故障上报次数根据此字段统计不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pointSerialNumber;

    /**
     * 点位名称，统计点位字段
     */
    @ApiModelProperty(value = "点位名称，统计点位字段", required = true)
    @NotBlank(message = "点位名称，统计点位字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pointName;

    /**
     * 点位位置，展示统计表格字段
     */
    @ApiModelProperty(value = "点位位置，展示统计表格字段", required = true)
    @NotBlank(message = "点位位置，展示统计表格字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pointPlace;

    /**
     * 点位标识，展示统计表格字段
     */
    @ApiModelProperty(value = "点位标识，展示统计表格字段", required = true)
    @NotBlank(message = "点位标识，展示统计表格字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pointMark;

    /**
     * 点位类型
     */
    @ApiModelProperty(value = "点位类型", required = true)
    @NotBlank(message = "点位类型", groups = { AddGroup.class, EditGroup.class })
    private Integer pointType;

    /**
     * 流程id
     */
    @ApiModelProperty(value = "流程id", required = true)
    @NotBlank(message = "流程id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String flowId;

    /**
     * 流程实例id
     */
    @ApiModelProperty(value = "流程实例id", required = true)
    @NotBlank(message = "流程实例id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String flowInstanceId;

    /**
     * 点位经度
     */
    @ApiModelProperty(value = "点位经度")
    private BigDecimal pointLongitude;

    /**
     * 点位纬度
     */
    @ApiModelProperty(value = "点位纬度")
    private BigDecimal pointLatitude;

    /**
     * 点位末端经度
     */
    @ApiModelProperty(value = "点位末端经度")
    private BigDecimal pointLongitudeEnd;

    /**
     * 点位末端纬度
     */
    @ApiModelProperty(value = "点位末端纬度")
    private BigDecimal pointLatitudeEnd;
}
