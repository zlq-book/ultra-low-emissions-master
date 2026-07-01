package com.park.biz.domain.vo.emission;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.core.domain.BaseVo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;


@Data
@ApiModel("有组织排放视图对象")
@ExcelIgnoreUnannotated
public class LowOrganizedEmissionVo extends BaseVo {
    private static final long serialVersionUID = 1L;


    /**
     * id
     */
    @ApiModelProperty(value = "id")
    private Long id;

    /**
     * 生产治理环节
     */
    @ExcelProperty(value = "生产治理环节")
    @ApiModelProperty(value = "生产治理环节")
    private String productionGovernanceProcess;

    /**
     * 设施名称
     */
    @ExcelProperty(value = "设施名称")
    @ApiModelProperty(value = "设施名称")
    private String facilityName;

    /**
     * 《实施方案》及《技术指南》要求
     */
    @ExcelProperty(value = "《实施方案》及《技术指南》要求")
    @ApiModelProperty(value = "《实施方案》及《技术指南》要求")
    private String requirement;

    /**
     * 现状
     */
    @ExcelProperty(value = "现状")
    @ApiModelProperty(value = "现状")
    private String currentStatus;

    /**
     * 设计参数
     */
    @ExcelProperty(value = "设计参数")
    @ApiModelProperty(value = "设计参数")
    private String designParameter;

    /**
     * 照片
     */
    @ExcelProperty(value = "照片")
    @ApiModelProperty(value = "照片")
    private String img;
}
