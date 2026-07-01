package com.park.biz.domain.dto.epc;

import lombok.Data;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/25
 */
@Data
public class EpcListResult {

    private Integer ret;

    private EpcPageListDto data;

    private String msg;


}
