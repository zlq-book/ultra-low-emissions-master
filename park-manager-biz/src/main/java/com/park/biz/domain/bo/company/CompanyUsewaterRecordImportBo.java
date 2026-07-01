package com.park.biz.domain.bo.company;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
@ApiModel("企业用水量导入对象")
@ExcelIgnoreUnannotated
public class CompanyUsewaterRecordImportBo {

	private static final long serialVersionUID = 1L;

    /**
     * 企业信用代码
     */
    @ExcelProperty(value = "企业信用代码")
    @ApiModelProperty("企业信用代码")
    @NotNull(message = "企业信用代码不能为空")
    private String companyCreditCode;

    /**
     * 用水来源:1.自来水,2.河道
     */
	@ExcelProperty(value = "用水来源:自来水,河道", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_water_source")
	@ApiModelProperty("用水来源:1.自来水,2.河道")
    @NotNull(message = "用水来源不能为空")
	private Integer waterSource;

    /**
     * 用水量（m³）
     */
	@ExcelProperty(value = "用水量")
	@ApiModelProperty("用水量（m³）")
    @NotNull(message = "用水量不能为空")
	private BigDecimal waterVolume;

    /**
     * 统计月份
     */
	@ExcelProperty(value = "统计月份:yyyy-MM")
	@ApiModelProperty("统计月份")
    @NotNull(message = "统计月份不能为空")
	private String recordMonth;


}
