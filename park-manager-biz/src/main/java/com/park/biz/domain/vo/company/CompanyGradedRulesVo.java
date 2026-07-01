package com.park.biz.domain.vo.company;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 企业分级规则对象
 *
 * @author cdl
 * @date 2024-05-30
 */
@Data
@ApiModel("企业分级管理规则业务对象")
@ExcelIgnoreUnannotated
public class CompanyGradedRulesVo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 规则类型
     */
    @ExcelProperty(value = "规则类型")
    @ApiModelProperty(value = "规则类型")
    private String ruleType;

    /**
     * 规则对应分值
     */
    @ExcelProperty(value = "规则对应分值")
    @ApiModelProperty(value = "规则对应分值")
    private Integer ruleScore;

    /**
     * 按量加减分
     */
    @ExcelProperty(value = "按量加减分")
    @ApiModelProperty(value = "按量加减分")
    private Integer addScore;

    /**
     * 最大得分
     */
    @ExcelProperty(value = "最大得分")
    @ApiModelProperty(value = "最大得分")
    private Integer maxScore;

    /**
     * 最小开始区间
     */
    @ExcelProperty(value = "最小开始区间")
    @ApiModelProperty(value = "最小开始区间")
    private Integer minReformPercent;

    /**
     * 规则组装展示字段
     */
    @ExcelProperty(value = "规则组装展示字段")
    @ApiModelProperty(value = "规则组装展示字段")
    private String showStr;
}
