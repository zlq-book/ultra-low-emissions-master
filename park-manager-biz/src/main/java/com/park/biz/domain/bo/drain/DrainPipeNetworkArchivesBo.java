package com.park.biz.domain.bo.drain;

import java.math.BigDecimal;

import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 智慧排水-管网档案业务对象 drain_pipe_network_archives
 *
 * @author yz
 * @date 2022-01-05
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("智慧排水-管网档案业务对象")
public class DrainPipeNetworkArchivesBo extends BaseEntity {

    /**
     * 主建
     */
    @ApiModelProperty(value = "主建")
    private Long id;

    /**
     * 管段ID
     */
    @ApiModelProperty(value = "管段ID")
    private String pipeSerial;

    /**
     * 管段编号
     */
    @ExcelProperty(value = "管段编号")
    private String pipeName;

    /**
     * 管网类型:1.雨水管网,2.污水管网
     */
    @ApiModelProperty(value = "管网类型:1.雨水管网,2.污水管网")
    private Integer pipeType;

    /**
     * 管径（DN ）
     */
    @ApiModelProperty(value = "管径（DN ）")
    private BigDecimal pipeDiameter;

    /**
     * 管段长度（m）
     */
    @ApiModelProperty(value = "管段长度（m）")
    private BigDecimal pipeLength;

    /**
     * 管材
     */
    @ApiModelProperty(value = "管材")
    private String pipeMaterial;

    /**
     * 标高（m）
     */
    @ApiModelProperty(value = "标高（m）")
    private String elevation;

    /**
     * CCTV检测信息
     */
    @ApiModelProperty(value = "CCTV检测信息")
    private String cctvDetectionInformation;

    /**
     * 经度
     */
    @ApiModelProperty(value = "经度")
    private BigDecimal lon;

    /**
     * 纬度
     */
    @ApiModelProperty(value = "纬度")
    private BigDecimal lat;

    /**
     * 末端经度
     */
    @ApiModelProperty("末端经度")
    private BigDecimal lonEnd;
    /**
     * 末端纬度
     */
    @ApiModelProperty("末端纬度")
    private BigDecimal latEnd;

    /**
     * 位置名称
     */
    @ApiModelProperty(value = "位置名称")
    private String locationName;

}
