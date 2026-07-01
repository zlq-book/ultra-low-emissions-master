package com.park.biz.domain.entity.standard;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;


/**
 * 污水零直排-水质标准表
 *
 * @author wanghailin
 * @date 2023-7-10
 */
@Data
@Accessors(chain = true)
@TableName("avg_water_quality_standards")
public class AvgWaterQualityStandards extends BaseEntity{
    /**  */
    @TableId(value = "id")
    @ApiModelProperty(name = "",notes = "null")
    private Integer id ;
    /** 水质类别 */
    @ApiModelProperty(name = "水质类别",notes = "")
    private String type ;
    /** 1类 */
    @ApiModelProperty(name = "1类",notes = "")
    private BigDecimal categoryOne ;
    /** 2类 */
    @ApiModelProperty(name = "2类",notes = "")
    private BigDecimal categoryTwo ;
    /** 3类 */
    @ApiModelProperty(name = "3类",notes = "")
    private BigDecimal categoryThree ;
    /** 4类 */
    @ApiModelProperty(name = "4类",notes = "")
    private BigDecimal categoryFour ;
    /** 5类 */
    @ApiModelProperty(name = "5类",notes = "")
    private BigDecimal categoryFive ;
    /** 比较类型：>=;/ <= */
    @ApiModelProperty(name = "比较类型：>= / <=",notes = "")
    private String compareTypes ;
    /** 单位 */
    @ApiModelProperty(name = "单位",notes = "")
    private String unit ;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
