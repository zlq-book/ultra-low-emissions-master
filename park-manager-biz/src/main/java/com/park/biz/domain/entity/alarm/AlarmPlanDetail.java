package com.park.biz.domain.entity.alarm;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * @ClassName AlarmPlanDetail
 * @Description 预警计划详情实体类
 * @Author fanxq
 * @Date 2023/9/28 16:18
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("alarm_plan_detail")
public class AlarmPlanDetail{
    private static final long serialVersionUID = 1L;
    /**
     * 计划id
     */
    private Long planId;
    /**
     * 分组uuid
     */
    private String uuid;
    /**
     * 分组名称
     */
    private String groupName;
    /**
     * 分组排序
     */
    private Integer groupSort;
    /**
     * 预警消息
     */
    private String message;
    /**
     * 传感器所对应的设备id
     */
    private Long deviceId;
    /**
     * 传感器id
     */
    private Long sensorId;
    /**
     * 传感器名称
     */
    private String sensorName;
    /**
     * 预警类型（1.常规，2.变化）
     */
    private Integer alarmType;
    /**
     * 传感器编码
     */
    private String sensorCode;
    /**
     * 传感器预警值最小值
     */
    private BigDecimal sensorWarningMinValue;
    /**
     * 传感器预警值最大值
     */
    private BigDecimal sensorWarningMaxValue;
    /**
     * 传感器单位
     */
    private String sensorUnit;
    /**
     * 预警规则 1：等于 2：大于（包含） 3：大于（不包含） 4：小于（包含）5：小于（不包含） 6：介于之间（包含）7：介于之间（不包含）8：介于之外（包含）9：介于之外（不包含）
     */
    private Integer ruleType;
    /**
     * 预警规则内容
     */
    private String rule;
    /**
     * 是否与连续时间关联（0否，1是）
     */
    private Integer ifTime;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
