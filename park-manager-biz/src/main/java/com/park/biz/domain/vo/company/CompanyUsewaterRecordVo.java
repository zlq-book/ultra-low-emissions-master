package com.park.biz.domain.vo.company;

import java.math.BigDecimal;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业用水量视图对象 company_usewater_record
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业用水量视图对象")
@ExcelIgnoreUnannotated
public class CompanyUsewaterRecordVo {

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
     * 用水来源:1.自来水,2.中水回用
     */
    @ExcelProperty(value = "用水来源:自来水,中水回用", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_water_source")
    @ApiModelProperty("用水来源:1.自来水,2.中水回用")
	private Integer waterSource;

    /**
     * 水量（m³）
     */
	@ExcelProperty(value = "水量")
	@ApiModelProperty("水量（m³）")
	private BigDecimal waterVolume;

    /**
     * 统计月份
     */
	@ExcelProperty(value = "统计月份")
	@ApiModelProperty("统计月份")
	private String recordMonth;


}
