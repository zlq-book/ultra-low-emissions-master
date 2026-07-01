package com.park.biz.domain.vo.patrol;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import com.park.common.core.domain.BaseVo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 巡检公司管理视图对象 patrol_company
 *
 * @author yz
 * @date 2022-01-15
 */
@Data
@ApiModel("巡检公司管理视图对象")
@ExcelIgnoreUnannotated
public class PatrolCompanyVo extends BaseVo {

    private static final long serialVersionUID = 1L;

    /**
     * 巡检公司id
     */
    @ApiModelProperty("id")
    private Long id;
    /**
     * 公司编号
     */
    @ExcelProperty(value = "公司编号")
    @ApiModelProperty("公司编号")
    private String companyNo;
    /**
     * 对应园区公司id
     */
    @ApiModelProperty("公司id")
    private String companyId;
    /**
     * 公司名称
     */
    @ExcelProperty(value = "公司名称")
    @ApiModelProperty("公司名称")
    private String companyName;

    /**
     * 负责人id
     */
    @ApiModelProperty("负责人id")
    private Long principalId;

    /**
     * 负责人名称
     */
    @ExcelProperty(value = "负责人名称")
    @ApiModelProperty("负责人名称")
    private String principalName;

    /**
     * 数据来源:1.手工录入,2.企业数据同步
     */
    @ApiModelProperty("数据来源:1.手工录入,2.企业数据同步")
    private Integer dataSource;

    /**
     * 巡检类型:1.环保设施,2.排水设施,3.监控设备
     */
    @ExcelProperty(value = "巡检类型:环保设施,排水设施,监控设备", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_patrol_center_patrol_type")
    @ApiModelProperty("巡检类型:1.环保设施,2.排水设施,3.监控设备")
    private Integer patrolType;

    /**
     * 委托部门id
     */
    @ApiModelProperty(value = "委托部门id")
    private Long trustDeptId;

    /**
     * 委托部门名称
     */
    @ExcelProperty(value = "委托部门名称")
    @ApiModelProperty(value = "委托部门名称")
    private String trustDeptName;

    /**
     * 是否冻结:0.否,1.是
     */
    @ApiModelProperty(value = "是否冻结:0.否,1.是")
    private Integer isFreeze;

}
