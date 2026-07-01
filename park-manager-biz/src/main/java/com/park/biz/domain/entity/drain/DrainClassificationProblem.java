package com.park.biz.domain.entity.drain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * @ClassName DrainClassificationProblem
 * @Description 排口分级管理问题实体类
 * @Author fanxq
 * @Date 2024/9/9 14:53
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("drain_classification_problem")
public class DrainClassificationProblem extends BaseEntity {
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
     * 类型(1.否决指标；2.问题发现；3.规范建设)
     */
    private Integer type;
    /**
     * 问题发现时间
     */
    private Date problemTime;
    /**
     * 问题类型(1.中央督办；2.省级督办；3.市级督办；4.上级整治任务；5.河湖长日常巡查；6.标识牌破损；7.标识牌信息缺失；8.排口未备案；9.排口档案信息不全；10.标识标牌未设置)
     */
    private Integer problemType;
    /**
     * 问题描述
     */
    private String problemDescription;
    /**
     * 计划整改时间
     */
    private Date plannedRectificationTime;
    /**
     * 实际整改时间
     */
    private Date actualRectificationTime;
    /**
     * 问题照片
     */
    private String problemPic;
    /**
     * 是否整改完成(0否，1是)
     */
    private Integer isComplete;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
