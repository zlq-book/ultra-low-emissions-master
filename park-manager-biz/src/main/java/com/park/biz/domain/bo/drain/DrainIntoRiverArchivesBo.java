package com.park.biz.domain.bo.drain;

import java.math.BigDecimal;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 智慧排水-入河排口档案业务对象 drain_into_river_archives
 *
 * @author ruoyi
 * @date 2022-01-20
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("智慧排水-入河排口档案业务对象")
public class DrainIntoRiverArchivesBo extends BaseEntity {

    /**
     * 主建
     */
    @ApiModelProperty(value = "主建")
    private Long id;

    /**
     * 排口编号
     */
    @ApiModelProperty(value = "排口编号")
    private String drainSerial;

    /**
     * 排口名称
     */
    @ApiModelProperty(value = "排口名称")
    private String drainName;

    /**
     * 排放企业
     */
    @ApiModelProperty(value = "排放企业")
    private String drainCompany;

    /**
     * 排放企业ID
     */
    @ApiModelProperty(value = "排放企业ID")
    private Long drainCompanyId;

    /**
     * 排口类型:1.雨水排口,2.污水排口
     */
    @ApiModelProperty(value = "排口类型:1.雨水排口,2.污水排口")
    private Integer drainType;

    /**
     * 排口位置
     */
    @ApiModelProperty(value = "排口位置")
    private String drainLocation;

    /**
     * 排入水体名称
     */
    @ApiModelProperty(value = "排入水体名称")
    private String drainRiverName;

    /**
     * 排放方式
     */
    @ApiModelProperty(value = "排放方式")
    private Integer drainEmissionType;

    /**
     * 河道河长
     */
    @ApiModelProperty(value = "河道河长")
    private String riverLength;

    /**
     * 河长联系方式
     */
    @ApiModelProperty(value = "河长联系方式")
    private String riverManagerPhone;

    /**
     * 入河方式
     */
    @ApiModelProperty(value = "入河方式")
    private Integer intoRiverType;

    /**
     * 排口照片
     */
    @ApiModelProperty(value = "排口照片")
    private String drainPhoto;

    /**
     * 监控状态
     */
    @ApiModelProperty(value = "监控状态")
    private Integer monitorType;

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
     * 企业信用代码
     */
    private String companyCreditCode;


}
