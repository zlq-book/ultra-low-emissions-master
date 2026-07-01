package com.park.biz.domain.entity.patrol;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;


/**
 * 巡检公司人员对象 patrol_staff
 *
 * @author yz
 * @date 2022-01-15
 */
@Data
@Accessors(chain = true)
@TableName("patrol_staff")
public class PatrolStaff extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 巡检公司id
     */
    private Long patrolCompanyId;
    /**
     * 巡检公司名称
     */
    private String patrolCompanyName;
    /**
     * 关联企业id
     */
    private Long companyId;
    /**
     * 人员类型:1.管理员,2.巡检人员
     */
    private Integer staffType;
    /**
     * 系统用户id
     */
    private Long sysUserId;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;

}
