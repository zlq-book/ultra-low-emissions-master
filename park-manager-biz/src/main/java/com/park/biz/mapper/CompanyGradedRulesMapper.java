package com.park.biz.mapper;

import com.park.biz.domain.entity.company.CompanyGradedRules;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

import java.util.List;

/**
 * 企业Mapper接口
 *
 * @author cdl
 * @date 2024-05-18
 */
public interface CompanyGradedRulesMapper extends BaseMapperPlus<CompanyGradedRules> {

    List<CompanyGradedRules> getByRuleType(String type);

}
