package com.park.biz.domain.bo.emission;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;


@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("有组织排放设备管理")
public class LowOrganizedEmissionBo extends BaseEntity {


    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;

    /**
     * 生产治理环节
     */
    @ApiModelProperty(value = "生产治理环节")
    private String productionGovernanceProcess;

    /**
     * 设施名称
     */
    @ApiModelProperty(value = "设施名称")
    private String facilityName;

    /**
     * 《实施方案》及《技术指南》要求
     */
    @ApiModelProperty(value = "《实施方案》及《技术指南》要求")
    private String requirement;

    /**
     * 现状
     */
    @ApiModelProperty(value = "现状")
    private String currentStatus;

    /**
     * 设计参数
     */
    @ApiModelProperty(value = "设计参数")
    private String designParameter;

    /**
     * 照片
     */
    @ApiModelProperty(value = "照片")
    private String img;

}
