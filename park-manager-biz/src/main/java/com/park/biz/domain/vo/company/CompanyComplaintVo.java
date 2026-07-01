package com.park.biz.domain.vo.company;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业信访投诉视图对象 company_complaint
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业信访投诉视图对象")
@ExcelIgnoreUnannotated
public class CompanyComplaintVo {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;

    /**
     * 企业id
     */
    @ApiModelProperty("企业id")
    private Long companyId;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "企业名称")
    @ApiModelProperty("企业名称")
    private String companyName;

    /**
     * 污染类型
     */
    @ExcelProperty(value = "污染类型")
    @ApiModelProperty("污染类型")
    private String pollutionType;

    /**
     * 反映内容
     */
    @ExcelProperty(value = "反映内容")
    @ApiModelProperty("反映内容")
    private String complaintContent;

    /**
     * 信访日期
     */
    @ExcelProperty(value = "信访日期")
    @ApiModelProperty("信访日期")
    @DateTimeFormat("yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date petitionDate;

    /**
     * 是否回复:0.否,1.是
     */
    @ExcelProperty(value = "是否回复:否,是", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "common_yes_no")
    @ApiModelProperty("是否回复:0.否,1.是")
    private Integer isReply;


}
