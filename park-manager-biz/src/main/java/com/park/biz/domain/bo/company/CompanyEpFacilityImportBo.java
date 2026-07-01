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

/**
 * 企业环保设施视图对象 company_ep_facility
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业环保设施导入对象")
@ExcelIgnoreUnannotated
public class CompanyEpFacilityImportBo {

	private static final long serialVersionUID = 1L;

    /**
     * 企业信用代码
     */
    @ExcelProperty(value = "企业信用代码")
    @ApiModelProperty("企业信用代码")
    @NotNull(message = "企业信用代码不能为空")
    private String companyCreditCode;

    /**
     * 设施名称
     */
	@ExcelProperty(value = "设施名称")
	@ApiModelProperty("设施名称")
    @NotNull(message = "设施名称不能为空")
	private String facilityName;

    /**
     * 设施类别:1.废气处理设施,2.废水处理设施,3.危/固废仓库
     */
	@ExcelProperty(value = "设施类别:废气处理设施,废水处理设施,危/固废仓库",converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_facility_type")
	@ApiModelProperty("设施类别:1.废气处理设施,2.废水处理设施,3.危/固废仓库")
    @NotNull(message = "设施类别不能为空")
	private Integer facilityType;

    /**
     * 安装位置
     */
	@ExcelProperty(value = "安装位置")
	@ApiModelProperty("安装位置")
	private String facilityLocation;

    /**
     * 主要处理污染物
     */
	@ExcelProperty(value = "主要处理污染物")
	@ApiModelProperty("主要处理污染物")
    @NotNull(message = "主要处理污染物不能为空")
	private String pollutant;
    /**
     * 经度
     */
    @ExcelProperty(value = "经度")
    @ApiModelProperty(value = "经度")
//    @NotNull(message = "经度不能为空")
    private BigDecimal facilityLongitude;
    /**
     * 纬度
     */
    @ExcelProperty(value = "纬度")
    @ApiModelProperty(value = "纬度")
//    @NotNull(message = "纬度不能为空")
    private BigDecimal facilityLatitude;


}
