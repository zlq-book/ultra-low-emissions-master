package com.park.biz.domain.entity.patrol;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 巡检任务点位对象 patrol_task_point
 *
 * @author yz
 * @date 2022-01-15
 */
@Data
@Accessors(chain = true)
@TableName("patrol_task_point")
public class PatrolTaskPoint extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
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
     * 任务id
     */
    private Long taskId;
    /**
     * 任务名称
     */
    private String taskName;
    /**
     * 任务编号
     */
    private String taskNo;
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
     * 点位名称
     */
    private String pointName;
    /**
     * 点位位置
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
     * 任务开始时间
     */
    private Date startDate;
    /**
     * 任务结束时间
     */
    private Date endDate;
    /**
     * 任务类型:1.排班计划,2.临时计划
     */
    private Integer taskType;
    /**
     * 巡检公司id
     */
    private Long companyId;
    /**
     * 巡检公司
     */
    private String companyName;
    /**
     * 负责人员id
     */
    private Long principalId;
    /**
     * 负责人员名称
     */
    private String principalName;
    /**
     * 执行人员id(多个已,隔开)
     */
    private String executorIds;
    /**
     * 执行人员名称
     */
    private String executorNames;
    /**
     * 巡检任务节点状态:1.未巡检,2.巡检中,3.已巡检,4.已过期,5.超期未完成,6.已停检
     */
    private Integer patrolTaskPointStatus;
    /**
     * 实际执行人员id
     */
    private Long realExecutorId;
    /**
     * 实际执行人员名称
     */
    private String realExecutorName;
    /**
     * 巡检设施状态:1.正常,2.异常
     */
    private Integer patrolStatus;
    /**
     * 巡检描述
     */
    private String patrolRemark;
    /**
     * 巡检图片(多个已,隔开)
     */
    private String patrolImg;
    /**
     * 巡检时间
     */
    private Date patrolTime;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;

}
