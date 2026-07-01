package com.park.biz.domain.bo.company;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 企业问题整改记录对象
 *
 * @author cdl
 * @date 2024-05-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业分级管理问题发现整改记录业务对象")
public class CompanyRectificationRecordsBo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;
    /**
     * problemId
     */
    @ApiModelProperty("id")
    private Long problemId;

    /**
     * specialId
     */
    @ApiModelProperty("specialId")
    private Long specialId;

    /**
     * 整改措施
     */
    @ApiModelProperty("整改措施")
    private String rectificationMeasures;

    /**
     * 整改状态
     */
    @ApiModelProperty("整改状态")
    private String rectificationStatus;

    /**
     * 整改时间
     */
    @ApiModelProperty("整改时间")
    private Date rectificationTime;

    /**
     * 现场图片
     */
    @ApiModelProperty("现场图片")
    private String rectificationPic;
}
