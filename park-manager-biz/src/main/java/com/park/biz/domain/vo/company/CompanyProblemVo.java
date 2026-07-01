package com.park.biz.domain.vo.company;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 企业问题对象
 *
 * @author cdl
 * @date 2024-05-30
 */
@Data
@ApiModel("企业分级管理问题发现业务对象")
@ExcelIgnoreUnannotated
public class CompanyProblemVo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;
    /**
     * companyId
     */
    @ApiModelProperty("companyId")
    private Long companyId;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "企业名称")
    @ApiModelProperty("企业名称")
    private String companyName;

    /**
     * 整改状态
     */
    @ExcelProperty(value = "整改状态")
    @ApiModelProperty("整改状态")
    private String rectificationStatus;

    /**
     * 问题描述
     */
    @ExcelProperty(value = "问题描述")
    @ApiModelProperty("问题描述")
    private String problemDescription;

    /**
     * 整改意见
     */
    @ExcelProperty(value = "整改意见")
    @ApiModelProperty("整改意见")
    private String rectificationView;

    /**
     * 整改措施
     */
    @ExcelProperty(value = "整改措施")
    @ApiModelProperty("整改措施")
    private String rectificationMeasures;

    /**
     * 计划整改时间
     */
    @ExcelProperty(value = "计划整改时间")
    @ApiModelProperty("计划整改时间")
    private Date plannedRectificationTime;

    /**
     * 实际整改时间
     */
    @ExcelProperty(value = "实际整改时间")
    @ApiModelProperty("实际整改时间")
    private Date actualRectificationTime;

    /**
     * 巡查人
     */
    @ExcelProperty(value = "巡查人")
    @ApiModelProperty("巡查人")
    private String inspector;

    /**
     * 巡查时间
     */
    @ExcelProperty(value = "巡查时间")
    @ApiModelProperty("巡查时间")
    private Date inspectionTime;

    /**
     * 整改前图片
     */
    @ApiModelProperty("整改前图片")
    @ExcelProperty(value = "整改前图片")
    private String picBeforeRectification;

    /**
     * 整改后图片
     */
    @ApiModelProperty("整改后图片")
    @ExcelProperty(value = "整改后图片")
    private String picAfterRectification;

    /**
     * 是否生成表单
     */
    @ApiModelProperty("是否生成表单")
    @ExcelProperty(value = "是否生成表单")
    private String isComplete;

    /**
     * 是否有整改记录
     */
    @ApiModelProperty("是否有整改记录")
    @ExcelProperty(value = "是否有整改记录")
    private String hasRecords;

}
