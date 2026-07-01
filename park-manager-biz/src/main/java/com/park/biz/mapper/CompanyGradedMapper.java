package com.park.biz.mapper;

import com.park.biz.domain.entity.company.CompanyGraded;
import com.park.biz.domain.vo.company.CompanyGradedLevelNumVo;
import com.park.biz.domain.vo.company.CompanyGradedVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

import java.util.List;

/**
 * 企业Mapper接口
 *
 * @author cdl
 * @date 2024-05-18
 */
public interface CompanyGradedMapper extends BaseMapperPlus<CompanyGraded> {

    /**
     * 获取企业分级数量信息
     */
    List<CompanyGradedLevelNumVo> getCompanyGradedNums();

    /**
     * 根据公司id查询企业分级信息
     */
    CompanyGraded queryByCompanyId(long id);

}
