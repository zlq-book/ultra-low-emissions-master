package com.park.biz.domain.vo.drain;

import java.math.BigDecimal;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 智慧排水-雨污井档案视图对象 drain_rain_sewage_well_archives
 *
 * @author yz
 * @date 2022-01-05
 */
@Data
@ApiModel("智慧排水-雨污井档案视图对象")
@ExcelIgnoreUnannotated
public class DrainRainSewageWellArchivesVo {

	private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
	@ApiModelProperty("主建")
	private Long id;

    /**
     * 窨井ID
     */
    @ExcelProperty(value = "窨井ID")
    @ApiModelProperty("窨井ID")
    private String wellSerial;

    /**
     * 窨井名称
     */
	@ExcelProperty(value = "窨井名称")
	@ApiModelProperty("窨井名称")
	private String wellName;

    /**
     * 窨井类别
     */
    @ExcelProperty(value = "窨井类别:雨水井,污水井", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_smart_drain_well_type")
	@ApiModelProperty("窨井类别")
	private Integer wellType;

    /**
     * 窨井材质
     */
	@ExcelProperty(value = "窨井材质")
	@ApiModelProperty("窨井材质")
	private String wellMaterial;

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
     * 位置名称
     */
	@ExcelProperty(value = "位置名称")
	@ApiModelProperty("位置名称")
	private String locationName;


}
