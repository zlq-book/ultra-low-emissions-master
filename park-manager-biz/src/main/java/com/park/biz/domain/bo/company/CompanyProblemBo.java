package com.park.biz.domain.bo.company;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 企业问题对象
 *
 * @author cdl
 * @date 2024-05-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业问题发现对象")
public class CompanyProblemBo extends BaseEntity {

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
    @ApiModelProperty("企业名称")
    private String companyName;

    /**
     * 整改状态
     */
    @ApiModelProperty("整改状态")
    private String rectificationStatus;

    /**
     * 问题描述
     */
    @ApiModelProperty("问题描述")
    private String problemDescription;


    /**
     * 整改意见
     */
    @ApiModelProperty("整改意见")
    private String rectificationView;

    /**
     * 整改措施
     */
    @ApiModelProperty("整改措施")
    private String rectificationMeasures;

    /**
     * 计划整改时间
     */
    @ApiModelProperty("计划整改时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date plannedRectificationTime;

    /**
     * 实际整改时间
     */
    @ApiModelProperty("实际整改时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date actualRectificationTime;

    /**
     * 巡查人
     */
    @ApiModelProperty("巡查人")
    private String inspector;

    /**
     * 巡查时间
     */
    @ApiModelProperty("巡查时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date inspectionTime;

    /**
     * 整改前图片
     */
    @ApiModelProperty("整改前图片")
    private String picBeforeRectification;

    /**
     * 整改后图片
     */
    @ApiModelProperty("整改后图片")
    private String picAfterRectification;

    /**
     * 是否整改完成
     */
    @ApiModelProperty("是否整改完成")
    private String isComplete;

    /**
     * 是否有整改记录
     */
    @ApiModelProperty("是否有整改记录")
    private String hasRecords;

}
