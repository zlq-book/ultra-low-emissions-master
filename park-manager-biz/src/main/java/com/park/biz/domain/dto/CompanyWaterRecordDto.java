package com.park.biz.domain.dto;

import java.math.BigDecimal;

import lombok.Data;

/**
 * 企业水量记录对象
 *
 * @author park
 * @date 2022-01-04
 */
@Data
public class CompanyWaterRecordDto {

    private static final long serialVersionUID=1L;

    /**
     * 企业id
     */
    private Long companyId;
    /**
     * 企业名称
     */
    private String companyName;
    /**
     * 用水量（m³）
     */
    private BigDecimal usewaterVolume;
    /**
     * 排水量（m³）
     */
    private BigDecimal drainVolume;
    /**
     * 统计月份
     */
    private String recordMonth;

}
