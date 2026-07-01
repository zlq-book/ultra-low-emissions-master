package com.park.biz.service.patrol;

import com.park.biz.domain.bo.patrol.PatrolTaskBo;
import com.park.biz.domain.entity.patrol.PatrolTask;
import com.park.biz.domain.vo.patrol.PatrolNumsVo;
import com.park.biz.domain.vo.patrol.PatrolTaskVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * 巡检任务管理Service接口
 *
 * @author yz
 * @date 2022-01-15
 */
public interface IPatrolTaskService extends IServicePlus<PatrolTask, PatrolTaskVo> {
	/**
	 * 查询单个
	 * @return
	 */
	PatrolTaskVo queryById(Long id);

	/**
	 * 查询列表
	 */
    TableDataInfo<PatrolTaskVo> queryPageList(PatrolTaskBo bo, PageQuery pageQuery);

	/**
	 * 查询列表
	 */
	List<PatrolTaskVo> queryList(PatrolTaskBo bo);

	/**
	 * 校验并删除数据
	 * @param ids 主键集合
	 * @param isValid 是否校验,true-删除前校验,false-不校验
	 * @return
	 */
	Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 审核通过
     * @param bo
     */
    void pass(PatrolTaskBo bo);

    /**
     * 审核拒绝
     * @param bo
     */
    void refuse(PatrolTaskBo bo);

    /**
     * 任务过期处理
     */
    void taskExpiredHandle();

    /*
     * 任务发送短信
     * @author fanxq
     * @exception
     * @date 2023/8/31 16:57
     */
    void taskSendMessage();

    PatrolNumsVo getpatrolNums();
}
