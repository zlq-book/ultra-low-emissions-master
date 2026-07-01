package com.park.biz.domain.vo.company;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @ClassName CompanyTraceabilityVo
 * @Description TODO
 * @Author fanxq
 * @Date 2024/6/6 10:35
 * @Version 1.0
 */
@Data
@ApiModel("企业溯源视图对象")
@ExcelIgnoreUnannotated
public class CompanyTraceabilityVo {
    private static final long serialVersionUID = 1L;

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
     * 类型(1设备,2企业)
     */
    @ApiModelProperty("类型(1设备,2企业)")
    private Integer type;

    /**
     * 等级
     */
    @ApiModelProperty("等级")
    private Integer level;

    /**
     * 关联名称
     */
    @ApiModelProperty("关联名称")
    private String relationName;

    /**
     * 可疑区间名称
     */
    @ApiModelProperty("可疑区间名称")
    private String suspiciousName;

    /**
     * 经度
     */
    @ApiModelProperty("经度")
    private BigDecimal lon;
    /**
     * 纬度
     */
    @ApiModelProperty("经度")
    private BigDecimal lat;
    /**
     * 是否报警
     */
    @ApiModelProperty("是否报警")
    private Boolean isAlarm;
}
