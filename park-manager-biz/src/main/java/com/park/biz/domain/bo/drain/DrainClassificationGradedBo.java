package com.park.biz.domain.bo.drain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @ClassName DrainClassificationGradedBo
 * @Description 评价列表业务实体类
 * @Author fanxq
 * @Date 2024/9/18 9:52
 * @Version 1.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("评价列表业务实体类")
public class DrainClassificationGradedBo extends BaseEntity {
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
    @ApiModelProperty(value = "排口名称")
    private String drainName;
    /**
     * 评价等级（1红码，2黄码，3绿码）
     */
    @ApiModelProperty(value = "评价等级（1红码，2黄码，3绿码）")
    private Integer ratingLevel;
    /**
     * 总分
     */
    @ApiModelProperty(value = "总分")
    private Integer totalScore;
    /**
     * 是否存着否决指标(0否，1是)
     */
    @ApiModelProperty(value = "是否存着否决指标(0否，1是)")
    private Integer isVetoIndicators;
    /**
     * 问题发现得分
     */
    @ApiModelProperty(value = "问题发现得分")
    private Integer problemDiscoveryScore;
    /**
     * 智能监控得分
     */
    @ApiModelProperty(value = "智能监控得分")
    private Integer intelligentMonitorScore;
    /**
     * 规范建设得分
     */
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
}
