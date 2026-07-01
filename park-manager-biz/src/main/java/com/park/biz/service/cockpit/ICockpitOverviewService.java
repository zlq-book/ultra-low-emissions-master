package com.park.biz.service.cockpit;

import com.park.biz.domain.bo.cockpit.CockpitOverviewBo;
import com.park.biz.domain.entity.cockpit.CockpitOverview;
import com.park.biz.domain.vo.cockpit.CockpitOverviewVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;

/**
 * @ClassName ICockpitOverviewService
 * @Description 驾驶舱概况服务接口
 * @Author fanxq
 * @Date 2023/10/11 10:26
 * @Version 1.0
 */
public interface ICockpitOverviewService extends IServicePlus<CockpitOverview, CockpitOverviewVo> {
    /*
     * 新增驾驶舱概况
     * @author fanxq
     * @param bo
     * @return java.lang.Boolean
     * @exception
     * @date 2023/10/11 10:55
     */
    Boolean insertByBo(CockpitOverviewBo bo);

    /*
     * 修改驾驶舱概况
     * @author fanxq
     * @param bo
     * @return java.lang.Boolean
     * @exception
     * @date 2023/10/11 10:57
     */
    Boolean updateByBo(CockpitOverviewBo bo);

    /*
     * 驾驶舱概况列表
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.cockpit.CockpitOverviewVo>
     * @exception
     * @date 2023/10/11 10:58
     */
    TableDataInfo<CockpitOverviewVo> queryPageList(CockpitOverviewBo bo, PageQuery pageQuery);

    /*
     * 驾驶舱概况删除
     * @author fanxq
     * @param ids
     * @param isValid
     * @return java.lang.Boolean
     * @exception
     * @date 2023/10/11 11:04
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /*
     * 根据id获取详细信息
     * @author fanxq
     * @param id
     * @return com.park.biz.domain.vo.cockpit.CockpitOverviewVo
     * @exception
     * @date 2023/10/11 11:06
     */
    CockpitOverviewVo queryById(Long id);
}
