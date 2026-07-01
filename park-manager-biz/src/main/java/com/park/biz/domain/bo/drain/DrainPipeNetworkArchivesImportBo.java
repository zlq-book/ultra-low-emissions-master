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
@ApiModel("智慧排水-管网档案导入对象")
@ExcelIgnoreUnannotated
public class DrainPipeNetworkArchivesImportBo {

	private static final long serialVersionUID = 1L;

    /**
     * 管段ID
     */
    @ExcelProperty(value = "管段ID")
    @ApiModelProperty("管段ID")
    @NotNull(message = "管段ID不能为空")
    private String pipeSerial;

    /**
     * 管段编号
     */
    @ExcelProperty(value = "管段编号")
    @ApiModelProperty(value = "管段编号")
    @NotNull(message = "管段编号不能为空")
    private String pipeName;

    /**
     * 管网类型:1.雨水管网,2.污水管网
     */
	@ExcelProperty(value = "管网类型:雨水管网,污水管网", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_smart_drain_pipe_type")
	@ApiModelProperty("管网类型:1.雨水管网,2.污水管网")
    @NotNull(message = "管网类型不能为空")
	private Integer pipeType;

    /**
     * 管径（DN ）
     */
	@ExcelProperty(value = "管径")
	@ApiModelProperty("管径（DN ）")
    @NotNull(message = "管径不能为空")
	private BigDecimal pipeDiameter;

    /**
     * 管段长度（m）
     */
	@ExcelProperty(value = "管段长度")
	@ApiModelProperty("管段长度（m）")
    @NotNull(message = "管段长度不能为空")
	private BigDecimal pipeLength;

    /**
     * 管材
     */
	@ExcelProperty(value = "管材")
	@ApiModelProperty("管材")
    @NotNull(message = "管材不能为空")
	private String pipeMaterial;

    /**
     * 标高（m）
     */
	@ExcelProperty(value = "标高")
	@ApiModelProperty("标高（m）")
    @NotNull(message = "标高不能为空")
	private String elevation;

    /**
     * 经度
     */
	@ExcelProperty(value = "开端经度")
	@ApiModelProperty("开端经度")
    @NotNull(message = "开端经度不能为空")
	private BigDecimal lon;

    /**
     * 纬度
     */
	@ExcelProperty(value = "开端纬度")
	@ApiModelProperty("开端纬度")
    @NotNull(message = "开端纬度不能为空")
	private BigDecimal lat;
    /**
     * 末端经度
     */
    @ExcelProperty(value = "末端经度")
    @ApiModelProperty("末端经度")
    @NotNull(message = "末端经度不能为空")
    private BigDecimal lonEnd;
    /**
     * 末端纬度
     */
    @ExcelProperty(value = "末端纬度")
    @ApiModelProperty("末端纬度")
    @NotNull(message = "末端纬度不能为空")
    private BigDecimal latEnd;

    /**
     * 位置名称
     */
	@ExcelProperty(value = "位置名称")
	@ApiModelProperty("位置名称")
	private String locationName;

}
