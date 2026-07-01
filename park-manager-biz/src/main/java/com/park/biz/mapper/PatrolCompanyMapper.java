package com.park.biz.mapper;

import com.park.biz.domain.entity.patrol.PatrolCompany;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

/**
 * 巡检公司管理Mapper接口
 *
 * @author yz
 * @date 2022-01-15
 */
public interface PatrolCompanyMapper extends BaseMapperPlus<PatrolCompany> {
    /*
     * 获取最大的编号
     * @author fanxq
     * @return com.park.biz.domain.entity.patrol.PatrolCompany
     * @exception
     * @date 2023/9/5 15:22
     */
    String selectLastNo();
}
