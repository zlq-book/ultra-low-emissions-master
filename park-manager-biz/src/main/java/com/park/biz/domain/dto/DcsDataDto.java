package com.park.biz.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.influxdb.annotation.Column;
import org.influxdb.annotation.Measurement;
import org.influxdb.annotation.TimeColumn;

import java.time.Instant;

/**
 * @ClassName DcsDataDto
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/24 9:52
 * @Version 1.0
 */
@Data
@Measurement(name = "dcs_history_data")
@ApiModel("dcs数据对象")
public class DcsDataDto {

    @TimeColumn
    @Column(name = "time")
    @ApiModelProperty("时间")
    private Instant time;

    @Column(name = "timestamp")
    @ApiModelProperty("时间戳")
    private String timestamp;

    @Column(name = "work_unit")
    @ApiModelProperty("单元")
    private String work_unit;

    @Column(name = "type", tag = true)
    @ApiModelProperty("类型")
    private String type;

    @Column(name = "point")
    @ApiModelProperty("点位")
    private String point;

    @Column(name = "sensor_name", tag = true)
    @ApiModelProperty("变量名称")
    private String sensor_name;

    @Column(name = "sensor_code")
    @ApiModelProperty("变量代码")
    private String sensor_code;

    @Column(name = "alias", tag = true)
    @ApiModelProperty("别名")
    private String alias;

    @Column(name = "unit")
    @ApiModelProperty("单位")
    private String unit;

    @Column(name = "sensor_value")
    @ApiModelProperty("实时内容")
    private Double sensor_value;

    @Column(name = "create_time", tag = true)
    @ApiModelProperty("创建时间")
    private String create_time;
}
