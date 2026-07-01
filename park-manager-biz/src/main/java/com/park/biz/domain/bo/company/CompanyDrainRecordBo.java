package com.park.biz.domain.bo.company;

import java.math.BigDecimal;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 企业排水量业务对象 company_drain_record
 *
 * @author park
 * @date 2022-01-04
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业排水量业务对象")
public class CompanyDrainRecordBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;

    /**
     * 企业id
     */
    @ApiModelProperty(value = "企业id")
    private Long companyId;

    /**
     * 企业名称
     */
    @ApiModelProperty(value = "企业名称")
    private String companyName;

    /**
     * 数据来源:1.手工填报,2.设备监测
     */
    @ApiModelProperty(value = "数据来源:1.手工填报,2.设备监测")
    private Integer dataSource;
    /**
     * 水量（m³）
     */
    @ApiModelProperty(value = "水量（m³）")
    private BigDecimal waterVolume;

    /**
     * 最小水量（m³）
     */
    @ApiModelProperty(value = "水量（m³）")
    private BigDecimal waterVolumeMin;

    /**
     * 最大水量（m³）
     */
    @ApiModelProperty(value = "水量（m³）")
    private BigDecimal waterVolumeMax;

    /**
     * 统计月份
     */
    @ApiModelProperty(value = "统计月份")
    private String recordMonth;

    /**
     * 企业信用代码
     */
    private String companyCreditCode;


}
