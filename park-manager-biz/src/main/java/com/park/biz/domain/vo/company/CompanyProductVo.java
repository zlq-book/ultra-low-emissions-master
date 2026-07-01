package com.park.biz.domain.vo.company;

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
@ApiModel("企业生产信息视图对象")
@ExcelIgnoreUnannotated
public class CompanyProductVo {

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
     * 产品名称
     */
	@ExcelProperty(value = "产品名称")
	@ApiModelProperty("产品名称")
	private String productName;

    /**
     * 产线数量
     */
	@ExcelProperty(value = "产线数量")
	@ApiModelProperty("产线数量")
	private Integer productionLineCount;

    /**
     * 生产规模
     */
	@ExcelProperty(value = "生产规模")
	@ApiModelProperty("生产规模")
	private String productionScale;

    /**
     * 原辅材料名称
     */
	@ExcelProperty(value = "原辅材料名称")
	@ApiModelProperty("原辅材料名称")
	private String materialName;

    /**
     * 工艺流程图
     */
	@ApiModelProperty("工艺流程图")
	private String flowFile;


}
