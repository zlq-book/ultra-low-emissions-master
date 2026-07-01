package com.park.biz.domain.vo.patrol;

import java.util.Date;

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

/**
 * 巡检计划管理视图对象 patrol_plan
 *
 * @author yz
 * @date 2022-01-15
 */
@Data
@ApiModel("巡检计划管理视图对象")
@ExcelIgnoreUnannotated
public class PatrolPlanVo extends BaseVo {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;

    /**
     * 计划编号
     */
    @ExcelProperty(value = "计划编号")
    @ApiModelProperty("计划编号")
    private String planNo;

    /**
     * 计划名称
     */
    @ExcelProperty(value = "计划名称")
    @ApiModelProperty("计划名称")
    private String planName;

    /**
     * 计划类型:1.排班计划,2.临时计划
     */
    @ApiModelProperty(value = "计划类型:1.排班计划,2.临时计划", required = true)
    private Integer planType;

    /**
     * 巡检类型:1.环保设施,2.排水设施,3.监控设备
     */
    @ExcelProperty(value = "巡检类型:环保设施,排水设施,监控设备", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_patrol_center_patrol_type")
    @ApiModelProperty("巡检类型:1.环保设施,2.排水设施,3.监控设备")
    private Integer patrolType;

    /**
     * 巡检频率:1.日检,2.周检,3.月检,4.次检
     */
    @ExcelProperty(value = "巡检频率:日检,周检,月检,次检", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_patrol_center_patrol_rate")
    @ApiModelProperty("巡检频率:1.日检,2.周检,3.月检,4.次检")
    private Integer patrolRate;

    /**
     * 计划开始时间
     */
    @ExcelProperty(value = "计划开始时间")
    @ApiModelProperty("计划开始时间")
    @DateTimeFormat("yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startDate;

    /**
     * 计划结束时间
     */
    @ExcelProperty(value = "计划结束时间")
    @ApiModelProperty("计划结束时间")
    @DateTimeFormat("yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endDate;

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
     * 计划状态:1.正常,2.暂停
     */
    @ApiModelProperty("计划状态:1.正常,2.暂停")
    private Integer planStatus;

    @ApiModelProperty("创建用户名称")
    private String createUserName;

    @ApiModelProperty("创建用户部门")
    private String createUserDept;

}
