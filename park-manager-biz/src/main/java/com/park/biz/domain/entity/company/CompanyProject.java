package com.park.biz.domain.entity.company;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 企业建设项目对象 company_project
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@Accessors(chain = true)
@TableName("company_project")
public class CompanyProject extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 企业id
     */
    private Long companyId;
    /**
     * 企业名称
     */
    private String companyName;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 项目类型:1.新建,2.技改,3.扩建,4.改建
     */
    private Integer projectType;
    /**
     * 开始时间
     */
    private Date startDate;
    /**
     * 完成时间
     */
    private Date endDate;
    /**
     * 生产区域
     */
    private String productionArea;
    /**
     * 审批单位
     */
    private String approveUnit;
    /**
     * 环评报告
     */
    private String hpReportFile;
    /**
     * 环评批复文件
     */
    private String hpApprovalFile;
    /**
     * 环保验收结果:1.通过,2.未通过
     */
    private Integer hpAcceptanceResult;
    /**
     * 批复文号
     */
    private String approvalNo;
    /**
     * 批复时间
     */
    private Date approvalDate;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
