package com.park.biz.domain.bo.alarm;

import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 告警信息用户处置过程业务对象 fl_alarm_handle_process
 *
 * @author bigtrack
 * @date 2023-12-13
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("告警信息用户处置过程业务对象")
public class AlarmHandleProcessBo extends BaseEntity {

    /**
     *
     */
    @ApiModelProperty(value = "", required = true)
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 处置用户id
     */
    @ApiModelProperty(value = "处置用户id", required = true)
    @NotNull(message = "处置用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 告警信息表id
     */
    @ApiModelProperty(value = "告警信息表id", required = true)
    @NotNull(message = "告警信息表id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long alarmId;

    /**
     * 告警名称
     */
    @ApiModelProperty(value = "告警名称", required = true)
    @NotNull(message = "告警名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String alarmName;

    /**
     * 流程部门名称
     */
    @ApiModelProperty(value = "流程部门名称", required = true)
    @NotNull(message = "流程部门名称", groups = { AddGroup.class, EditGroup.class })
    private String deptName;
    /**
     * 告警内容
     */
    @ApiModelProperty(value = "告警内容", required = true)
    @NotNull(message = "告警内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String alarmContent;
    /**
     * 点位类型
     */
    @ApiModelProperty(value = "点位类型", required = true)
    @NotNull(message = "点位类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pointType;
    /**
     * 流程部门id
     */
    @ApiModelProperty(value = "流程部门id", required = true)
    @NotNull(message = "流程部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;

    /**
     * 处置过程顺序
     */
    @ApiModelProperty(value = "处置过程顺序", required = true)
    @NotNull(message = "处置过程顺序", groups = { AddGroup.class, EditGroup.class })
    private Long processOrder;

    /**
     * 处置状态1:待处置2:已退回3:已分配（负责人分配给处置人员）4:已提交
     */
    @ApiModelProperty(value = "处置状态1:待处置2:已退回3:已分配（负责人分配给处置人员）4:已提交", required = true)
    @NotNull(message = "处置状态1:待处置2:已退回3:已分配（负责人分配给处置人员）4:已提交不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long handleState;

    /**
     * 处置结果
     */
    @ApiModelProperty(value = "处置结果", required = true)
    @NotBlank(message = "处置结果不能为空", groups = { AddGroup.class, EditGroup.class })
    private String handleResult;

    /**
     * 处置图片多个逗号分割
     */
    @ApiModelProperty(value = "处置图片多个逗号分割", required = true)
    @NotBlank(message = "处置图片多个逗号分割不能为空", groups = { AddGroup.class, EditGroup.class })
    private String handlePic;

    /**
     * 0:未处置过任务，1：处置过任务
     */
    @ApiModelProperty(value = "0:未处置过任务，1：处置过任务", required = true)
    @NotNull(message = "0:未处置过任务，1：处置过任务不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long handled;

    /**
     * 给任务的人id
     */
    @ApiModelProperty(value = "给任务的人id", required = true)
    @NotNull(message = "给任务的人id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long parentId;

    /**
     * 丢给别人处理id
     */
    @ApiModelProperty(value = "丢给别人处理id", required = true)
    @NotNull(message = "丢给别人处理id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sonId;

    /**
     * 处置时间
     */
    @ApiModelProperty(value = "处置时间", required = true)
    @NotNull(message = "处置时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date handleTime;


}
