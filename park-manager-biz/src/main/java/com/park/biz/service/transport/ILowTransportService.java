package com.park.biz.service.transport;

import com.park.biz.domain.bo.transport.LowTransportBo;
import com.park.biz.domain.entity.transport.LowTransport;
import com.park.biz.domain.vo.cockpit.NameValue;
import com.park.biz.domain.vo.transport.LowTransportVo;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.IServicePlus;
import com.park.common.core.page.TableDataInfo;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * @ClassName LowTransportService
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/19 10:01
 * @Version 1.0
 */
public interface ILowTransportService extends IServicePlus<LowTransport, LowTransportVo> {

    /**
     * @param bo
     * @return Boolean
     * @author fanxq
     * @date 2026/3/23
     * @description 导入匹配新增
     */
    Boolean matchInsert(LowTransportBo bo);

    /**
     * @param bo
     * @return Boolean
     * @author fanxq
     * @date 2026/3/23
     * @description 新增
     */
    Boolean insertByBo(LowTransportBo bo);

    /**
     * @param bo
     * @return Boolean
     * @author fanxq
     * @date 2026/3/23
     * @description 更新
     */
    Boolean updateByBo(LowTransportBo bo);

    /**
     * @param ids
	 * @param isValid
     * @return Boolean
     * @author fanxq
     * @date 2026/3/23
     * @description 删除
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * @param bo
	 * @param pageQuery
     * @return TableDataInfo<LowTransportVo>
     * @author fanxq
     * @date 2026/3/23
     * @description 分页查询列表
     */
    TableDataInfo<LowTransportVo> queryPageList(LowTransportBo bo, PageQuery pageQuery);

    /**
     * @param bo
     * @return List<LowTransportVo>
     * @author fanxq
     * @date 2026/3/23
     * @description 查询列表
     */
    List<LowTransportVo> queryList(LowTransportBo bo);

    /**
     * @param id
     * @return LowTransportVo
     * @author fanxq
     * @date 2026/3/23
     * @description 根据id查询详情
     */
    LowTransportVo queryById(Long id);

    /**
     * @param type
     * @return Map<String,Integer>
     * @author fanxq
     * @date 2026/3/25
     * @description 当日/本月/上月/近三月数据查询
     */
    Map<String, Integer> getCount(String type);

    /**
     * @param startTime
	 * @param endTime
     * @return Map<String,Integer>
     * @author fanxq
     * @date 2026/3/25
     * @description 一段时间范围内的数据
     */
    Map<String, Integer> getCountByTime(String startTime, String endTime);

    /**
     * @param type
     * @return List<NameValue>
     * @author fanxq
     * @date 2026/3/25
     * @description 当日/本月/上月/近三月的清洁运输比例
     */
    List<NameValue> getCleanTransportData(String type);

    /**
     * @param startTime
	 * @param endTime
     * @return List<NameValue>
     * @author fanxq
     * @date 2026/3/25
     * @description 一段时间范围内的清洁运输比例
     */
    List<NameValue> getCleanTransportDataByTime(String startTime, String endTime);

    /**
     * @param type
     * @return List<NameValue>
     * @author fanxq
     * @date 2026/3/26
     * @description 当日/本月/上月/近三月的运输货物数量分布
     */
    List<NameValue> getTransportVolumeSum(String type);

    /**
     * @param startTime
	 * @param endTime
     * @return List<NameValue>
     * @author fanxq
     * @date 2026/3/26
     * @description 一段时间范围内的运输货物数量分布
     */
    List<NameValue> getTransportVolumeSumByTime(String startTime, String endTime);

    /**
     * @param type
     * @return List<NameValue>
     * @author fanxq
     * @date 2026/3/26
     * @description 当日/本月/上月/近三月的车型载货量
     */
    List<NameValue> getTransportVolumeSumEmission(String type);

    /**
     * @param startTime
	 * @param endTime
     * @return List<NameValue>
     * @author fanxq
     * @date 2026/3/26
     * @description 一段时间范围内的车型载货量
     */
    List<NameValue> getTransportVolumeSumEmissionByTime(String startTime, String endTime);
}
