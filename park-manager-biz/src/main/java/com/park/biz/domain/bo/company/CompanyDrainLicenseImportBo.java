package com.park.biz.domain.bo.company;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@ApiModel("企业排水许可导入对象")
public class CompanyDrainLicenseImportBo {

    private static final long serialVersionUID = 1L;
    /**
     * 企业信用代码
     */
    @ExcelProperty(value = "企业信用代码")
    @ApiModelProperty("企业信用代码")
    @NotNull(message = "企业信用代码不能为空")
    private String companyCreditCode;

    /**
     * 许可证编号
     */
    @ExcelProperty(value = "许可证编号")
    @ApiModelProperty("许可证编号")
    @NotNull(message = "许可证编号不能为空")
    private String licenseNo;

    /**
     * 发证时间
     */
    @ExcelProperty(value = "发证时间")
    @ApiModelProperty("发证时间")
    @NotNull(message = "发证时间不能为空")
    private String issuanceDate;

    /**
     * 有效期开始时间
     */
    @ExcelProperty(value = "有效期开始时间")
    @ApiModelProperty("有效期开始时间")
    @NotNull(message = "有效期开始时间不能为空")
    private String validStartDate;

    /**
     * 有效期结束时间
     */
    @ExcelProperty(value = "有效期结束时间")
    @ApiModelProperty("有效期结束时间")
    @NotNull(message = "有效期结束时间不能为空")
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


}
