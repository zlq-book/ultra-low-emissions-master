package com.park.biz.domain.entity.patrol;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;


/**
 * 巡检计划点位对象 patrol_plan_point
 *
 * @author yz
 * @date 2022-01-15
 */
@Data
@Accessors(chain = true)
@TableName("patrol_plan_point")
public class PatrolPlanPoint extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 巡检公司id
     */
    private Long companyId;
    /**
     * 巡检公司
     */
    private String companyName;
    /**
     * 计划id
     */
    private Long planId;
    /**
     * 计划名称
     */
    private String planName;
    /**
     * 计划编号
     */
    private String planNo;
    /**
     * 点位id
     */
    private Long pointId;
    /**
     * 点位类型
     */
    private Integer pointType;
    /**
     * 点位编号
     */
    private String pointNo;
    /**
     * 点位编号
     */
    private String pointName;
    /**
     * 点位编号
     */
    private String pointLocation;
    /**
     * 点位经度
     */
    private BigDecimal pointLongitude;
    /**
     * 点位纬度
     */
    private BigDecimal pointLatitude;

    /**
     * 点位末端经度
     */
    private BigDecimal pointLongitudeEnd;

    /**
     * 点位末端纬度
     */
    private BigDecimal pointLatitudeEnd;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;

}
