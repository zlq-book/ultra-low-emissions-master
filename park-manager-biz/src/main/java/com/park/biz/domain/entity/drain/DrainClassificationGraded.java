package com.park.biz.domain.entity.drain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @ClassName DrainClassificationGraded
 * @Description 评价列表实体类
 * @Author fanxq
 * @Date 2024/9/18 9:43
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("drain_classification_graded")
public class DrainClassificationGraded extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 排口id
     */
    private Long drainId;
    /**
     * 排口编号
     */
    private String drainSerial;
    /**
     * 排口名称
     */
    private String drainName;
    /**
     * 评价等级（1红码，2黄码，3绿码）
     */
    private Integer ratingLevel;
    /**
     * 总分
     */
    private Integer totalScore;
    /**
     * 是否存着否决指标(0否，1是)
     */
    private Integer isVetoIndicators;
    /**
     * 问题发现得分
     */
    private Integer problemDiscoveryScore;
    /**
     * 智能监控得分
     */
    private Integer intelligentMonitorScore;
    /**
     * 规范建设得分
     */
    private Integer standardizedConstructionScore;
    /**
     * 码的已持续时间
     */
    private String lastedTime;
    /**
     * 是否历史数据（0最新，1历史）
     */
    private Integer isHistroy;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
