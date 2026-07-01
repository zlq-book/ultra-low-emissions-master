package com.park.biz.domain.bo.company;

import javax.validation.constraints.NotNull;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业生产信息视图对象 company_product
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业生产信息导入对象")
@ExcelIgnoreUnannotated
public class CompanyProductImportBo {

	private static final long serialVersionUID = 1L;

    /**
     * 企业信用代码
     */
    @ExcelProperty(value = "企业信用代码")
    @ApiModelProperty("企业信用代码")
    @NotNull(message = "企业信用代码不能为空")
    private String companyCreditCode;

    /**
     * 产品名称
     */
	@ExcelProperty(value = "产品名称")
	@ApiModelProperty("产品名称")
    @NotNull(message = "产品名称不能为空")
	private String productName;

    /**
     * 产线数量
     */
	@ExcelProperty(value = "产线数量")
	@ApiModelProperty("产线数量")
    @NotNull(message = "产线数量不能为空")
	private Integer productionLineCount;

    /**
     * 生产规模
     */
	@ExcelProperty(value = "生产规模")
	@ApiModelProperty("生产规模")
    @NotNull(message = "生产规模不能为空")
	private String productionScale;

    /**
     * 原辅材料名称
     */
	@ExcelProperty(value = "原辅材料名称")
	@ApiModelProperty("原辅材料名称")
    @NotNull(message = "原辅材料名称不能为空")
	private String materialName;


}
