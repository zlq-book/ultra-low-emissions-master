package com.park.biz.domain.vo.company;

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
@ApiModel("企业排污信息视图对象")
@ExcelIgnoreUnannotated
public class CompanySewageVo {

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
     * 产品id(多个用,分隔)
     */
	@ApiModelProperty("产品id(多个用,分隔)")
	private String productId;

    /**
     * 产品名称(多个用,分隔)
     */
	@ExcelProperty(value = "产品名称(多个用,分隔)")
	@ApiModelProperty("产品名称(多个用,分隔)")
	private String productName;

    /**
     * 排放类型:1.废水废气,2.废水,3.废气
     */
    @ExcelProperty(value = "排放类型:废水废气,废水,废气", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_emission_type")
    @ApiModelProperty("排放类型:1.废水废气,2.废水,3.废气")
	private Integer emissionType;

    /**
     * 排口数量
     */
	@ExcelProperty(value = "排口数量")
	@ApiModelProperty("排口数量")
	private Integer drainCount;

    /**
     * 特征排污因子
     */
	@ExcelProperty(value = "特征排污因子")
	@ApiModelProperty("特征排污因子")
	private String sewageFactor;

    /**
     * 监测方式:1.手工,2.在线
     */
    @ExcelProperty(value = "监测方式:手工,在线", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_emission_monitor_way")
    @ApiModelProperty("监测方式:1.手工,2.在线")
	private Integer monitorWay;


}
