package com.park.biz.manager;

import org.springframework.stereotype.Service;

import com.park.biz.domain.entity.company.Company;
import com.park.biz.mapper.CompanyMapper;
import com.park.common.constant.CompanyConstants;
import com.park.common.utils.BeanCopyUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 企业服务
 * @Author: park
 * @Date: 2022/02/04
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CompanyManager {

    private final CompanyMapper companyMapper;

    /**
     * 设置企业名称
     */
    public <T> void setCompanyName(T model, Long companyId) {
        Company company = companyMapper.selectById(companyId);
        if (company == null) {
            return;
        }
        BeanCopyUtils.beanPropertySetValue(model, CompanyConstants.PROPERTY_COMPANY_NAME, company.getCompanyName());
    }

}
