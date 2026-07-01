package com.park.biz.service.company;

import com.park.biz.domain.bo.company.CompanyNetworkAccessBo;
import com.park.biz.domain.entity.company.CompanyNetworkAccess;
import com.park.biz.domain.vo.company.CompanyNetworkAccessVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * @ClassName ICompanyNetworkAccessService
 * @Description TODO
 * @Author fanxq
 * @Date 2024/7/10 16:40
 * @Version 1.0
 */
public interface ICompanyNetworkAccessService extends IServicePlus<CompanyNetworkAccess, CompanyNetworkAccessVo> {

    /**
     * 新增
     */
    Boolean insertByBo(CompanyNetworkAccessBo bo);

    /**
     * 修改
     */
    Boolean updateByBo(CompanyNetworkAccessBo bo);

    /**
     * 删除
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 根据id查询
     */
    CompanyNetworkAccessVo queryById(Long id);

    /**
     * 查询列表
     */
    TableDataInfo<CompanyNetworkAccessVo> queryPageList(CompanyNetworkAccessBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     */
    List<CompanyNetworkAccessVo> queryList(CompanyNetworkAccessBo bo);
}
