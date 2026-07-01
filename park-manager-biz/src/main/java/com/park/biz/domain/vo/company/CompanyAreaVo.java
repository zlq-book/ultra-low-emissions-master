package com.park.biz.domain.vo.company;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName CompanyAreaVo
 * @Description 企业区域视图对象
 * @Author fanxq
 * @Date 2023/10/12 15:30
 * @Version 1.0
 */
@Data
@ApiModel("企业区域视图对象")
@ExcelIgnoreUnannotated
public class CompanyAreaVo {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;

    /**
     * 区域名称
     */
    @ApiModelProperty("区域名称")
    private String areaName;

    /**
     * 区域范围
     */
    @ApiModelProperty("区域范围")
    private String areaRange;
    /**
     * 区域范围(数组)
     */
    @ApiModelProperty("区域范围(数组)")
    private double[][] item;
    /**
     * 经度
     */
    @ApiModelProperty("经度")
    private String areaLongitude;
    /**
     * 纬度
     */
    @ApiModelProperty("纬度")
    private String areaLatitude;
}
