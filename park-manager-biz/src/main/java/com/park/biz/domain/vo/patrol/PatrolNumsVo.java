package com.park.biz.domain.vo.patrol;

import io.swagger.annotations.ApiModel;
import lombok.Data;

/**
 * 巡检维护数据 PatrolNumsVo
 *
 * @author wanghailin
 * @date 2023-12-28
 */
@Data
@ApiModel("巡检维护数据")
public class PatrolNumsVo {

    private Long accumulate;
    private Long annual;;
}
