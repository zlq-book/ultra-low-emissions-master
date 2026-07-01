package com.park.biz.domain.vo.company;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.annotation.ExcelDictFormat;
import com.park.common.convert.ExcelDictConvert;
import com.park.common.core.domain.BaseVo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 企业水平衡记录视图对象 company_water_balance_record
 *
 * @author yz
 * @date 2022-04-05
 */
@Data
@ApiModel("企业水平衡记录视图对象")
@ExcelIgnoreUnannotated
public class CompanyWaterBalanceRecordVo extends BaseVo {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;

    /**
     * 企业id
     */
    @ApiModelProperty("企业id")
    private Long companyId;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "企业名称")
    @ApiModelProperty("企业名称")
    private String companyName;

    /**
     * 统计月份
     */
    @ExcelProperty(value = "统计月份")
    @ApiModelProperty("统计月份")
    private String recordMonth;

    /**
     * 用水量（m³）
     */
    @ApiModelProperty("用水量（m³）")
    private BigDecimal useVolume;

    /**
     * 排水量（m³）
     */
    @ApiModelProperty("排水量（m³）")
    private BigDecimal drainVolume;

    /**
     * 核算比
     */
    @ExcelProperty(value = "核算比")
    @ApiModelProperty("核算比")
    private BigDecimal balanceCalculate;

    /**
     * 是否异常:0.否,1.是
     */
    @ApiModelProperty("是否异常:0.否,1.是")
    @ExcelProperty(value = "状态:正常,异常", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "biz_company_balance_water")
    private Integer isError;

}
