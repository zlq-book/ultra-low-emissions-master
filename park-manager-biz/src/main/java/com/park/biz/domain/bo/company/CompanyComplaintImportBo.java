package com.park.biz.domain.bo.company;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@ApiModel("企业信访投诉导入对象")
public class CompanyComplaintImportBo {

    private static final long serialVersionUID = 1L;


    /**
     * 企业信用代码
     */
    @ExcelProperty(value = "企业信用代码")
    @ApiModelProperty("企业信用代码")
    @NotNull(message = "企业信用代码不能为空")
    private String companyCreditCode;

    /**
     * 污染类型
     */
    @ExcelProperty(value = "污染类型")
    @ApiModelProperty("污染类型")
    @NotNull(message = "污染类型不能为空")
    private String pollutionType;

    /**
     * 反映内容
     */
    @ExcelProperty(value = "反映内容")
    @ApiModelProperty("反映内容")
    @NotNull(message = "反映内容不能为空")
    private String complaintContent;

    /**
     * 信访日期
     */
    @ExcelProperty(value = "信访日期:yyyy-MM-dd")
    @ApiModelProperty("信访日期")
    @DateTimeFormat("yyyy-MM-dd")
    @NotNull(message = "信访日期不能为空")
    private Date petitionDate;

    /**
     * 是否回复:0.否,1.是
     */
    @ExcelProperty(value = "是否回复:否,是", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "common_yes_no")
    @ApiModelProperty("是否回复:0.否,1.是")
    private Integer isReply;


}
