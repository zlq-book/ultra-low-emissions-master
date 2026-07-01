package com.park.biz.domain.entity.alarm;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @ClassName AlarmPlan
 * @Description 预警计划实体类
 * @Author fanxq
 * @Date 2023/9/27 16:18
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("alarm_plan")
public class AlarmPlan extends BaseEntity {
    private static final long serialVersionUID = 1L;
    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 预警计划名称
     */
    private String planName;
    /**
     * 设备id
     */
    private Long deviceId;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 设备类型：0雨水管网监控 1雨排口控制 2污水管网监控 3水质监控
     */
    private Integer deviceType;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
