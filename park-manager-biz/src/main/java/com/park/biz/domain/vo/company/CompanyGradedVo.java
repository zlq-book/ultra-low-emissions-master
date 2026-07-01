package com.park.biz.domain.vo.company;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 企业分级管理评价列表 companyGraded
 *
 * @author cdl
 * @date 2024-05-18
 */

@Data
@ApiModel("企业分级管理评价列表业务对象")
@ExcelIgnoreUnannotated
public class CompanyGradedVo extends BaseEntity {

    private static final long serialVersionUID = 1L;
    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;

    /**
     * companyId
     */
    @ApiModelProperty(value = "企业id")
    private Long companyId;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "企业名称")
    @ApiModelProperty(value = "企业名称")
    private String companyName;

    /**
     * 评价等级
     */
    @ExcelProperty(value = "评价等级")
    @ApiModelProperty(value = "评价等级")
    private Integer ratingLevel;

    /**
     * 总分
     */
    @ExcelProperty(value = "总分")
    @ApiModelProperty(value = "总分")
    private Integer totalScore;

    /**
     * 专项整治得分
     */
    @ExcelProperty(value = "专项整治得分")
    @ApiModelProperty(value = "专项整治得分")
    private Integer specialRectificationScore;

    /**
     * 专项已整改数
     */
    @ExcelProperty(value = "专项已整改数")
    @ApiModelProperty(value = "专项已整改数")
    private Integer specialRectifiedNum;

    /**
     * 专项未整改数
     */
    @ExcelProperty(value = "专项未整改数")
    @ApiModelProperty(value = "专项未整改数")
    private Integer specialUnrectifiedNum;

    /**
     * 专项总数
     */
    @ExcelProperty(value = "专项总条数")
    @ApiModelProperty(value = "专项总条数")
    private Integer specialTotalNum;

    /**
     * 问题发现得分
     */
    @ExcelProperty(value = "问题发现得分")
    @ApiModelProperty(value = "问题发现得分")
    private Integer problemDiscoveryScore;

    /**
     * 问题已整改数
     */
    @ExcelProperty(value = "问题已整改数")
    @ApiModelProperty(value = "问题已整改数")
    private Integer problemRectifiedNum;

    /**
     * 问题未整改数
     */
    @ExcelProperty(value = "问题未整改数")
    @ApiModelProperty(value = "问题未整改数")
    private Integer problemUnrectifiedNum;

    /**
     * 问题总数
     */
    @ExcelProperty(value = "问题总数")
    @ApiModelProperty(value = "问题总数")
    private Integer problemTotalNum;

//    /**
//     * 更新时间
//     */
//    @ExcelProperty(value = "更新时间")
//    @ApiModelProperty(value = "更新时间")
//    private Date updateTime;

    /**
     * 问题进展拼接str
     */
    @ExcelProperty(value = "问题发现进展")
    @ApiModelProperty(value = "问题发现进展")
    private String problemStr;

    /**
     * 专项进展拼接str
     */
    @ExcelProperty(value = "专项整治进展")
    @ApiModelProperty(value = "专项整治进展")
    private String specialStr;

    /**
     * 码持续时间
     */
    @ExcelProperty(value = "码持续时间")
    @ApiModelProperty(value = "码持续时间")
    private String lastedTime;

    /**
     * 是否历史数据
     */
    @ExcelProperty(value = "是否历史数据")
    @ApiModelProperty(value = "是否历史数据")
    private String isHistroy;

}
