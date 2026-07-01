package com.park.biz.domain.bo.company;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 企业排污信息业务对象 company_sewage
 *
 * @author park
 * @date 2022-01-04
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业排污信息业务对象")
public class CompanySewageBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;

    /**
     * 企业id
     */
    @ApiModelProperty(value = "企业id")
    private Long companyId;

    /**
     * 企业名称
     */
    @ApiModelProperty(value = "企业名称")
    private String companyName;

    /**
     * 产品id(多个用,分隔)
     */
    @ApiModelProperty(value = "产品id(多个用,分隔)")
    private String productId;

    /**
     * 产品名称(多个用,分隔)
     */
    @ApiModelProperty(value = "产品名称(多个用,分隔)")
    private String productName;

    /**
     * 排放类型:1.废水废气,2.废水,3.废气
     */
    @ApiModelProperty(value = "排放类型:1.废水废气,2.废水,3.废气")
    private Integer emissionType;

    /**
     * 排口数量
     */
    @ApiModelProperty(value = "排口数量")
    private Integer drainCount;

    /**
     * 特征排污因子
     */
    @ApiModelProperty(value = "特征排污因子")
    private String sewageFactor;

    /**
     * 监测方式:1.手工,2.在线
     */
    @ApiModelProperty(value = "监测方式:1.手工,2.在线")
    private Integer monitorWay;

    /**
     * 企业信用代码
     */
    private String companyCreditCode;


}
