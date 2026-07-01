package com.park.biz.domain.vo.company;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName CompanySelfTestVo
 * @Description TODO
 * @Author fanxq
 * @Date 2024/5/17 10:37
 * @Version 1.0
 */
@Data
@ApiModel("企业自行检测视图对象")
@ExcelIgnoreUnannotated
public class CompanySelfTestVo {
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
    @ApiModelProperty("企业名称")
    private String companyName;
    /**
     * 检测年份
     */
    @ApiModelProperty("检测年份")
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
}
