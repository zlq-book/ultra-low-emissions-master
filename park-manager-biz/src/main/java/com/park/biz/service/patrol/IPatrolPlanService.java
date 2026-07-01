package com.park.biz.service.patrol;

import java.util.Collection;
import java.util.List;

import com.park.biz.domain.bo.patrol.PatrolPlanAddBo;
import com.park.biz.domain.bo.patrol.PatrolPlanBo;
import com.park.biz.domain.entity.patrol.PatrolPlan;
import com.park.biz.domain.vo.patrol.PatrolPlanVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

/**
 * 巡检计划管理Service接口
 *
 * @author yz
 * @date 2022-01-15
 */
public interface IPatrolPlanService extends IServicePlus<PatrolPlan, PatrolPlanVo> {
	/**
	 * 查询单个
	 * @return
	 */
	PatrolPlanVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<PatrolPlanVo> queryPageList(PatrolPlanBo bo, PageQuery pageQuery);

    /**
     * 查询列表(移动端)
     */
    TableDataInfo<PatrolPlanVo> mobileQueryPageList(PatrolPlanBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<PatrolPlanVo> queryList(PatrolPlanBo bo);

	/**
	 * 新增
	 */
    void add(PatrolPlanAddBo bo);

	/**
	 * 暂停
	 */
    void pause(Long id);

	/**
	 * 恢复
	 */
    void recover(Long id);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

}
