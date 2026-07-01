package com.park.system.service;

import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;
import com.park.system.SysMessages;
import com.park.system.domain.bo.SysMessagesBo;
import com.park.system.domain.vo.SysMessagesVo;

import java.util.Collection;
import java.util.List;

/**
 * 短信发送记录Service接口
 *
 * @author wenweijing
 * @date 2022-01-19
 */
public interface ISysMessagesService extends IServicePlus<SysMessages, SysMessagesVo> {
	/**
	 * 查询单个
	 * @return
	 */
	SysMessagesVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<SysMessagesVo> queryPageList(SysMessagesBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<SysMessagesVo> queryList(SysMessagesBo bo);

	/**
	 * 根据新增业务对象插入短信发送记录
	 * @param bo 短信发送记录新增业务对象
	 * @return
	 */
	Boolean insertByBo(SysMessagesBo bo);

	/**
	 * 根据编辑业务对象修改短信发送记录
	 * @param bo 短信发送记录编辑业务对象
	 * @return
	 */
	Boolean updateByBo(SysMessagesBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
