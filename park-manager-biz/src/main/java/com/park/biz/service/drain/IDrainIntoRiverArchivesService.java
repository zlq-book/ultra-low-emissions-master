package com.park.biz.service.drain;

import java.util.Collection;
import java.util.List;

import com.park.biz.domain.bo.drain.DrainIntoRiverArchivesBo;
import com.park.biz.domain.entity.drain.DrainIntoRiverArchives;
import com.park.biz.domain.vo.drain.DrainIntoRiverArchivesVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

/**
 * 智慧排水-入河排口档案Service接口
 *
 * @author yz
 * @date 2022-01-05
 */
public interface IDrainIntoRiverArchivesService extends IServicePlus<DrainIntoRiverArchives, DrainIntoRiverArchivesVo> {
	/**
	 * 查询单个
	 * @return
	 */
	DrainIntoRiverArchivesVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<DrainIntoRiverArchivesVo> queryPageList(DrainIntoRiverArchivesBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<DrainIntoRiverArchivesVo> queryList(DrainIntoRiverArchivesBo bo);

    /**
     * 查询列表
     */
    List<DrainIntoRiverArchives> allList(DrainIntoRiverArchivesBo bo);

	/**
	 * 根据新增业务对象插入智慧排水-入河排口档案
	 * @param bo 智慧排水-入河排口档案新增业务对象
	 * @return
	 */
	Boolean insertByBo(DrainIntoRiverArchivesBo bo);

	/**
	 * 根据编辑业务对象修改智慧排水-入河排口档案
	 * @param bo 智慧排水-入河排口档案编辑业务对象
	 * @return
	 */
	Boolean updateByBo(DrainIntoRiverArchivesBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
