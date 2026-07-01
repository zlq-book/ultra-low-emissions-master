package com.park.biz.service.patrol;

import java.util.Collection;
import java.util.List;

import com.park.biz.domain.bo.patrol.PatrolStaffAddBo;
import com.park.biz.domain.bo.patrol.PatrolStaffListBo;
import com.park.biz.domain.entity.patrol.PatrolStaff;
import com.park.biz.domain.vo.patrol.PatrolStaffVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

/**
 * 巡检公司人员Service接口
 *
 * @author yz
 * @date 2022-01-15
 */
public interface IPatrolStaffService extends IServicePlus<PatrolStaff, PatrolStaffVo> {

    /**
     * 查询列表
     */
    TableDataInfo<SysUser> queryPageList(PatrolStaffListBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     */
    List<SysUser> queryList(PatrolStaffListBo bo);

    /**
     * 新增
     */
    Boolean insertByBo(PatrolStaffAddBo bo);

    /**
     * 校验并删除数据
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 冻结巡检人员
     */
    void freeze(Long id);
    /**
     * 启用巡检人员
     */
    void enable(Long id);

    /**
     * 查询可用巡检管理员
     */
    List<SysUser> availablePatrolCompanyManager(Long patrolCompanyId);
}
