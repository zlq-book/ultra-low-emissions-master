package com.park.biz.service.patrol;

import com.park.biz.domain.bo.patrol.MobilePatrolTaskPointBo;
import com.park.biz.domain.entity.patrol.PatrolTaskPoint;
import com.park.biz.domain.vo.patrol.PatrolTaskPointVo;
import com.park.biz.domain.bo.patrol.PatrolTaskPointBo;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 巡检任务点位Service接口
 *
 * @author yz
 * @date 2022-01-15
 */
public interface IPatrolTaskPointService extends IServicePlus<PatrolTaskPoint, PatrolTaskPointVo> {
	/**
	 * 查询单个
	 * @return
	 */
	PatrolTaskPointVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<PatrolTaskPointVo> queryPageList(PatrolTaskPointBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<PatrolTaskPointVo> queryList(PatrolTaskPointBo bo);

	/**
	 * 根据新增业务对象插入巡检任务点位
	 * @param bo 巡检任务点位新增业务对象
	 * @return
	 */
	Boolean insertByBo(PatrolTaskPointBo bo);

	/**
	 * 根据编辑业务对象修改巡检任务点位
	 * @param bo 巡检任务点位编辑业务对象
	 * @return
	 */
	Boolean updateByBo(PatrolTaskPointBo bo);


    /**
     * 根据编辑业务对象修改巡检任务点位(埭溪移动端)
     * @param bo 巡检任务点位编辑业务对象
     * @return
     */
    Boolean mobileUpdateByBo(MobilePatrolTaskPointBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
