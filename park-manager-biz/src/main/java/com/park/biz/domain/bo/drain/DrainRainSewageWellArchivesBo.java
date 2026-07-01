package com.park.biz.domain.bo.drain;

import java.math.BigDecimal;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 智慧排水-雨污井档案业务对象 drain_rain_sewage_well_archives
 *
 * @author yz
 * @date 2022-01-05
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("智慧排水-雨污井档案业务对象")
public class DrainRainSewageWellArchivesBo extends BaseEntity {

    /**
     * 主建
     */
    @ApiModelProperty(value = "主建", required = true)
    private Long id;

    /**
     * 窨井ID
     */
    @ApiModelProperty(value = "窨井ID")
    private String wellSerial;

    /**
     * 窨井名称
     */
    @ApiModelProperty(value = "窨井名称", required = true)
    private String wellName;

    /**
     * 窨井类别
     */
    @ApiModelProperty(value = "窨井类别", required = true)
    private Integer wellType;

    /**
     * 窨井材质
     */
    @ApiModelProperty(value = "窨井材质", required = true)
    private String wellMaterial;

    /**
     * 经度
     */
    @ApiModelProperty(value = "经度", required = true)
    private BigDecimal lon;

    /**
     * 纬度
     */
    @ApiModelProperty(value = "纬度", required = true)
    private BigDecimal lat;

    /**
     * 位置名称
     */
    @ApiModelProperty(value = "位置名称", required = true)
    private String locationName;


}
