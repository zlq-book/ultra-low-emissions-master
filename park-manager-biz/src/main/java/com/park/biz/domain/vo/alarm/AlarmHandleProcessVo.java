package com.park.biz.domain.vo.alarm;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.park.common.core.domain.BaseVo;
import lombok.Data;


/**
 * 告警信息用户处置过程视图对象 fl_alarm_handle_process
 *
 * @author bigtrack
 * @date 2023-12-13
 */
@Data
@ApiModel("告警信息用户处置过程视图对象")
@ExcelIgnoreUnannotated
public class AlarmHandleProcessVo extends BaseVo {

	private static final long serialVersionUID = 1L;

    /**
     * 站点名称
     */
    @ExcelProperty(value = "站点名称")
    @ApiModelProperty("站点名称")
    private String deviceName;

    /**
     *
     */
	@ExcelProperty(value = "")
	@ApiModelProperty("")
	private Long id;

    /**
     * 处置用户id
     */
	@ExcelProperty(value = "处置用户id")
	@ApiModelProperty("处置用户id")
	private Long userId;

    /**
     * 用户名称
     */
    @ExcelProperty(value = "用户名称")
    @ApiModelProperty("用户名称")
    private String userName;

    /**
     * 告警信息表id
     */
	@ExcelProperty(value = "告警信息表id")
	@ApiModelProperty("告警信息表id")
	private Long alarmId;

    /**
     * 报警因子
     */
    @ExcelProperty(value = "报警因子")
    @ApiModelProperty("报警因子")
    private String sensorName;

    /**
     * 报警数值
     */
    @ExcelProperty(value = "报警数值")
    @ApiModelProperty("报警数值")
    private String alarmData;

    /**
     * 报警照片
     */
    @ExcelProperty(value = "报警照片")
    @ApiModelProperty("报警照片")
    private String alarmPhoto;

    /**
     * 告警名称
     */
    @ExcelProperty(value = "告警名称")
    @ApiModelProperty("告警名称")
    private String alarmName;
    /**
     * 告警内容
     */
    @ExcelProperty(value = "告警内容")
    @ApiModelProperty("告警内容")
    private String alarmContent;
    /**
     * 点位类型
     */
    @ExcelProperty(value = "点位类型")
    @ApiModelProperty("点位类型")
    private Long pointType;
    /**
     * 流程部门id
     */
	@ExcelProperty(value = "流程部门id")
	@ApiModelProperty("流程部门id")
	private Long deptId;
    /**
     * 流程部门名称
     */
    @ExcelProperty(value = "流程部门名称")
    @ApiModelProperty("流程部门名称")
    private String deptName;

    /**
     * 处置过程顺序
     */
    @ExcelProperty(value = "处置过程顺序")
    @ApiModelProperty("处置过程顺序")
    private Long processOrder;

    /**
     * 处置状态1:待处置2:已退回3:已分配（负责人分配给处置人员）4:已提交
     */
	@ExcelProperty(value = "处置状态1:待处置2:已退回3:已分配", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "负=责人分配给处置人员")
	@ApiModelProperty("处置状态1:待处置2:已退回3:已分配（负责人分配给处置人员）4:已提交")
	private Long handleState;

    /**
     * 处置结果
     */
	@ExcelProperty(value = "处置结果")
	@ApiModelProperty("处置结果")
	private String handleResult;

    /**
     * 处置图片多个逗号分割
     */
	@ExcelProperty(value = "处置图片多个逗号分割")
	@ApiModelProperty("处置图片多个逗号分割")
	private String handlePic;

    /**
     * 0:未处置过任务，1：处置过任务
     */
	@ExcelProperty(value = "0:未处置过任务，1：处置过任务")
	@ApiModelProperty("0:未处置过任务，1：处置过任务")
	private Long handled;

    /**
     * 给任务的人id
     */
	@ExcelProperty(value = "给任务的人id")
	@ApiModelProperty("给任务的人id")
	private Long parentId;

    /**
     * 丢给别人处理id
     */
	@ExcelProperty(value = "丢给别人处理id")
	@ApiModelProperty("丢给别人处理id")
	private Long sonId;

    /**
     * 处置时间
     */
	@ExcelProperty(value = "处置时间")
	@ApiModelProperty("处置时间")
	private Date handleTime;


    /**
     * 设备类型
     */
    @ApiModelProperty("设备类型")
    private Integer deviceType;

    /**
     * 问题位置
     */
    @ApiModelProperty("问题位置")
    private String devicePlace;

}
