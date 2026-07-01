package com.park.biz.domain.entity.drain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import io.swagger.models.auth.In;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * @ClassName DrainClassificationAlarm
 * @Description 智能监控实体类
 * @Author fanxq
 * @Date 2024/9/12 16:15
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@TableName("drain_classification_alarm")
public class DrainClassificationAlarm extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 报警信息id
     */
    private Long alarmId;
    /**
     * 设备类型
     */
    private Integer deviceType;
    /**
     * 设备id
     */
    private Long deviceId;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 排口id
     */
    private Long drainId;
    /**
     * 排口名称
     */
    private String drainName;
    /**
     * 报警内容
     */
    private String alarmContent;
    /**
     * 上报时间
     */
    private Date reportTime;
    /**
     * 确认时间
     */
    private Date affirmTime;
    /**
     * 是否确认(0否，1是)
     */
    private Integer isConfirm;
    /**
     * 信息状态
     * 1:待处置，2：误报，3：处置中：4：已完成
     */
    private Long state;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;
}
