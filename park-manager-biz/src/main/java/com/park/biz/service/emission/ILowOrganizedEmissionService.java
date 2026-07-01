package com.park.biz.service.emission;

import com.park.biz.domain.bo.emission.LowOrganizedEmissionBo;
import com.park.biz.domain.bo.transport.LowTransportBo;
import com.park.biz.domain.entity.emission.LowOrganizedEmission;
import com.park.biz.domain.vo.emission.LowOrganizedEmissionVo;
import com.park.biz.domain.vo.transport.LowTransportVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 *
 */
public interface ILowOrganizedEmissionService extends IServicePlus<LowOrganizedEmission, LowOrganizedEmissionVo> {

    /**
     * 新增
     * @param bo
     * @return
     */
    Boolean insertByBo(LowOrganizedEmissionBo bo);

    /**
     * 更新
     * @param bo
     * @return
     */
    Boolean updateByBo(LowOrganizedEmissionBo bo);

    /**
     * 删除
     * @param ids
     * @param isValid
     * @return
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);


    /**
     * 分页查询
     * @param bo
     * @param pageQuery
     * @return
     */
    TableDataInfo<LowOrganizedEmissionVo> queryPageList(LowOrganizedEmissionBo bo, PageQuery pageQuery);


    /**
     * 查询列表
     * @param bo
     * @return
     */
    List<LowOrganizedEmissionVo> queryList(LowOrganizedEmissionBo bo);

    /**
     * 根据id查询详情
     * @param id
     * @return
     */
    LowOrganizedEmissionVo queryById(Long id);


    /**
     * 关键字查询
     * @param keyword
     * @return
     */
    TableDataInfo<LowOrganizedEmissionVo> selectByKeyword(String keyword , PageQuery pageQuery);


    List<LowOrganizedEmissionVo> selectList(String keyword);


}
