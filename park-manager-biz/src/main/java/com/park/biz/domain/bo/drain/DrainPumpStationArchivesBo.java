package com.park.biz.domain.bo.drain;

import java.math.BigDecimal;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 智慧排水-泵站档案业务对象 drain_pump_station_archives
 *
 * @author yz
 * @date 2022-01-05
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("智慧排水-泵站档案业务对象")
public class DrainPumpStationArchivesBo extends BaseEntity {

    /**
     * 主建
     */
    @ApiModelProperty(value = "主建", required = true)
    private Long id;

    /**
     * 泵站编号
     */
    @ApiModelProperty("泵站编号")
    private String pumpStationSerial;

    /**
     * 泵站名称
     */
    @ApiModelProperty(value = "泵站名称", required = true)
    private String pumpStationName;

    /**
     * 泵站类别
     */
    @ApiModelProperty(value = "泵站类别", required = true)
    private Long pumpStationType;

    /**
     * 水泵数量
     */
    @ApiModelProperty(value = "水泵数量", required = true)
    private Long waterPumpCount;

    /**
     * 水泵型号
     */
    @ApiModelProperty(value = "水泵型号", required = true)
    private String waterPumpType;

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
