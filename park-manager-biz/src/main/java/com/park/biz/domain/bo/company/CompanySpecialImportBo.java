package com.park.biz.domain.bo.company;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 导入专项整治
 *
 * @author cdl
 * @date 2024-05-20
 */
@ApiModel("导入专项整治")
@Data
@NoArgsConstructor
public class CompanySpecialImportBo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "企业名称")
    @ApiModelProperty("企业名称")
    private String companyName;

    /**
     * 专项名称
     */
//    @ExcelProperty(value = "专项名称")
////    @ApiModelProperty("专项名称")
////    private String specialName;

    /**
     * 问题描述
     */
    @ExcelProperty(value = "问题描述")
    @ApiModelProperty("问题描述")
    private String problemDescription;

//    /**
//     * 整改措施
//     */
//    @ExcelProperty(value = "整改措施")
//    @ApiModelProperty("整改措施")
//    private String rectificationMeasures;

    /**
     * 整改意见
     */
    @ExcelProperty(value = "整改意见")
    @ApiModelProperty("整改意见")
    private String rectificationView;

    /**
     * 整改状态
     */
//    @ExcelProperty(value = "整改状态")
//    @ApiModelProperty("整改状态")
//    private String rectificationStatus;

    /**
     * 计划整改时间
     */
    @ExcelProperty(value = "计划整改时间(yyyy-MM-dd)")
    @ApiModelProperty("计划整改时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date plannedRectificationTime;

}
