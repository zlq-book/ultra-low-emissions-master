package com.park.biz.domain.vo.cockpit;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName CockpitOverviewVo
 * @Description 驾驶舱概况视图对象
 * @Author fanxq
 * @Date 2023/10/11 9:31
 * @Version 1.0
 */
@Data
@ApiModel("驾驶舱概况视图对象")
@ExcelIgnoreUnannotated
public class CockpitOverviewVo {
    private static final long serialVersionUID = 1L;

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
