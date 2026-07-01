package com.park.biz.domain.entity.company;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 企业应急预案对象 company_emergency_plan
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@Accessors(chain = true)
@TableName("company_emergency_plan")
public class CompanyEmergencyPlan extends BaseEntity {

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
     * 备案时间
     */
    private Date planDate;
    /**
     * 备案号
     */
    private String planNo;
    /**
     * 应急预案
     */
    private String planFile;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
