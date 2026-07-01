package com.park.biz.domain.vo.patrol;

import java.math.BigDecimal;
import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * 巡检任务点位视图对象 patrol_task_point
 *
 * @author yz
 * @date 2022-01-15
 */
@Data
@ApiModel("巡检任务点位视图对象")
@ExcelIgnoreUnannotated
public class PatrolTaskPointVo {

	private static final long serialVersionUID = 1L;

    /**
     * id
     */
	@ExcelProperty(value = "id")
	@ApiModelProperty("id")
	private Long id;

    /**
     * 计划id
     */
	@ExcelProperty(value = "计划id")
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
     * 任务id
     */
	@ExcelProperty(value = "任务id")
	@ApiModelProperty("任务id")
	private Long taskId;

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
     * 点位id
     */
	@ExcelProperty(value = "点位id")
	@ApiModelProperty("点位id")
	private Long pointId;

    /**
     * 点位类型
     */
	@ExcelProperty(value = "点位类型")
	@ApiModelProperty("点位类型")
	private Integer pointType;

    /**
     * 点位类型描述
     */
    @ExcelProperty(value = "点位类型描述")
    @ApiModelProperty("点位类型描述")
    private String pointTypeDesc;

    /**
     * 点位编号
     */
    @ExcelProperty(value = "点位编号")
    @ApiModelProperty("点位编号")
    private String pointNo;
    /**
     * 点位名称
     */
    @ExcelProperty(value = "点位名称")
    @ApiModelProperty("点位名称")
    private String pointName;
    /**
     * 点位位置
     */
    @ExcelProperty(value = "点位位置")
    @ApiModelProperty("点位位置")
    private String pointLocation;
    /**
     * 点位经度
     */
    @ExcelProperty(value = "点位经度")
    @ApiModelProperty("点位经度")
    private BigDecimal pointLongitude;
    /**
     * 点位纬度
     */
    @ExcelProperty(value = "点位纬度")
    @ApiModelProperty("点位纬度")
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

    /**
     * 任务开始时间
     */
	@ExcelProperty(value = "任务开始时间")
	@ApiModelProperty("任务开始时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startDate;

    /**
     * 任务结束时间
     */
	@ExcelProperty(value = "任务结束时间")
	@ApiModelProperty("任务结束时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endDate;

    /**
     * 任务类型:1.排班计划,2.临时计划
     */
	@ExcelProperty(value = "任务类型:1.排班计划,2.临时计划")
	@ApiModelProperty("任务类型:1.排班计划,2.临时计划")
	private Integer taskType;

    /**
     * 巡检公司id
     */
	@ExcelProperty(value = "巡检公司id")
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
	@ExcelProperty(value = "负责人员id")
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
	@ExcelProperty(value = "执行人员id(多个已,隔开)")
	@ApiModelProperty("执行人员id(多个已,隔开)")
	private String executorIds;

    /**
     * 执行人员名称
     */
	@ExcelProperty(value = "执行人员名称")
	@ApiModelProperty("执行人员名称")
	private String executorNames;

    /**
     * 巡检任务节点状态:1.未巡检,2.巡检中,3.已巡检,4.已过期,5.超期未完成,6.已停检
     */
    @ExcelProperty(value = "巡检任务节点状态:1.未巡检,2.巡检中,3.已巡检,4.已过期,5.超期未完成,6.已停检")
    @ApiModelProperty("巡检任务节点状态:1.未巡检,2.巡检中,3.已巡检,4.已过期,5.超期未完成,6.已停检")
    private Integer patrolTaskPointStatus;

    /**
     * 实际执行人员id
     */
	@ExcelProperty(value = "实际执行人员id")
	@ApiModelProperty("实际执行人员id")
	private Long realExecutorId;

    /**
     * 实际执行人员名称
     */
	@ExcelProperty(value = "实际执行人员名称")
	@ApiModelProperty("实际执行人员名称")
	private String realExecutorName;

    /**
     * 巡检设施状态:1.正常,2.异常
     */
	@ExcelProperty(value = "巡检设施状态:1.正常,2.异常")
	@ApiModelProperty("巡检设施状态:1.正常,2.异常")
	private Integer patrolStatus;

    /**
     * 巡检描述
     */
	@ExcelProperty(value = "巡检描述")
	@ApiModelProperty("巡检描述")
	private String patrolRemark;

    /**
     * 巡检图片(多个已,隔开)
     */
	@ExcelProperty(value = "巡检图片(多个已,隔开)")
	@ApiModelProperty("巡检图片(多个已,隔开)")
	private String patrolImg;

    /**
     * 巡检时间
     */
	@ExcelProperty(value = "巡检时间")
	@ApiModelProperty("巡检时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date patrolTime;

    /**
     * 巡检频率:1.日检,2.周检,3.月检,4.次检
     */
    @ApiModelProperty("巡检频率:1.日检,2.周检,3.月检,4.次检")
    private Integer patrolRate;


    /**
     * 问题名称
     */
    @ApiModelProperty("问题名称")
    private String alarmName;

    /**
     * 问题位置
     */
    @ApiModelProperty("问题位置")
    private String alarmLocation;

    /**
     * 问题描述
     */
    @ApiModelProperty("问题描述")
    private String alarmContent;

    /**
     * 问题图片
     */
    @ApiModelProperty("问题图片")
    private String alarmImg;

}
