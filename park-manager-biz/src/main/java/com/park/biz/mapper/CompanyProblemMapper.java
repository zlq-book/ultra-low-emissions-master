package com.park.biz.mapper;

import com.park.biz.domain.entity.company.CompanyProblem;
import com.park.biz.domain.vo.company.CompanyProblemNumVo;
import com.park.biz.domain.vo.company.CompanyProblemVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

import java.util.List;

/**
 * 企业Mapper接口
 *
 * @author cdl
 * @date 2024-05-18
 */
public interface CompanyProblemMapper extends BaseMapperPlus<CompanyProblem> {

    /**
     * 按公司id查询
     * @return
     */
    List<CompanyProblemVo> queryByCompanyId(Long id);

    /**
     * 按公司id查询
     * @return
     */
    List<CompanyProblemNumVo> queryByStatus(Long id);

}
