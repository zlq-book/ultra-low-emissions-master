package com.park.biz.domain.bo.mobile;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("移动端-巡检-用户巡检任务点位入参")
public class PatrolUserTaskPointBo extends BaseEntity {

    @ApiModelProperty("巡检任务节点状态:1.未巡检,2.巡检中,3.已巡检,4.已过期,5.超期未完成,6.已停检")
    private Integer patrolTaskPointStatus;

    /**
     * 用户ID
     */
    private Long userId;

}
