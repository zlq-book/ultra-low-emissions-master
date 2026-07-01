package com.park.biz.domain.vo.company;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @ClassName CompanyNetworkAccessVo
 * @Description TODO
 * @Author fanxq
 * @Date 2024/7/10 16:17
 * @Version 1.0
 */
@Data
@ApiModel("企业入网证视图对象")
@ExcelIgnoreUnannotated
public class CompanyNetworkAccessVo {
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
     * 证书编号
     */
    @ExcelProperty(value = "证书编号")
    @ApiModelProperty("证书编号")
    private String licenseNo;
    /**
     * 排放管径
     */
    @ExcelProperty(value = "排放管径")
    @ApiModelProperty("排放管径")
    private String emissionDiameter;
    /**
     * 污水排放量
     */
    @ExcelProperty(value = "污水排放量")
    @ApiModelProperty("污水排放量")
    private BigDecimal sewageDischarge;
    /**
     * 污水性质
     */
    @ExcelProperty(value = "污水性质")
    @ApiModelProperty("污水性质")
    private String sewageType;
    /**
     * 预处理工艺或设施
     */
    @ExcelProperty(value = "预处理工艺或设施")
    @ApiModelProperty("预处理工艺或设施")
    private String technology;
    /**
     * 发证时间
     */
    @ExcelProperty(value = "发证时间")
    @ApiModelProperty("发证时间")
    private Date issuanceDate;
    /**
     * 有效期结束时间
     */
    @ExcelProperty(value = "有效期结束时间")
    @ApiModelProperty("有效期结束时间")
    private Date expirationDate;
    /**
     * 入网证书
     */
    @ApiModelProperty("入网证书")
    private String networkAccessFile;
}
