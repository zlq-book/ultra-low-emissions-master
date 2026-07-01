package com.park.biz.domain.bo.drain;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("智慧排水-入河排口档案导入对象")
@ExcelIgnoreUnannotated
public class DrainIntoRiverArchivesImportBo {

	private static final long serialVersionUID = 1L;


    /**
     * 企业信用代码
     */
    @ExcelProperty(value = "企业信用代码")
    @ApiModelProperty("企业信用代码")
    private String companyCreditCode;

    /**
     * 排口编号
     */
	@ExcelProperty(value = "排口编号")
	@ApiModelProperty("排口编号")
    @NotNull(message = "排口编号不能为空")
	private String drainSerial;

    /**
     * 排口名称
     */
	@ExcelProperty(value = "排口名称")
	@ApiModelProperty("排口名称")
    @NotNull(message = "排口名称不能为空")
	private String drainName;

    /**
     * 排口类型:1.雨水排口,2.污水排口
     */
    @ExcelProperty(value = "排口类型:雨水排口,污水排口", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_smart_drain_drain_type")
	@ApiModelProperty("排口类型:1.雨水排口,2.污水排口")
    @NotNull(message = "排口类型不能为空")
	private Integer drainType;

    /**
     * 排口位置
     */
	@ExcelProperty(value = "排口位置")
	@ApiModelProperty("排口位置")
	private String drainLocation;

    /**
     * 经度
     */
    @ExcelProperty(value = "经度")
    @ApiModelProperty("经度")
    private BigDecimal lon;

    /**
     * 纬度
     */
    @ExcelProperty(value = "纬度")
    @ApiModelProperty("纬度")
    private BigDecimal lat;

    /**
     * 排入水体名称
     */
	@ExcelProperty(value = "排入水体名称")
	@ApiModelProperty("排入水体名称")
    @NotNull(message = "排入水体名称不能为空")
	private String drainRiverName;

    /**
     * 排放方式
     */
    @ExcelProperty(value = "排放方式:连续,间歇", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_smart_drain_drain_emission_type")
	@ApiModelProperty("排放方式")
	private Integer drainEmissionType;

    /**
     * 河道河长
     */
	@ExcelProperty(value = "河道河长")
	@ApiModelProperty("河道河长")
	private String riverLength;

    /**
     * 河长联系方式
     */
	@ExcelProperty(value = "河长联系方式")
	@ApiModelProperty("河长联系方式")
	private String riverManagerPhone;

    /**
     * 入河方式
     */
    @ExcelProperty(value = "入河方式:明渠,管道,泵站,涵闸,潜设,其他", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_smart_drain_into_river_type")
	@ApiModelProperty("入河方式")
	private Integer intoRiverType;

    /**
     * 监控状态
     */
    @ExcelProperty(value = "监控状态:在线监测,手工监测,无", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_smart_drain_monitor_type")
	@ApiModelProperty("监控状态")
	private Integer monitorType;


}
