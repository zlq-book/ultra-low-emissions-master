package com.park.biz.domain.entity.emission;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.park.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.experimental.Accessors;


@Data
@Accessors(chain = true)
@TableName("low_organized_emission_equipment")
public class LowOrganizedEmission extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 生产治理环节
     */
    private String productionGovernanceProcess;

    /**
     * 设施名称
     */
    private String facilityName;

    /**
     * 《实施方案》及《技术指南》要求
     */
    private String requirement;

    /**
     * 现状
     */
    private String currentStatus;

    /**
     * 设计参数
     */
    private String designParameter;

    /**
     * 照片
     */
    private String img;

    @TableLogic
    private Integer delFlag;

}
