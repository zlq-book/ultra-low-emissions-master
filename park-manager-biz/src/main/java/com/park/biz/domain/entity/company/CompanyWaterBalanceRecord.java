package com.park.biz.domain.entity.company;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 企业水平衡记录对象 company_water_balance_record
 *
 * @author yz
 * @date 2022-04-05
 */
@Data
@Accessors(chain = true)
@TableName("company_water_balance_record")
public class CompanyWaterBalanceRecord extends BaseEntity {

    private static final long serialVersionUID = 1L;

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
     * 统计月份
     */
    private String recordMonth;
    /**
     * 用水量（m³）
     */
    private BigDecimal useVolume;
    /**
     * 排水量（m³）
     */
    private BigDecimal drainVolume;
    /**
     * 核算比
     */
    private BigDecimal balanceCalculate;
    /**
     * 是否异常:0.否,1.是
     */
    private Integer isError;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;

}
