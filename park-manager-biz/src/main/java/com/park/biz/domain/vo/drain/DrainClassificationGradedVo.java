package com.park.biz.domain.vo.drain;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName DrainClassificationGradedVo
 * @Description 评价列表视图对象
 * @Author fanxq
 * @Date 2024/9/18 10:05
 * @Version 1.0
 */
@Data
@ApiModel("评价列表视图对象")
@ExcelIgnoreUnannotated
public class DrainClassificationGradedVo {
    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @ApiModelProperty(value = "id")
    private Long id;
    /**
     * 排口id
     */
    @ApiModelProperty(value = "排口id")
    private Long drainId;
    /**
     * 排口编号
     */
    @ApiModelProperty(value = "排口编号")
    private String drainSerial;
    /**
     * 排口名称
     */
    @ExcelProperty(value = "排口名称")
    @ApiModelProperty(value = "排口名称")
    private String drainName;
    /**
     * 评价等级（1红码，2黄码，3绿码）
     */
    @ExcelProperty(value = "评价等级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_drain_rating_level")
    @ApiModelProperty(value = "评价等级（1红码，2黄码，3绿码）")
    private Integer ratingLevel;
    /**
     * 总分
     */
    @ExcelProperty(value = "总分")
    @ApiModelProperty(value = "总分")
    private Integer totalScore;
    /**
     * 是否存着否决指标(0否，1是)
     */
    @ExcelProperty(value = "否决指标", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_drain_veto_indicator")
    @ApiModelProperty(value = "是否存着否决指标(0否，1是)")
    private Integer isVetoIndicators;
    /**
     * 问题发现得分
     */
    @ExcelProperty(value = "问题发现(60)")
    @ApiModelProperty(value = "问题发现得分")
    private Integer problemDiscoveryScore;
    /**
     * 智能监控得分
     */
    @ExcelProperty(value = "智能监控(10)")
    @ApiModelProperty(value = "智能监控得分")
    private Integer intelligentMonitorScore;
    /**
     * 规范建设得分
     */
    @ExcelProperty(value = "规范建设(30)")
    @ApiModelProperty(value = "规范建设得分")
    private Integer standardizedConstructionScore;
    /**
     * 码的已持续时间
     */
    @ApiModelProperty(value = "码的已持续时间")
    private String lastedTime;
    /**
     * 是否历史数据（0最新，1历史）
     */
    @ApiModelProperty(value = "是否历史数据（0最新，1历史）")
    private Integer isHistroy;
    /**
     * 创建时间
     */
    @ExcelProperty(value = "更新时间")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;
}
