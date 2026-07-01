package com.park.biz.domain.vo.company;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业排污许可视图对象 company_sewage_license
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业排污许可视图对象")
@ExcelIgnoreUnannotated
public class CompanySewageLicenseVo {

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
     * 许可证编号
     */
	@ExcelProperty(value = "许可证编号")
	@ApiModelProperty("许可证编号")
	private String licenseNo;

    /**
     * 发证时间
     */
	@ExcelProperty(value = "发证时间")
	@ApiModelProperty("发证时间")
    @DateTimeFormat("yyyy-MM-dd")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date issuanceDate;

    /**
     * 有效期开始时间
     */
	@ExcelProperty(value = "有效期开始时间")
	@ApiModelProperty("有效期开始时间")
    @DateTimeFormat("yyyy-MM-dd")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date validStartDate;

    /**
     * 有效期结束时间
     */
	@ExcelProperty(value = "有效期结束时间")
	@ApiModelProperty("有效期结束时间")
    @DateTimeFormat("yyyy-MM-dd")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date validEndDate;

    /**
     * 许可证正本
     */
	@ApiModelProperty("许可证正本")
	private String licenseOriginalFile;

    /**
     * 许可证副本
     */
	@ApiModelProperty("许可证副本")
	private String licenseCopyFile;


}
