package com.park.biz.domain.bo.company;

import java.math.BigDecimal;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.park.common.core.domain.BaseEntity;
import com.park.common.core.validate.AddGroup;
import com.park.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 企业水平衡记录业务对象 company_water_balance_record
 *
 * @author yz
 * @date 2022-04-05
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业水平衡记录业务对象")
public class CompanyWaterBalanceRecordBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 企业id
     */
    @ApiModelProperty(value = "企业id", required = true)
    @NotNull(message = "企业id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long companyId;

    /**
     * 企业名称
     */
    @ApiModelProperty(value = "企业名称", required = true)
    @NotBlank(message = "企业名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String companyName;

    /**
     * 统计月份
     */
    @ApiModelProperty(value = "统计月份", required = true)
    @NotBlank(message = "统计月份不能为空", groups = { AddGroup.class, EditGroup.class })
    private String recordMonth;

    /**
     * 用水量（m³）
     */
    @ApiModelProperty(value = "用水量（m³）", required = true)
    @NotNull(message = "用水量（m³）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal useVolume;

    /**
     * 排水量（m³）
     */
    @ApiModelProperty(value = "排水量（m³）", required = true)
    @NotNull(message = "排水量（m³）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal drainVolume;

    /**
     * 核算比
     */
    @ApiModelProperty(value = "核算比", required = true)
    @NotNull(message = "核算比不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal balanceCalculate;

    /**
     * 是否异常:0.否,1.是
     */
    @ApiModelProperty(value = "是否异常:0.否,1.是", required = true)
    @NotNull(message = "是否异常:0.否,1.是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer isError;

    /**
     * 统计年份
     */
    @ApiModelProperty(value = "统计年份")
    private String year;

}
