package com.park.biz.domain.bo.company;

import javax.validation.constraints.NotNull;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业排污信息视图对象 company_sewage
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业排污信息导入对象")
@ExcelIgnoreUnannotated
public class CompanySewageImportBo {

	private static final long serialVersionUID = 1L;

    /**
     * 企业信用代码
     */
    @ExcelProperty(value = "企业信用代码")
    @ApiModelProperty("企业信用代码")
    @NotNull(message = "企业信用代码不能为空")
    private String companyCreditCode;

    /**
     * 产品名称(多个用,分隔)
     */
	@ExcelProperty(value = "产品名称(多个用,分隔)")
	@ApiModelProperty("产品名称(多个用,分隔)")
    @NotNull(message = "产品名称不能为空")
	private String productName;

    /**
     * 排放类型:1.废水废气,2.废水,3.废气
     */
	@ExcelProperty(value = "排放类型:废水废气,废水,废气", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_emission_type")
	@ApiModelProperty("排放类型:1.废水废气,2.废水,3.废气")
    @NotNull(message = "排放类型不能为空")
	private Integer emissionType;

    /**
     * 排口数量
     */
	@ExcelProperty(value = "排口数量")
	@ApiModelProperty("排口数量")
    @NotNull(message = "排口数量不能为空")
	private Integer drainCount;

    /**
     * 特征排污因子
     */
	@ExcelProperty(value = "特征排污因子")
	@ApiModelProperty("特征排污因子")
    @NotNull(message = "特征排污因子不能为空")
	private String sewageFactor;

    /**
     * 监测方式:1.手工,2.在线
     */
	@ExcelProperty(value = "监测方式:手工,在线", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_emission_monitor_way")
	@ApiModelProperty("监测方式:1.手工,2.在线")
    @NotNull(message = "监测方式不能为空")
	private Integer monitorWay;


}
