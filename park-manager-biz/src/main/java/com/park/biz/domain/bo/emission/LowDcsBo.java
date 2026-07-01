package com.park.biz.domain.bo.emission;

import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @ClassName LowDcsBo
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/22 11:14
 * @Version 1.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("dcs变量业务实体类")
public class LowDcsBo extends BaseEntity {
    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;
    /**
     * 单元(1.炉前储存单元;2.垃圾焚烧单元;3.烟气净化单元)
     */
    @ApiModelProperty(value = "单元(1.炉前储存单元;2.垃圾焚烧单元;3.烟气净化单元)")
    private Integer workUnit;
    /**
     * 类型(1.炉前垃圾给料系统 ;2.焚烧工况;3.炉膛温度;4.炉膛压力、氧含量;5.一次风系统;6.二次风系统;7.余热锅炉系统;8.除尘;9.半干法/干法脱硫脱酸系统;10.湿法脱硫脱酸系统;11.SNCR脱硝;12.SCR脱硝;13.重金属及二噁英类治理;14.非正常工况除臭)
     */
    @ApiModelProperty(value = "类型(1.炉前垃圾给料系统 ;2.焚烧工况;3.炉膛温度;4.炉膛压力、氧含量;5.一次风系统;6.二次风系统;7.余热锅炉系统;8.除尘;9.半干法/干法脱硫脱酸系统;10.湿法脱硫脱酸系统;11.SNCR脱硝;12.SCR脱硝;13.重金属及二噁英类治理;14.非正常工况除臭)")
    private Integer type;
    /**
     * 点位(1.1#炉；2.2#炉；3.3#炉；4.4#炉；5.5#炉)
     */
    @ApiModelProperty(value = "点位(1.1#炉；2.2#炉；3.3#炉；4.4#炉；5.5#炉)")
    private Integer point;
    /**
     * 变量名称
     */
    @ApiModelProperty(value = "变量名称")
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
    private String unit;
    /**
     * 实时内容
     */
    @ApiModelProperty(value = "实时内容")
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
    /**
     * 查询类型：1实时2历史,3小时均值,4日均值,5月均值
     */
    @ApiModelProperty(value = "查询类型：1实时2历史,3小时均值,4日均值,5月均值")
    private Integer searchType;
}
