package com.park.biz.domain.bo.emission;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 *
 *
 */
@Data
@NoArgsConstructor
@ApiModel("有组织排放导入对象")
public class LowOrganizedEmissionImportBo  {
    private static final long serialVersionUID = 1L;

    /**
     * 生产治理环节
     */
    @ExcelProperty(value = "生产治理环节")
    @NotNull(message = "生产治理环节内容不能为空")
    @ApiModelProperty(value = "生产治理环节")
    private String productionGovernanceProcess;

    /**
     * 设施名称
     */
    @ExcelProperty(value = "设施名称")
    @NotNull(message = "设施名称内容不能为空")
    @ApiModelProperty(value = "设施名称")
    private String facilityName;

    /**
     * 《实施方案》及《技术指南》要求
     */
    @ExcelProperty(value = "《实施方案》及《技术指南》要求")
    @NotNull(message = "《实施方案》及《技术指南》要求内容不能为空")
    @ApiModelProperty(value = "《实施方案》及《技术指南》要求")
    private String requirement;

    /**
     * 现状
     */
    @ExcelProperty(value = "现状")
    @NotNull(message = "现状内容不能为空")
    @ApiModelProperty(value = "现状")
    private String currentStatus;

    /**
     * 设计参数
     */
    @ExcelProperty(value = "设计参数")
    @NotNull(message = "设计参数内容不能为空")
    @ApiModelProperty(value = "设计参数")
    private String designParameter;
}
