package com.park.biz.domain.vo.patrol;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import com.park.common.core.domain.BaseVo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;


/**
 * 巡检任务管理视图对象 patrol_task
 *
 * @author yz
 * @date 2022-01-15
 */
@Data
@ApiModel("巡检任务管理视图对象")
@ExcelIgnoreUnannotated
public class PatrolTaskVo extends BaseVo {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;

    /**
     * 计划id
     */
    @ApiModelProperty("计划id")
    private Long planId;

    /**
     * 计划名称
     */
    @ExcelProperty(value = "计划名称")
    @ApiModelProperty("计划名称")
    private String planName;

    /**
     * 计划编号
     */
    @ExcelProperty(value = "计划编号")
    @ApiModelProperty("计划编号")
    private String planNo;

    /**
     * 任务名称
     */
    @ExcelProperty(value = "任务名称")
    @ApiModelProperty("任务名称")
    private String taskName;

    /**
     * 任务编号
     */
    @ExcelProperty(value = "任务编号")
    @ApiModelProperty("任务编号")
    private String taskNo;

    /**
     * 任务开始时间
     */
    @ExcelProperty(value = "任务开始时间")
    @ApiModelProperty("任务开始时间")
    @DateTimeFormat("yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startDate;

    /**
     * 任务结束时间
     */
    @ExcelProperty(value = "任务结束时间")
    @ApiModelProperty("任务结束时间")
    @DateTimeFormat("yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endDate;

    /**
     * 任务类型:1.排班计划,2.临时计划
     */
    @ApiModelProperty("任务类型:1.排班计划,2.临时计划")
    private Integer taskType;

    /**
     * 巡检公司id
     */
    @ApiModelProperty("巡检公司id")
    private Long companyId;

    /**
     * 巡检公司
     */
    @ExcelProperty(value = "巡检公司")
    @ApiModelProperty("巡检公司")
    private String companyName;

    /**
     * 负责人员id
     */
    @ApiModelProperty("负责人员id")
    private Long principalId;

    /**
     * 负责人员名称
     */
    @ExcelProperty(value = "负责人员名称")
    @ApiModelProperty("负责人员名称")
    private String principalName;

    /**
     * 执行人员id(多个已,隔开)
     */
    @ApiModelProperty("执行人员id(多个已,隔开)")
    private String executorIds;

    /**
     * 执行人员名称
     */
    @ExcelProperty(value = "执行人员名称")
    @ApiModelProperty("执行人员名称")
    private String executorNames;

    /**
     * 任务情况:1.正常,2.异常
     */
//    @ExcelProperty(value = "任务情况:正常,异常", converter = ExcelDictConvert.class)
//    @ExcelDictFormat(dictType = "biz_patrol_center_task_condition")
    @ApiModelProperty("任务情况:1.正常,2.异常")
    private Integer taskCondition;

    /**
     * 任务状态:1.正常,2.暂停
     */
//    @ExcelProperty(value = "任务状态:正常,暂停", converter = ExcelDictConvert.class)
//    @ExcelDictFormat(dictType = "biz_patrol_center_task_status")
    @ApiModelProperty("任务状态:1.正常,2.暂停")
    private Integer taskStatus;

    /**
     * 巡检状态:1.未巡检,2.巡检中,3.已巡检,4.已过期,5.超期未完成,6.已停检
     */
    @ExcelProperty(value = "巡检状态:未巡检,巡检中,已巡检,已过期,超期未完成,已停检", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_patrol_center_patrol_status")
    @ApiModelProperty("巡检状态:1.未巡检,2.巡检中,3.已巡检,4.已过期,5.超期未完成,6.已停检")
    private Integer patrolStatus;

    /**
     * 审核状态:1.未审核,2.通过,3.拒绝
     */
    @ExcelProperty(value = "审核状态:未审核,通过,拒绝", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_patrol_center_verify_status")
    @ApiModelProperty("审核状态:1.未审核,2.通过,3.拒绝")
    private Integer verifyStatus;

    @ApiModelProperty("计划开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date planStartDate;

    @ApiModelProperty("计划结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date planEndDate;

    @ApiModelProperty("任务完成率")
    private Double taskFinishRatio;

    @ApiModelProperty("任务点位列表")
    private List<PatrolTaskPointVo> taskPointList;

    @ApiModelProperty("备注")
    private String remark;
}
