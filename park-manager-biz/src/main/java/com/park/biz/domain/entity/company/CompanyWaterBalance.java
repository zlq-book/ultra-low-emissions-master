package com.park.biz.domain.entity.company;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 企业水平衡对象 company_water_balance
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@Accessors(chain = true)
@TableName("company_water_balance")
public class CompanyWaterBalance extends BaseEntity {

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
     * 水平衡最小值
     */
    private BigDecimal waterBalanceMin;
    /**
     * 水平衡最大值
     */
    private BigDecimal waterBalanceMax;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
