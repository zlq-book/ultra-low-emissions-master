package com.park.biz.domain.entity.patrol;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 巡检任务管理对象 patrol_task
 *
 * @author yz
 * @date 2022-01-15
 */
@Data
@Accessors(chain = true)
@TableName("patrol_task")
public class PatrolTask extends BaseEntity {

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
     * 任务名称
     */
    private String taskName;
    /**
     * 任务编号
     */
    private String taskNo;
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
     * 任务情况:1.正常,2.异常
     */
    private Integer taskCondition;
    /**
     * 任务状态:1.正常,2.暂停
     */
    private Integer taskStatus;
    /**
     * 巡检状态:1.未巡检,2.巡检中,3.已巡检,4.已过期,5.超期未完成,6.已停检
     */
    private Integer patrolStatus;
    /**
     * 审核状态:1.未审核,2.通过,3.拒绝
     */
    private Integer verifyStatus;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;
    /**
     * 任务开始提醒短信(0未发送，1发送)
     */
    private Integer sendMessageBegin;
    /**
     * 备注
     */
    private String remark;
}
