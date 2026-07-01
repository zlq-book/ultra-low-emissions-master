package com.park.biz.domain.vo.emission;

import com.park.biz.domain.dto.DcsDto;
import lombok.Data;

import java.util.List;

/**
 * @ClassName LowDcsReportVo
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/27 14:27
 * @Version 1.0
 */
@Data
public class LowDcsReportVo {
    private String name;

    private List<DcsDto> list;

    private String unit;
}
