package com.park.biz.service.drain;

import com.park.biz.domain.bo.drain.DrainClassificationProblemBo;
import com.park.biz.domain.entity.drain.DrainClassificationProblem;
import com.park.biz.domain.vo.drain.DrainClassificationProblemVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * @ClassName DrainClassificationProblemService
 * @Description TODO
 * @Author fanxq
 * @Date 2024/9/10 11:02
 * @Version 1.0
 */
public interface IDrainClassificationProblemService extends IServicePlus<DrainClassificationProblem, DrainClassificationProblemVo> {

    /*
     * 新增
     * @author fanxq
     * @param bo
     * @return java.lang.Boolean
     * @exception
     * @date 2024/9/11 14:32
     */
    Boolean insertByBo(DrainClassificationProblemBo bo);

    /*
     * 更新
     * @author fanxq
     * @param bo
     * @return java.lang.Boolean
     * @exception
     * @date 2024/9/11 14:33
     */
    Boolean updateByBo(DrainClassificationProblemBo bo);

    /*
     * 查询列表
     * @author fanxq
     * @param bo
     * @param pageQuery
     * @return com.park.common.core.page.TableDataInfo<com.park.biz.domain.vo.drain.DrainClassificationProblemVo>
     * @exception
     * @date 2024/9/11 14:33
     */
    TableDataInfo<DrainClassificationProblemVo> queryPageList(DrainClassificationProblemBo bo, PageQuery pageQuery);

    /*
     * 删除
     * @author fanxq
     * @param ids
     * @param isValid
     * @return java.lang.Boolean
     * @exception
     * @date 2024/9/11 14:33
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /*
     * 根据id查询详情
     * @author fanxq
     * @param id
     * @return com.park.biz.domain.vo.drain.DrainClassificationProblemVo
     * @exception
     * @date 2024/9/11 14:33
     */
    DrainClassificationProblemVo queryById(Long id);

    /*
     * 查看
     * @author fanxq
     * @param id
     * @return com.park.biz.domain.vo.drain.DrainClassificationProblemVo
     * @exception
     * @date 2024/9/12 9:44
     */
    DrainClassificationProblemVo view(Long id);

    /*
     * 查询列表
     * @author fanxq
     * @param bo
     * @return java.util.List<com.park.biz.domain.vo.drain.DrainClassificationProblemVo>
     * @exception
     * @date 2024/9/11 14:33
     */
    List<DrainClassificationProblemVo> queryList(DrainClassificationProblemBo bo);

    /*
     * 处置
     * @author fanxq
     * @param bo
     * @return java.lang.Boolean
     * @exception
     * @date 2024/9/11 16:21
     */
    void dispose(DrainClassificationProblemBo bo);
}
