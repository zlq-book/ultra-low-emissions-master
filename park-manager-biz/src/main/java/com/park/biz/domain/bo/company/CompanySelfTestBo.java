package com.park.biz.domain.bo.company;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @ClassName CompanySelfTestBo
 * @Description TODO
 * @Author fanxq
 * @Date 2024/5/17 10:56
 * @Version 1.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业自行检测业务对象")
public class CompanySelfTestBo extends BaseEntity {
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
     * 检测年份
     */
    @ApiModelProperty("检测年份")
    @DateTimeFormat(pattern = "yyyy")
    @JsonFormat(pattern = "yyyy", timezone = "GMT+8")
    private Date testYear;
    /**
     * 检测季度
     */
    @ApiModelProperty("检测季度")
    private Integer testQuarter;
    /**
     * 检测报告
     */
    @ApiModelProperty("检测报告")
    private String testFile;

    /**
     * 企业信用代码
     */
    private String companyCreditCode;
}
