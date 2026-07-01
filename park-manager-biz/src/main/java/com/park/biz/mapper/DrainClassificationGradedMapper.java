package com.park.biz.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.drain.DrainClassificationGradedBo;
import com.park.biz.domain.entity.company.CompanyWaterBalanceRecord;
import com.park.biz.domain.entity.drain.DrainClassificationGraded;
import com.park.biz.domain.vo.company.CompanyWaterBalanceRecordVo;
import com.park.biz.domain.vo.drain.DrainClassificationGradedLevelNumVo;
import com.park.biz.domain.vo.drain.DrainClassificationGradedVo;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @ClassName DrainClassificationGradedMapper
 * @Description 评价列表数据库接口
 * @Author fanxq
 * @Date 2024/9/18 10:09
 * @Version 1.0
 */
public interface DrainClassificationGradedMapper extends BaseMapperPlus<DrainClassificationGraded> {

    /*
     * 查询历史记录
     * @author fanxq
     * @param page
     * @param graded
     * @return com.baomidou.mybatisplus.extension.plugins.pagination.Page<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>
     * @exception
     * @date 2024/9/19 15:57
     */
    Page<DrainClassificationGradedVo> selectPageDrainClassificationGradedList(@Param("page") Page<DrainClassificationGraded> page, @Param("graded") DrainClassificationGradedBo graded);

    List<DrainClassificationGradedVo> selectPageDrainClassificationGradedList(@Param("graded") DrainClassificationGradedBo graded);

    /*
     * 查询近30天的数据
     * @author fanxq
     * @param drainId
     * @return java.util.List<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>
     * @exception
     * @date 2024/9/20 15:34
     */
    List<DrainClassificationGradedVo> getGradedList30(Long drainId);

    /*
     * 查询近7天的数据
     * @author fanxq
     * @param drainId
     * @return java.util.List<com.park.biz.domain.vo.drain.DrainClassificationGradedVo>
     * @exception
     * @date 2024/9/23 16:07
     */
    List<DrainClassificationGradedVo> getGradedList7(Long drainId);

    /*
     * 获取排口分级数量
     * @author fanxq
     * @return java.util.List<com.park.biz.domain.vo.drain.DrainClassificationGradedLevelNumVo>
     * @exception
     * @date 2024/9/23 14:56
     */
    List<DrainClassificationGradedLevelNumVo> getDrainGradedNums();

}
