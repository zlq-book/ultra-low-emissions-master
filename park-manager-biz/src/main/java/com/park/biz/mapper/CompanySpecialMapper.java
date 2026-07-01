package com.park.biz.mapper;

import com.park.biz.domain.entity.company.CompanySpecial;
import com.park.biz.domain.vo.company.CompanyProblemNumVo;
import com.park.biz.domain.vo.company.CompanyProblemVo;
import com.park.biz.domain.vo.company.CompanySpecialVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

import java.util.List;

/**
 * 企业Mapper接口
 *
 * @author cdl
 * @date 2024-05-30
 */
public interface CompanySpecialMapper extends BaseMapperPlus<CompanySpecial> {

    /**
     * 按公司id查询
     * @return
     */
    List<CompanyProblemNumVo> queryByStatus(Long id);

    /**
     * 按公司id查询
     * @return
     */
    List<CompanySpecialVo> queryByCompanyId(Long id);

}
