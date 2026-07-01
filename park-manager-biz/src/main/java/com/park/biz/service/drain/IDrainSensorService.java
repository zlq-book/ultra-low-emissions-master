package com.park.biz.service.drain;

import java.util.Collection;
import java.util.List;

import com.park.biz.domain.bo.drain.DrainSensorBo;
import com.park.biz.domain.entity.drain.DrainSensor;
import com.park.biz.domain.vo.drain.DrainSensorVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.system.domain.bo.SysConfigBathEditBo;

/**
 * 智慧排水-传感器-排水设施智慧化感知抽象Service接口
 *
 * @author yz
 * @date 2022-01-05
 */
public interface IDrainSensorService extends IServicePlus<DrainSensor, DrainSensorVo> {
	/**
	 * 查询单个
	 * @return
	 */
	DrainSensorVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<DrainSensorVo> queryPageList(DrainSensorBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<DrainSensorVo> queryList(DrainSensorBo bo);

	/**
	 * 根据新增业务对象插入智慧排水-传感器-排水设施智慧化感知抽象
	 * @param bo 智慧排水-传感器-排水设施智慧化感知抽象新增业务对象
	 * @return
	 */
	Boolean insertByBo(DrainSensorBo bo);

	/**
	 * 根据编辑业务对象修改智慧排水-传感器-排水设施智慧化感知抽象
	 * @param bo 智慧排水-传感器-排水设施智慧化感知抽象编辑业务对象
	 * @return
	 */
	Boolean updateByBo(DrainSensorBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 批量修改预警值
     * @param req
     */
    void batchUpdateWarnValue(SysConfigBathEditBo req);
}
