package com.park.biz.domain.bo.drain;

import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * @ClassName DrainRectificationRecordsBo
 * @Description 排口分级管理整改记录业务实体类
 * @Author fanxq
 * @Date 2024/9/11 15:32
 * @Version 1.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("排口分级管理整改记录业务实体类")
public class DrainRectificationRecordsBo extends BaseEntity {

    /**
     * 主建
     */
    @ApiModelProperty(value = "id")
    private Long id;
    /**
     * 问题id
     */
    @ApiModelProperty(value = "问题id")
    private Long drainProblemId;
    /**
     * 整改时间
     */
    @ApiModelProperty(value = "整改时间")
    private Date rectificationTime;
    /**
     * 整改措施
     */
    @ApiModelProperty(value = "整改措施")
    private String rectificationMeasures;
    /**
     * 整改状态(0否，1是)
     */
    @ApiModelProperty(value = "整改状态(0否，1是)")
    private Integer rectificationStatus;
    /**
     * 整改照片
     */
    @ApiModelProperty(value = "整改照片")
    private String rectificationPic;
}
