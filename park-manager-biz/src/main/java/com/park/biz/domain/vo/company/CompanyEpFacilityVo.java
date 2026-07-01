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
 * 企业环保设施视图对象 company_ep_facility
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业环保设施视图对象")
@ExcelIgnoreUnannotated
public class CompanyEpFacilityVo {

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
     * 设施名称
     */
	@ExcelProperty(value = "设施名称")
	@ApiModelProperty("设施名称")
	private String facilityName;

    /**
     * 设施类别:1.废气处理设施,2.废水处理设施,3.危/固废仓库
     */
    @ExcelProperty(value = "设施类别:废气处理设施,废水处理设施,危/固废仓库",converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_facility_type")
    @ApiModelProperty("设施类别:1.废气处理设施,2.废水处理设施,3.危/固废仓库")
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
	private String pollutant;
    /**
     * 经度
     */
    @ExcelProperty(value = "经度")
    @ApiModelProperty(value = "经度")
    private BigDecimal facilityLongitude;
    /**
     * 纬度
     */
    @ExcelProperty(value = "纬度")
    @ApiModelProperty(value = "纬度")
    private BigDecimal facilityLatitude;


}
