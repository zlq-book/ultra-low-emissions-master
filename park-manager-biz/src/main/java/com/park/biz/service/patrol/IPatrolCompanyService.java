package com.park.biz.service.patrol;

import java.util.Collection;
import java.util.List;

import com.park.biz.domain.bo.patrol.PatrolCompanyBo;
import com.park.biz.domain.entity.patrol.PatrolCompany;
import com.park.biz.domain.vo.patrol.PatrolCompanyVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

/**
 * 巡检公司管理Service接口
 *
 * @author yz
 * @date 2022-01-15
 */
public interface IPatrolCompanyService extends IServicePlus<PatrolCompany, PatrolCompanyVo> {
    /**
     * 查询单个
     * @return
     */
    PatrolCompanyVo queryById(Long id);

    /**
     * 查询列表
     */
    TableDataInfo<PatrolCompanyVo> queryPageList(PatrolCompanyBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     */
    List<PatrolCompanyVo> queryList(PatrolCompanyBo bo);

    /**
     * 根据新增业务对象插入巡检公司管理
     * @param bo 巡检公司管理新增业务对象
     * @return
     */
    Boolean insertByBo(PatrolCompanyBo bo);

    /**
     * 根据编辑业务对象修改巡检公司管理
     * @param bo 巡检公司管理编辑业务对象
     * @return
     */
    Boolean updateByBo(PatrolCompanyBo bo);

    /**
     * 校验并删除数据
     * @param ids 主键集合
     * @param isValid 是否校验,true-删除前校验,false-不校验
     * @return
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 冻结巡检公司
     */
    void freeze(Long id);
    /**
     * 启用巡检公司
     */
    void enable(Long id);
}
