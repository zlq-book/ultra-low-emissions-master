package com.park.biz.mapper;

import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

import java.util.List;

/**
 * 企业Mapper接口
 *
 * @author park
 * @date 2022-01-04
 */
public interface CompanyMapper extends BaseMapperPlus<Company> {

    /*
     * 大屏企业饼状图数据
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.cockpit.NameValue>
     * @exception
     * @date 2023/9/14 13:57
     */
    List<NameValue> getPieChatData();
}
