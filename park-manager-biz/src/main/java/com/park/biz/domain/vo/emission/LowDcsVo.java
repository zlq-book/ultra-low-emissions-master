package com.park.biz.domain.vo.emission;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName LowDcsVo
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/22 15:30
 * @Version 1.0
 */
@Data
@ApiModel("dcs变量视图对象")
@ExcelIgnoreUnannotated
public class LowDcsVo {
    private static final long serialVersionUID = 1L;
    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;
    /**
     * 单元(1.炉前储存单元;2.垃圾焚烧单元;3.烟气净化单元)
     */
    @ApiModelProperty(value = "单元(1.炉前储存单元;2.垃圾焚烧单元;3.烟气净化单元)")
    @ExcelProperty(value = "单元", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "low_dcs_work_unit")
    private Integer workUnit;
    /**
     * 类型(1.炉前垃圾给料系统 ;2.焚烧工况;3.炉膛温度;4.炉膛压力、氧含量;5.一次风系统;6.二次风系统;7.余热锅炉系统;8.除尘;9.半干法/干法脱硫脱酸系统;10.湿法脱硫脱酸系统;11.SNCR脱硝;12.SCR脱硝;13.重金属及二噁英类治理;14.非正常工况除臭)
     */
    @ApiModelProperty(value = "类型(1.炉前垃圾给料系统 ;2.焚烧工况;3.炉膛温度;4.炉膛压力、氧含量;5.一次风系统;6.二次风系统;7.余热锅炉系统;8.除尘;9.半干法/干法脱硫脱酸系统;10.湿法脱硫脱酸系统;11.SNCR脱硝;12.SCR脱硝;13.重金属及二噁英类治理;14.非正常工况除臭)")
    @ExcelProperty(value = "类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "low_dcs_type")
    private Integer type;
    /**
     * 点位(1.1#炉；2.2#炉；3.3#炉；4.4#炉；5.5#炉)
     */
    @ApiModelProperty(value = "点位")
    @ExcelProperty(value = "点位", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "low_dcs_point")
    private Integer point;
    /**
     * 变量名称
     */
    @ApiModelProperty(value = "变量名称")
    @ExcelProperty(value = "名称")
    private String sensorName;
    /**
     * 变量代码
     */
    @ApiModelProperty(value = "变量代码")
    private String sensorCode;
    /**
     * 单位
     */
    @ApiModelProperty(value = "单位")
    @ExcelProperty(value = "单位")
    private String unit;
    /**
     * 实时内容
     */
    @ApiModelProperty(value = "实时内容")
    @ExcelProperty(value = "实时数据")
    private String sensorValue;
    /**
     * 数据类型(1dcs;2cems)
     */
    @ApiModelProperty(value = "数据类型(1dcs;2cems)")
    private Integer dataType;
    /**
     * 别名
     */
    @ApiModelProperty(value = "别名")
    private String alias;
}
