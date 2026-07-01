package com.park.biz.domain.vo.company;

import java.math.BigDecimal;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业排水许可视图对象 company_drain_license
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@ApiModel("企业排水许可视图对象")
@ExcelIgnoreUnannotated
public class CompanyDrainLicenseVo {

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
    private String issuanceDate;

    /**
     * 有效期开始时间
     */
    @ExcelProperty(value = "有效期开始时间")
    @ApiModelProperty("有效期开始时间")
    private String validStartDate;

    /**
     * 有效期结束时间
     */
    @ExcelProperty(value = "有效期结束时间")
    @ApiModelProperty("有效期结束时间")
    private String validEndDate;

    /**
     * 排水去向
     */
    @ExcelProperty(value = "排水去向")
    @ApiModelProperty("排水去向")
    private String drainWhere;

    /**
     * 排水量（m³/日）
     */
    @ExcelProperty(value = "排水量")
    @ApiModelProperty("排水量（m³/日）")
    private BigDecimal drainSize;

    /**
     * 排水许可证
     */
    @ApiModelProperty("排水许可证")
    private String licenseFile;

    /**
     * 管网平面图
     */
    @ApiModelProperty("管网平面图")
    private String pipeNetworkImg;


}
