package com.park.biz.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.park.biz.domain.entity.transport.dbsjcj;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

/**
 * @ClassName DbsjcjMapper
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/18 10:57
 * @Version 1.0
 */
@DS("slave")
public interface DbsjcjMapper extends BaseMapperPlus<dbsjcj> {

    dbsjcj getData(@Param("startTime") String startTime, @Param("endTime") String endTime, @Param("license") String license);
}
