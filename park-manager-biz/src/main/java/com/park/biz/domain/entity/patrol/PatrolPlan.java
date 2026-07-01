package com.park.biz.domain.entity.patrol;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 巡检计划管理对象 patrol_plan
 *
 * @author yz
 * @date 2022-01-15
 */
@Data
@Accessors(chain = true)
@TableName("patrol_plan")
public class PatrolPlan extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 计划名称
     */
    private String planName;
    /**
     * 计划编号
     */
    private String planNo;
    /**
     * 计划类型:1.排班计划,2.临时计划
     */
    private Integer planType;
    /**
     * 巡检类型:1.环保设施,2.排水设施,3.监控设备
     */
    private Integer patrolType;
    /**
     * 巡检频率:1.日检,2.周检,3.月检,4.次检
     */
    private Integer patrolRate;
    /**
     * 计划开始时间
     */
    private Date startDate;
    /**
     * 计划结束时间
     */
    private Date endDate;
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
     * 执行人员名称(多个已,隔开)
     */
    private String executorNames;
    /**
     * 计划状态:1.正常,2.暂停
     */
    private Integer planStatus;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;

}
