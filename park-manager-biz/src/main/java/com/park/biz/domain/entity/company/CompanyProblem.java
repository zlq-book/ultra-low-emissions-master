package com.park.biz.domain.entity.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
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
@Accessors(chain = true)
@TableName("company_problem")
public class CompanyProblem extends BaseEntity{

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * companyId
     */
    private Long companyId;

    /**
     * 企业名称
     */
    private String companyName;

    /**
     * 整改状态
     */
    private String rectificationStatus;

    /**
     * 问题描述
     */
    private String problemDescription;

    /**
     * 整改意见
     */
    private String rectificationView;

    /**
     * 整改措施
     */
    private String rectificationMeasures;

    /**
     * 巡查人
     */
    private String inspector;

    /**
     * 巡查时间
     */
    private Date inspectionTime;

    /**
     * 计划整改时间
     */
    private Date plannedRectificationTime;

    /**
     * 实际整改时间
     */
    private Date actualRectificationTime;

    /**
     * 整改前图片
     */
    private String picBeforeRectification;

    /**
     * 整改后图片
     */
    private String picAfterRectification;

    /**
     * 表单是否生成
     */
    private String isComplete;

    /**
     * 是否有整改记录
     */
    private String hasRecords;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
