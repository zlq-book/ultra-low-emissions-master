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
 * 智慧排水-管网档案视图对象 drain_pipe_network_archives
 *
 * @author yz
 * @date 2022-01-05
 */
@Data
@ApiModel("智慧排水-管网档案视图对象")
@ExcelIgnoreUnannotated
public class DrainPipeNetworkArchivesVo {

	private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
	@ApiModelProperty("主建")
	private Long id;

    /**
     * 管段ID
     */
    @ExcelProperty(value = "管段ID")
    @ApiModelProperty("管段ID")
    private String pipeSerial;

    /**
     * 管段编号
     */
    @ExcelProperty(value = "管段编号")
    @ApiModelProperty(value = "管段编号")
    private String pipeName;

    /**
     * 管网类型:1.雨水管网,2.工业污水管网,3.生活污水管网,4.预处理厂管网
     */
	@ExcelProperty(value = "管网类型:1.雨水管网,2.工业污水管网,3.生活污水管网,4.预处理厂管网", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_smart_drain_pipe_type")
	@ApiModelProperty("管网类型:1.雨水管网,2.工业污水管网,3.生活污水管网,4.预处理厂管网")
	private Integer pipeType;

    /**
     * 管径（DN ）
     */
	@ExcelProperty(value = "管径")
	@ApiModelProperty("管径（DN ）")
	private BigDecimal pipeDiameter;

    /**
     * 管段长度（m）
     */
	@ExcelProperty(value = "管段长度")
	@ApiModelProperty("管段长度（m）")
	private BigDecimal pipeLength;

    /**
     * 管材
     */
	@ExcelProperty(value = "管材")
	@ApiModelProperty("管材")
	private String pipeMaterial;

    /**
     * 标高（m）
     */
	@ExcelProperty(value = "标高")
	@ApiModelProperty("标高（m）")
	private String elevation;

    /**
     * CCTV检测信息
     */
	@ApiModelProperty("CCTV检测信息")
	private String cctvDetectionInformation;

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
     * 末端经度
     */
    @ExcelProperty(value = "末端经度")
    @ApiModelProperty("末端经度")
    private BigDecimal lonEnd;
    /**
     * 末端纬度
     */
    @ExcelProperty(value = "末端纬度")
    @ApiModelProperty("末端纬度")
    private BigDecimal latEnd;

    /**
     * 位置名称
     */
	@ExcelProperty(value = "位置名称")
	@ApiModelProperty("位置名称")
	private String locationName;

	@ApiModelProperty("监测点位数量")
	private Long deviceCount;

	@ApiModelProperty("维护次数")
	private Long patrolCount;

	@ApiModelProperty("事件数量")
	private Long eventCount;


}
