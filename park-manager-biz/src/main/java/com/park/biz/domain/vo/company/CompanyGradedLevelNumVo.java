package com.park.biz.domain.vo.company;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * GradedLevel CompanyGradedLevelNumVo
 *
 * @author cdl
 * @date 2024-06-08
 */
@Data
@ApiModel("企业分级数量视图对象")
public class CompanyGradedLevelNumVo {

    /**
     * 等级类型 1:红码,2:黄码,3:绿码
     */
    @ApiModelProperty("等级类型 1:红码,2:黄码,3:绿码")
    private String gradedLevel;

    /**
     * 数量
     */
    @ApiModelProperty("数量")
    private Integer sum;

    /**
     * 企业总数
     */
    @ApiModelProperty("企业总数")
    private Integer companyNum;

}
