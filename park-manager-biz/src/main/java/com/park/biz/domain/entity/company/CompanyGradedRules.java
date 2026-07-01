package com.park.biz.domain.entity.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 企业分级规则对象
 *
 * @author cdl
 * @date 2024-05-30
 */
@Data
@Accessors(chain = true)
@TableName("company_graded_rules")
public class CompanyGradedRules extends BaseEntity{

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 规则类型
     */
    private String ruleType;

    /**
     * 规则对应初始分值
     */
    private Integer ruleScore;

    /**
     * 按量加减分
     */
    private Integer addScore;

    /**
     * 最大得分
     */
    private Integer maxScore;

    /**
     * 最小开始区间
     */
    private Integer minReformPercent;

    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
