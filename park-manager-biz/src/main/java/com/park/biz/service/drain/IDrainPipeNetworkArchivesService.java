package com.park.biz.service.drain;

import java.util.Collection;
import java.util.List;

import com.park.biz.domain.bo.drain.DrainPipeNetworkArchivesBo;
import com.park.biz.domain.entity.drain.DrainPipeNetworkArchives;
import com.park.biz.domain.vo.drain.DrainPipeNetworkArchivesVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

/**
 * 智慧排水-管网档案Service接口
 *
 * @author yz
 * @date 2022-01-05
 */
public interface IDrainPipeNetworkArchivesService extends IServicePlus<DrainPipeNetworkArchives, DrainPipeNetworkArchivesVo> {
	/**
	 * 查询单个
	 * @return
	 */
	DrainPipeNetworkArchivesVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<DrainPipeNetworkArchivesVo> queryPageList(DrainPipeNetworkArchivesBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<DrainPipeNetworkArchivesVo> queryList(DrainPipeNetworkArchivesBo bo);

	/**
	 * 查询列表
	 */
	List<DrainPipeNetworkArchives> allList(DrainPipeNetworkArchivesBo bo);

	/**
	 * 根据新增业务对象插入智慧排水-管网档案
	 * @param bo 智慧排水-管网档案新增业务对象
	 * @return
	 */
	Boolean insertByBo(DrainPipeNetworkArchivesBo bo);

	/**
	 * 根据编辑业务对象修改智慧排水-管网档案
	 * @param bo 智慧排水-管网档案编辑业务对象
	 * @return
	 */
	Boolean updateByBo(DrainPipeNetworkArchivesBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
