package com.park.biz.domain.vo.drain;


import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 设备流量统计
 *
 * @author whl
 * @date 2024-12-5
 */
@Data
@ApiModel("设备流量统计")
@ExcelIgnoreUnannotated
public class DeviceFlowStatisticsVo {

    private static final long serialVersionUID = 1L;

    /**
     * 设备id
     */
    @ExcelProperty(value = "设备id")
    @ApiModelProperty("设备id")
    private Long deviceId;

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    @ApiModelProperty("设备名称")
    private String deviceName;

    /**
     * 企业id
     */
    @ExcelProperty(value = "企业id")
    @ApiModelProperty("企业id")
    private Long companyId;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "企业名称")
    @ApiModelProperty("企业名称")
    private String companyName;

    /**
     * 当月累计流量
     */
    @ExcelProperty(value = "当月累计流量")
    @ApiModelProperty("当月累计流量")
    private BigDecimal totalRate;

    /**
     * 统计月份
     */
    @ExcelProperty(value = "统计月份")
    @ApiModelProperty("统计月份")
    private String recordMonth;
}
