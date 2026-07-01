package com.park.biz.domain.entity.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.experimental.Accessors;


/**
 * 企业排污信息对象 company_sewage
 *
 * @author park
 * @date 2022-01-04
 */
@Data
@Accessors(chain = true)
@TableName("company_sewage")
public class CompanySewage extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 企业id
     */
    private Long companyId;
    /**
     * 企业名称
     */
    private String companyName;
    /**
     * 产品id(多个用,分隔)
     */
    private String productId;
    /**
     * 产品名称(多个用,分隔)
     */
    private String productName;
    /**
     * 排放类型:1.废水废气,2.废水,3.废气
     */
    private Integer emissionType;
    /**
     * 排口数量
     */
    private Integer drainCount;
    /**
     * 特征排污因子
     */
    private String sewageFactor;
    /**
     * 监测方式:1.手工,2.在线
     */
    private Integer monitorWay;
    /**
     * 删除标志
     */
    @TableLogic
    private Long delFlag;

}
