package com.park.biz.mapper;

import com.park.biz.domain.entity.company.CompanyArea;
import com.park.biz.domain.vo.company.CompanyAreaVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;

import java.util.List;

/**
 * @ClassName CompanyAreaMapper
 * @Description TODO
 * @Author fanxq
 * @Date 2023/10/12 16:10
 * @Version 1.0
 */
public interface CompanyAreaMapper extends BaseMapperPlus<CompanyArea>{

    List<CompanyAreaVo> getAreaNameAll();
}
