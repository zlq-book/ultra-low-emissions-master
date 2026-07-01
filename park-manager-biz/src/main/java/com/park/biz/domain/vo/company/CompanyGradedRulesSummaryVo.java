package com.park.biz.domain.vo.company;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import com.park.biz.domain.bo.company.CompanyGradedRulesBo;
import com.park.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 企业分级管理规则组合业务对象
 *
 * @author cdl
 * @date 2024-06-10
 */
@Data
@ApiModel("企业分级管理规则组合业务对象")
@ExcelIgnoreUnannotated
public class CompanyGradedRulesSummaryVo {

    private List<CompanyGradedRulesBo> aTypeList;
    private List<CompanyGradedRulesBo> bTypeList;
    private List<CompanyGradedRulesBo> cTypeList;
    private List<CompanyGradedRulesBo> dTypeList;

}
