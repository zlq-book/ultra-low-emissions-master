package com.park.biz.service.company;

import com.park.biz.domain.bo.company.CompanySelfTestBo;
import com.park.biz.domain.entity.company.CompanySelfTest;
import com.park.biz.domain.vo.company.CompanySelfTestVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * @ClassName ICompanySelfTestService
 * @Description TODO
 * @Author fanxq
 * @Date 2024/5/17 13:54
 * @Version 1.0
 */
public interface ICompanySelfTestService extends IServicePlus<CompanySelfTest, CompanySelfTestVo> {

    /**
     * 新增
     */
    Boolean insertByBo(CompanySelfTestBo bo);

    /**
     * 修改
     */
    Boolean updateByBo(CompanySelfTestBo bo);

    /**
     * 删除
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 根据id查询
     */
    CompanySelfTestVo queryById(Long id);

    /**
     * 查询列表
     */
    TableDataInfo<CompanySelfTestVo> queryPageList(CompanySelfTestBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     */
    List<CompanySelfTestVo> queryList(CompanySelfTestBo bo);
}
