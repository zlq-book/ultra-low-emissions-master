package com.park.biz.domain.bo.company;

import com.park.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 企业生产信息业务对象 company_product
 *
 * @author park
 * @date 2022-01-04
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业生产信息业务对象")
public class CompanyProductBo extends BaseEntity {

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
     * 产品名称
     */
    @ApiModelProperty(value = "产品名称")
    private String productName;

    /**
     * 产线数量
     */
    @ApiModelProperty(value = "产线数量")
    private Integer productionLineCount;

    /**
     * 生产规模
     */
    @ApiModelProperty(value = "生产规模")
    private String productionScale;

    /**
     * 原辅材料名称
     */
    @ApiModelProperty(value = "原辅材料名称")
    private String materialName;

    /**
     * 工艺流程图
     */
    @ApiModelProperty(value = "工艺流程图")
    private String flowFile;

    /**
     * 企业信用代码
     */
    private String companyCreditCode;


}
