package com.park.biz.domain.bo.cockpit;

import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @ClassName CockpitOverviewBo
 * @Description 驾驶舱概况业务实体类
 * @Author fanxq
 * @Date 2023/10/10 16:50
 * @Version 1.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("驾驶舱概况业务实体类")
public class CockpitOverviewBo extends BaseEntity {
    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;
    /**
     * 类型（1园区概况；2河道概况；3河道治理）
     */
    @ApiModelProperty(value = "类型（1园区概况；2河道概况；3生态修复）")
    private Integer type;
    /**
     * 标题
     */
    @ApiModelProperty(value = "标题")
    private String title;
    /**
     * 内容
     */
    @ApiModelProperty(value = "内容")
    private String content;
    /**
     * 图片
     */
    @ApiModelProperty(value = "图片")
    private String cockpitImg;
}
