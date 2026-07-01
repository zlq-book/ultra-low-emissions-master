package com.park.biz.domain.vo.drain;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import com.park.common.core.domain.BaseVo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * 智慧排水-设备关联视图对象 drain_device_relation
 *
 * @author yz
 * @date 2022-02-14
 */
@Data
@ApiModel("智慧排水-设备关联视图对象")
@ExcelIgnoreUnannotated
public class DrainDeviceRelationVo extends BaseVo {

	private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
	@ExcelProperty(value = "主建")
	@ApiModelProperty("主建")
	private Long id;

    /**
     * 关联类型:1.企业,2.管网档案,3.入河排口档案,4.雨污井档案,5.泵站档案
     */
    @ExcelProperty(value = "关联类型:1.企业,2.管网档案,3.入河排口档案,4.雨污井档案,5.泵站档案", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_device_relation_type")
	@ApiModelProperty("关联类型:1.企业,2.管网档案,3.入河排口档案,4.雨污井档案,5.泵站档案")
	private Integer relationType;

    /**
     * 设备id
     */
	@ExcelProperty(value = "设备id")
	@ApiModelProperty("设备id")
	private Long deviceId;

    /**
     * 设备类型
     */
    @ExcelProperty(value = "设备类型")
    @ApiModelProperty("设备类型")
    private Integer deviceType;

    /**
     * 关联目标id
     */
	@ExcelProperty(value = "关联目标id")
	@ApiModelProperty("关联目标id")
	private Long targetId;

    /**
     * 关联目标编号
     */
	@ExcelProperty(value = "关联目标编号")
	@ApiModelProperty("关联目标编号")
	private String targetNo;

    /**
     * 关联目标名称
     */
    @ExcelProperty(value = "关联目标名称")
    @ApiModelProperty("关联目标名称")
    private String targetName;


}
