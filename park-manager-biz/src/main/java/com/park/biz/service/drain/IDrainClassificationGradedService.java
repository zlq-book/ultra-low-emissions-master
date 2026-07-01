package com.park.biz.service.drain;

import com.park.biz.domain.bo.drain.DrainClassificationGradedBo;
import com.park.biz.domain.entity.drain.DrainClassificationGraded;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.biz.domain.vo.drain.DrainClassificationGradedLevelNumVo;
import com.park.biz.domain.vo.drain.DrainClassificationGradedVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * @ClassName IDrainClassificationGradedService
 * @Description TODO
 * @Author fanxq
 * @Date 2024/9/18 10:18
 * @Version 1.0
 */
public interface IDrainClassificationGradedService extends IServicePlus<DrainClassificationGraded, DrainClassificationGradedVo> {

    /*
     * 新增
     * @author fanxq
     * @param bo
     * @return java.lang.Boolean
     * @exception
     * @date 2024/9/19 16:00
     */
    Boolean insertByBo(DrainClassificationGradedBo bo);
    /*
     * 查询列表
     * @author fanxq
     * @param bo
     * @return java.util.List<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>
     * @exception
     * @date 2024/9/18 10:50
     */
    List<DrainClassificationGradedVo> queryList(DrainClassificationGradedBo bo);

    /*
     * 列表查询
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>
     * @exception
     * @date 2024/9/18 14:17
     */
    TableDataInfo<DrainClassificationGradedVo> queryPageList(DrainClassificationGradedBo bo, PageQuery pageQuery);

    /*
     * 更新得分
     * @author fanxq
     * @exception
     * @date 2024/9/19 10:39
     */
    void updateGraded();

    /*
     * 更新单个排口得分
     * @author fanxq
     * @param drainId
     * @exception
     * @date 2024/9/19 10:42
     */
    void updateGradedOne(Long drainId);

    /*
     * 分页查询历史记录
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>
     * @exception
     * @date 2024/9/19 16:04
     */
    TableDataInfo<DrainClassificationGradedVo> selectPageDrainClassificationGradedList(DrainClassificationGradedBo bo, PageQuery pageQuery);

    /*
     * 查询历史记录
     * @author fanxq
     * @param bo
     * @return java.util.List<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>
     * @exception
     * @date 2024/9/19 16:16
     */
    List<DrainClassificationGradedVo> selectDrainClassificationGradedList(DrainClassificationGradedBo bo);

    /*
     * 近30天数据
     * @author fanxq
     * @param drainId
     * @return java.util.List<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>
     * @exception
     * @date 2024/9/20 15:39
     */
    List<DrainClassificationGradedVo> getGradedList30(Long drainId);

    /*
     * 近7天数据
     * @author fanxq
     * @param drainId
     * @return java.util.List<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>
     * @exception
     * @date 2024/9/23 16:08
     */
    List<DrainClassificationGradedVo> getGradedList7(Long drainId);

    /*
     * 获取排口分级数量
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.drain.DrainClassificationGradedLevelNumVo>
     * @exception
     * @date 2024/9/23 15:50
     */
    List<DrainClassificationGradedLevelNumVo> getDrainGradedNums();

    /*
     * 获取该排口的得分
     * @author fanxq
     * @param id
     * @return java.util.List<com.park.biz.domain.vo.cockpit.NameValue>
     * @exception
     * @date 2024/9/23 16:29
     */
    List<NameValue> getscore(Long id);

    /*
     * 删除
     * @author fanxq
     * @param ids
     * @param isValid
     * @return java.lang.Boolean
     * @exception
     * @date 2024/9/24 16:08
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
