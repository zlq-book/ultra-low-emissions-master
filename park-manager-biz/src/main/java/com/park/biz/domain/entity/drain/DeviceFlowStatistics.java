package com.park.biz.domain.entity.drain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 设备流量统计
 *
 * @author whl
 * @date 2024-12-5
 */
@Data
@Accessors(chain = true)
@TableName("device_flow_statistics")
public class DeviceFlowStatistics extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主建
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 设备id
     */
    private Long deviceId;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 企业id
     */
    private Long companyId;
    /**
     * 企业名称
     */
    private String companyName;
    /**
     * 当日累计流量
     */
    private Double totalRate;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;


}
