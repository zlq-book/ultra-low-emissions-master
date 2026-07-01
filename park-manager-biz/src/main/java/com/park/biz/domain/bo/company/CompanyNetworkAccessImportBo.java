package com.park.biz.domain.bo.company;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @ClassName CompanyNetworkAccessImportBo
 * @Description TODO
 * @Author fanxq
 * @Date 2024/7/11 15:43
 * @Version 1.0
 */
@Data
@ApiModel("企业入网证导入对象")
@ExcelIgnoreUnannotated
public class CompanyNetworkAccessImportBo {
    private static final long serialVersionUID = 1L;

    /**
     * 企业信用代码
     */
    @ExcelProperty(value = "企业信用代码")
    @ApiModelProperty("企业信用代码")
    @NotNull(message = "企业信用代码不能为空")
    private String companyCreditCode;

    /**
     * 证书编号
     */
    @ExcelProperty(value = "证书编号")
    @ApiModelProperty("证书编号")
    @NotNull(message = "证书编号不能为空")
    private String licenseNo;
    /**
     * 排放管径
     */
    @ExcelProperty(value = "排放管径")
    @ApiModelProperty("排放管径")
    @NotNull(message = "排放管径不能为空")
    private String emissionDiameter;
    /**
     * 污水排放量
     */
    @ExcelProperty(value = "污水排放量")
    @ApiModelProperty("污水排放量")
    @NotNull(message = "污水排放量不能为空")
    private BigDecimal sewageDischarge;
    /**
     * 污水性质
     */
    @ExcelProperty(value = "污水性质")
    @ApiModelProperty("污水性质")
    @NotNull(message = "污水性质不能为空")
    private String sewageType;
    /**
     * 预处理工艺或设施
     */
    @ExcelProperty(value = "预处理工艺或设施")
    @ApiModelProperty("预处理工艺或设施")
    @NotNull(message = "预处理工艺或设施不能为空")
    private String technology;
    /**
     * 发证时间
     */
    @ExcelProperty(value = "发证时间:yyyy-MM-dd")
    @ApiModelProperty("发证时间")
    @com.alibaba.excel.annotation.format.DateTimeFormat("yyyy-MM-dd")
    @NotNull(message = "发证时间不能为空")
    private Date issuanceDate;
    /**
     * 有效期结束时间
     */
    @ExcelProperty(value = "有效期结束时间:yyyy-MM-dd")
    @ApiModelProperty("有效期结束时间")
    @com.alibaba.excel.annotation.format.DateTimeFormat("yyyy-MM-dd")
    @NotNull(message = "有效期结束时间不能为空")
    private Date expirationDate;
}
