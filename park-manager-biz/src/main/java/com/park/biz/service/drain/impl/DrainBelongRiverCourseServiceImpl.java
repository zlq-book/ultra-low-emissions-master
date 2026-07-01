package com.park.biz.service.drain.impl;

import com.park.biz.domain.entity.drain.DrainBelongRiverCourse;
import com.park.biz.mapper.DrainBelongRiverCourseMapper;
import com.park.biz.service.drain.DrainBelongRiverCourseService;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 所属河道
 * @author whl
 * @date 2024-01-26
 *
 **/
@Service
@RequiredArgsConstructor
public class DrainBelongRiverCourseServiceImpl
    extends ServicePlusImpl<DrainBelongRiverCourseMapper, DrainBelongRiverCourse, DrainBelongRiverCourse>
    implements DrainBelongRiverCourseService {
}
