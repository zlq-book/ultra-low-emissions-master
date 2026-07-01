package com.park.biz.domain.vo.company;

import com.alibaba.excel.annotation.ExcelProperty;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 企业巡查表单对象
 *
 * @author cdl
 * @date 2024-06-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("企业巡查表单对象")
public class CompanyPatrolFormVo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;
    /**
     * problemId问题id
     */
    @ApiModelProperty("problemId")
    private Long problemId;

    /**
     * companyId
     */
    @ApiModelProperty(value = "企业id")
    private Long companyId;

    /**
     * 企业名称
     */
    @ExcelProperty(value = "企业名称")
    @ApiModelProperty(value = "企业名称")
    private String companyName;

    /**
     * 巡查人签名
     */
    @ExcelProperty(value = "巡查人签名")
    @ApiModelProperty("巡查人签名")
    private String inspectorSign;

    /**
     * 企业现场负责人签名
     */
    @ExcelProperty(value = "企业现场负责人签名")
    @ApiModelProperty("企业现场负责人签名")
    private String leaderSign;

}
