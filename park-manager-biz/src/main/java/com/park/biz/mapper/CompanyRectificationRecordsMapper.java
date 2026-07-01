package com.park.biz.mapper;

import com.park.biz.domain.entity.company.CompanyRectificationRecords;
import com.park.biz.domain.vo.company.CompanyProblemVo;
import com.park.biz.domain.vo.company.CompanyRectificationRecordsVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

import java.util.List;

/**
 * 问题整改记录Mapper接口
 *
 * @author cdl
 * @date 2024-05-18
 */
public interface CompanyRectificationRecordsMapper extends BaseMapperPlus<CompanyRectificationRecords> {

    /**
     * 按问题id查询
     * @return
     */
    List<CompanyRectificationRecordsVo> queryByProblemId(Long id);

    /**
     * 按专项整治id查询
     * @return
     */
    List<CompanyRectificationRecordsVo> queryBySpecialId(Long id);
}
