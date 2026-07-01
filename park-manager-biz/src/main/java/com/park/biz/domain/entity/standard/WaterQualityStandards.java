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
 * 水质标准表(静态展示)
 *
 * @author wanghailin
 * @date 2024-8-2
 */
@Data
@Accessors(chain = true)
@TableName("water_quality_standards")
public class WaterQualityStandards extends BaseEntity{
    /**  */
    @TableId(value = "id")
    @ApiModelProperty(name = "",notes = "null")
    private Integer id ;
    /** 水质类别 */
    @ApiModelProperty(name = "水质类别",notes = "")
    private String type ;
    /** 备注 */
    @ApiModelProperty(name = "备注",notes = "")
    private String notes ;
    /** 1类 */
    @ApiModelProperty(name = "1类",notes = "")
    private String categoryOne ;
    /** 2类 */
    @ApiModelProperty(name = "2类",notes = "")
    private String categoryTwo ;
    /** 3类 */
    @ApiModelProperty(name = "3类",notes = "")
    private String categoryThree ;
    /** 4类 */
    @ApiModelProperty(name = "4类",notes = "")
    private String categoryFour ;
    /** 5类 */
    @ApiModelProperty(name = "5类",notes = "")
    private String categoryFive ;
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
