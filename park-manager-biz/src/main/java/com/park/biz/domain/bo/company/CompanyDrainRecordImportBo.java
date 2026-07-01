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
@ApiModel("企业排水量导入对象")
@ExcelIgnoreUnannotated
public class CompanyDrainRecordImportBo {

	private static final long serialVersionUID = 1L;

    /**
     * 企业信用代码
     */
    @ExcelProperty(value = "企业信用代码")
    @ApiModelProperty("企业信用代码")
    @NotNull(message = "企业信用代码不能为空")
    private String companyCreditCode;

    /**
     * 数据来源:1.手工填报,2.设备监测
     */
	@ExcelProperty(value = "数据来源:手工填报,设备监测", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_data_source")
	@ApiModelProperty("数据来源:1.手工填报,2.设备监测")
	private Integer dataSource;

    /**
     * 排水量（m³）
     */
	@ExcelProperty(value = "排水量")
	@ApiModelProperty("排水量（m³）")
    @NotNull(message = "排水量不能为空")
	private BigDecimal waterVolume;

    /**
     * 统计月份
     */
	@ExcelProperty(value = "统计月份:yyyy-MM")
	@ApiModelProperty("统计月份")
    @NotNull(message = "统计月份不能为空")
	private String recordMonth;


}
