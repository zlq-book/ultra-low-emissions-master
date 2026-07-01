package com.park.biz.service.patrol;

import com.park.biz.domain.entity.patrol.PatrolPlanPoint;
import com.park.biz.domain.vo.patrol.PatrolPlanPointVo;
import com.park.biz.domain.bo.patrol.PatrolPlanPointBo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 巡检计划点位Service接口
 *
 * @author yz
 * @date 2022-01-15
 */
public interface IPatrolPlanPointService extends IServicePlus<PatrolPlanPoint, PatrolPlanPointVo> {
	/**
	 * 查询单个
	 * @return
	 */
	PatrolPlanPointVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<PatrolPlanPointVo> queryPageList(PatrolPlanPointBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<PatrolPlanPointVo> queryList(PatrolPlanPointBo bo);

	/**
	 * 根据新增业务对象插入巡检计划点位
	 * @param bo 巡检计划点位新增业务对象
	 * @return
	 */
	Boolean insertByBo(PatrolPlanPointBo bo);

	/**
	 * 根据编辑业务对象修改巡检计划点位
	 * @param bo 巡检计划点位编辑业务对象
	 * @return
	 */
	Boolean updateByBo(PatrolPlanPointBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
