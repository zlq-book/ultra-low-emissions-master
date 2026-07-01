package com.park.biz.domain.bo.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @ClassName CompanyTraceabilityBo
 * @Description TODO
 * @Author fanxq
 * @Date 2024/6/6 15:02
 * @Version 1.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业溯源对象")
public class CompanyTraceabilityBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;

    /**
     * 设备id
     */
    @ApiModelProperty("设备id")
    private Long deviceId;

    /**
     * 设备名称
     */
    @ApiModelProperty("设备名称")
    private String deviceName;

    /**
     * 关联id(设备id或者企业id)
     */
    @ApiModelProperty("关联id")
    private Long relationId;

    /**
     * 关联名称
     */
    @ApiModelProperty("关联名称")
    private String relationName;

    /**
     * 类型(1设备,2企业)
     */
    @ApiModelProperty("类型(1设备,2企业)")
    private Integer type;

    /**
     * 等级
     */
    @ApiModelProperty("等级")
    private Integer level;
}
