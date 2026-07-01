package com.park.biz.domain.vo.company;

import java.math.BigDecimal;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业水平衡视图对象 company_water_balance
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业水平衡视图对象")
@ExcelIgnoreUnannotated
public class CompanyWaterBalanceVo {

	private static final long serialVersionUID = 1L;

    /**
     * id
     */
	@ExcelProperty(value = "id")
	@ApiModelProperty("id")
	private Long id;

    /**
     * 企业id
     */
	@ExcelProperty(value = "企业id")
	@ApiModelProperty("企业id")
	private Long companyId;

    /**
     * 企业名称
     */
	@ExcelProperty(value = "企业名称")
	@ApiModelProperty("企业名称")
	private String companyName;

    /**
     * 水平衡最小值
     */
	@ExcelProperty(value = "水平衡最小值")
	@ApiModelProperty("水平衡最小值")
	private BigDecimal waterBalanceMin;

    /**
     * 水平衡最大值
     */
	@ExcelProperty(value = "水平衡最大值")
	@ApiModelProperty("水平衡最大值")
	private BigDecimal waterBalanceMax;


}
