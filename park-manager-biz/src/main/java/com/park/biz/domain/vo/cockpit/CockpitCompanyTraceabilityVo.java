package com.park.biz.domain.vo.cockpit;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName CockpitCompanyTraceabilityVo
 * @Description TODO
 * @Author fanxq
 * @Date 2024/6/21 14:50
 * @Version 1.0
 */
@Data
@ApiModel("企业溯源大屏视图对象")
@ExcelIgnoreUnannotated
public class CockpitCompanyTraceabilityVo {
    private static final long serialVersionUID = 1L;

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
     * 行业类型
     */
    @ApiModelProperty("行业类型")
    private String industryType;

    /**
     * 雨排口监测
     */
    @ApiModelProperty("雨排口监测")
    private Boolean isDrain;

    /**
     * 废水监测
     */
    @ApiModelProperty("废水监测")
    private Boolean isWasteWater;

    /**
     * 产排污节点
     */
    @ApiModelProperty("产排污节点")
    private String productName;

    /**
     * 特征排污因子
     */
    @ApiModelProperty("特征排污因子")
    private String sewageFactor;
}
