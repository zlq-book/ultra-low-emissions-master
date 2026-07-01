package com.park.biz.service.drain;

import com.park.biz.domain.bo.drain.DrainClassificationAlarmBo;
import com.park.biz.domain.entity.drain.DrainClassificationAlarm;
import com.park.biz.domain.vo.drain.DrainClassificationAlarmVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * @ClassName IDrainClassificationAlarmService
 * @Description TODO
 * @Author fanxq
 * @Date 2024/9/12 17:16
 * @Version 1.0
 */
public interface IDrainClassificationAlarmService extends IServicePlus<DrainClassificationAlarm, DrainClassificationAlarmVo> {

    /*
     * 列表查询
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.drain.DrainClassificationAlarmVo>
     * @exception
     * @date 2024/9/14 15:07
     */
    TableDataInfo<DrainClassificationAlarmVo> queryPageList(DrainClassificationAlarmBo bo, PageQuery pageQuery);

    /*
     * 删除
     * @author fanxq
     * @param ids
     * @param isValid
     * @return java.lang.Boolean
     * @exception
     * @date 2024/9/14 15:07
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /*
     * 查询
     * @author fanxq
     * @param bo
     * @return java.util.List<com.park.biz.domain.vo.drain.DrainClassificationAlarmVo>
     * @exception
     * @date 2024/9/14 15:07
     */
    List<DrainClassificationAlarmVo> queryList(DrainClassificationAlarmBo bo);

    /*
     * 批量插入或者更新智能监控数据
     * @author fanxq
     * @exception
     * @date 2024/9/14 11:23
     */
    void insertList();

    /*
     * 核实
     * @author fanxq
     * @param id
     * @exception
     * @date 2024/9/14 15:03
     */
    void confirm(DrainClassificationAlarmBo bo);
}
