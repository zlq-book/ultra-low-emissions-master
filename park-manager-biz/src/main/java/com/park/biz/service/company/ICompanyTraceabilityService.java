package com.park.biz.service.company;

import com.park.biz.domain.bo.company.CompanyTraceabilityBo;
import com.park.biz.domain.entity.company.CompanyTraceability;
import com.park.biz.domain.vo.cockpit.CockpitCompanyTraceabilityVo;
import com.park.biz.domain.vo.company.CompanyTraceabilityVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * @ClassName ICompanyTraceabilityService
 * @Description TODO
 * @Author fanxq
 * @Date 2024/6/7 11:05
 * @Version 1.0
 */
public interface ICompanyTraceabilityService extends IServicePlus<CompanyTraceability, CompanyTraceabilityVo> {

    /**
     * 新增
     */
    Boolean insertByBo(CompanyTraceabilityBo bo);

    /**
     * 修改
     */
    Boolean updateByBo(CompanyTraceabilityBo bo);

    /**
     * 删除
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 根据id查询
     */
    CompanyTraceabilityVo queryById(Long id);

    /**
     * 查询列表
     */
    TableDataInfo<CompanyTraceabilityVo> queryPageList(CompanyTraceabilityBo bo, PageQuery pageQuery);

    /**
     * 查询溯源数据
     */
    Map<String,Object> getTraceabilityData(Long deviceId);
    /**
     * 查询溯源对应的企业
     */
    List<CockpitCompanyTraceabilityVo> getCockpitCompany(Long deviceId);
}
