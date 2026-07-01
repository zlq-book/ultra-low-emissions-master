package com.park.biz.service.transport;

import com.park.biz.domain.bo.transport.LowNonRoadMachineBo;
import com.park.biz.domain.entity.transport.LowNonRoadMachine;
import com.park.biz.domain.vo.transport.LowNonRoadMachineVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.Date;
import java.util.List;

/**
 * @ClassName ILowNonRoadMachineService
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/19 10:01
 * @Version 1.0
 */
public interface ILowNonRoadMachineService extends IServicePlus<LowNonRoadMachine, LowNonRoadMachineVo> {

    /*
     * 新增非道路移动机械
     * @author sly
     * @exception
     * @date 2026/3/20
     */

    Boolean insertByBo(LowNonRoadMachineBo bo);

    /*
     * 编辑更新非道路移动机械
     * @author sly
     * @exception
     * @date 2026/3/20
     */

    Boolean updateByBo(LowNonRoadMachineBo bo);

    /*
     * 非道路移动机械列表
     * @author sly
     * @exception
     * @date 2026/3/20
     */

    TableDataInfo<LowNonRoadMachineVo> queryPageList(LowNonRoadMachineBo bo, PageQuery pageQuery, Date start, Date end);



    /*
     * 删除非道路移动机械
     * @author sly
     * @exception
     * @date 2026/3/20
     */

    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /*
     * 查询单个
     * @author sly
     * @exception
     * @date 2026/3/20
     */
    LowNonRoadMachineVo queryById(Long id);


    /*
     * 查询列表
     * @author sly
     * @exception
     * @date 2026/3/20
     */
    List<LowNonRoadMachineVo> queryList(LowNonRoadMachineBo bo);
    List<LowNonRoadMachineVo> queryListByDateRange(LowNonRoadMachineBo bo ,Date start, Date end);
}
