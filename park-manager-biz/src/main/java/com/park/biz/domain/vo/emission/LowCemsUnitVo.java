package com.park.biz.domain.vo.emission;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName LowCemsUnitVo
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/29 10:47
 * @Version 1.0
 */
@Data
@ApiModel("超低排放-cems单位返参")
@ExcelIgnoreUnannotated
public class LowCemsUnitVo {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编码")
    private String code;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "单位")
    private String unit;
}
