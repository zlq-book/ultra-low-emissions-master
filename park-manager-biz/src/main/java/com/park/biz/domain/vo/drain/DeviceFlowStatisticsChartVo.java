package com.park.biz.domain.vo.drain;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 设备流量统计
 *
 * @author whl
 * @date 2024-12-5
 */
@Data
@ApiModel("设备流量统计")
@ExcelIgnoreUnannotated
public class DeviceFlowStatisticsChartVo {


    /**
     * 当月累计流量
     */
    @ExcelProperty(value = "当月累计流量")
    @ApiModelProperty("当月累计流量")
    private List<BigDecimal> totalRate;

    /**
     * 统计月份
     */
    @ExcelProperty(value = "统计月份")
    @ApiModelProperty("统计月份")
    private List<String> recordMonth;
}
