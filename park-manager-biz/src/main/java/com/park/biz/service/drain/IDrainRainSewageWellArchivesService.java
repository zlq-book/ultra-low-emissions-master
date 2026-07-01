package com.park.biz.service.drain;

import java.util.Collection;
import java.util.List;

import com.park.biz.domain.bo.drain.DrainRainSewageWellArchivesBo;
import com.park.biz.domain.entity.drain.DrainRainSewageWellArchives;
import com.park.biz.domain.vo.drain.DrainRainSewageWellArchivesVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

/**
 * 智慧排水-雨污井档案Service接口
 *
 * @author yz
 * @date 2022-01-05
 */
public interface IDrainRainSewageWellArchivesService extends IServicePlus<DrainRainSewageWellArchives, DrainRainSewageWellArchivesVo> {
	/**
	 * 查询单个
	 * @return
	 */
	DrainRainSewageWellArchivesVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<DrainRainSewageWellArchivesVo> queryPageList(DrainRainSewageWellArchivesBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<DrainRainSewageWellArchivesVo> queryList(DrainRainSewageWellArchivesBo bo);

    /**
     * 查询列表
     */
    List<DrainRainSewageWellArchives> allList(DrainRainSewageWellArchivesBo bo);

	/**
	 * 根据新增业务对象插入智慧排水-雨污井档案
	 * @param bo 智慧排水-雨污井档案新增业务对象
	 * @return
	 */
	Boolean insertByBo(DrainRainSewageWellArchivesBo bo);

	/**
	 * 根据编辑业务对象修改智慧排水-雨污井档案
	 * @param bo 智慧排水-雨污井档案编辑业务对象
	 * @return
	 */
	Boolean updateByBo(DrainRainSewageWellArchivesBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
