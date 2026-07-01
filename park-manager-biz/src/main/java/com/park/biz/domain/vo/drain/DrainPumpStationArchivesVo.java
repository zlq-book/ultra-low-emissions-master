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
 * 智慧排水-泵站档案视图对象 drain_pump_station_archives
 *
 * @author yz
 * @date 2022-01-05
 */
@Data
@ApiModel("智慧排水-泵站档案视图对象")
@ExcelIgnoreUnannotated
public class DrainPumpStationArchivesVo {

	private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
	@ApiModelProperty("主建")
	private Long id;

    /**
     * 泵站编号
     */
    @ExcelProperty(value = "泵站编号")
    @ApiModelProperty("泵站编号")
    private String pumpStationSerial;

    /**
     * 泵站名称
     */
	@ExcelProperty(value = "泵站名称")
	@ApiModelProperty("泵站名称")
	private String pumpStationName;

    /**
     * 泵站类别
     */
    @ExcelProperty(value = "泵站类别:雨水泵站,污水泵站", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_smart_drain_pump_station_type")
	@ApiModelProperty("泵站类别")
	private Long pumpStationType;

    /**
     * 水泵数量
     */
	@ExcelProperty(value = "水泵数量")
	@ApiModelProperty("水泵数量")
	private Long waterPumpCount;

    /**
     * 水泵型号
     */
	@ExcelProperty(value = "水泵型号")
	@ApiModelProperty("水泵型号")
	private String waterPumpType;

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
