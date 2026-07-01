package com.park.biz.domain.entity.patrol;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;


/**
 * 巡检公司管理对象 patrol_company
 *
 * @author yz
 * @date 2022-01-15
 */
@Data
@Accessors(chain = true)
@TableName("patrol_company")
public class PatrolCompany extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 公司编号
     */
    private String companyNo;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 负责人id
     */
    private Long principalId;
    /**
     * 负责人名称
     */
    private String principalName;
    /**
     * 关联企业id
     */
    private Long companyId;
    /**
     * 数据来源:1.手工录入,2.企业数据同步
     */
    private Integer dataSource;
    /**
     * 巡检类型:1.环保设施,2.排水设施,3.监控设备
     */
    private Integer patrolType;
    /**
     * 委托部门id
     */
    private Long trustDeptId;
    /**
     * 委托部门名称
     */
    private String trustDeptName;
    /**
     * 是否冻结:0.否,1.是
     */
    private Integer isFreeze;
    /**
     * 删除标志
     */
    @TableLogic
    private Integer delFlag;

}
