package com.park.biz.domain.bo.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @ClassName CompanyNetworkAccessBo
 * @Description TODO
 * @Author fanxq
 * @Date 2024/7/10 15:41
 * @Version 1.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业入网证业务对象")
public class CompanyNetworkAccessBo extends BaseEntity {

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
    @ApiModelProperty("企业名称")
    private String companyName;
    /**
     * 证书编号
     */
    @ApiModelProperty("证书编号")
    private String licenseNo;
    /**
     * 排放管径
     */
    @ApiModelProperty("排放管径")
    private String emissionDiameter;
    /**
     * 污水排放量
     */
    @ApiModelProperty("污水排放量")
    private BigDecimal sewageDischarge;
    /**
     * 污水性质
     */
    @ApiModelProperty("污水性质")
    private String sewageType;
    /**
     * 预处理工艺或设施
     */
    @ApiModelProperty("预处理工艺或设施")
    private String technology;
    /**
     * 发证时间
     */
    @ApiModelProperty("发证时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date issuanceDate;
    /**
     * 有效期结束时间
     */
    @ApiModelProperty("有效期结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date expirationDate;
    /**
     * 入网证书
     */
    @ApiModelProperty("入网证书")
    private String networkAccessFile;

    /**
     * 企业信用代码
     */
    private String companyCreditCode;
}
