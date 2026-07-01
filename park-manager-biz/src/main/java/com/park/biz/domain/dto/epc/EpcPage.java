package com.park.biz.domain.dto.epc;

import lombok.Data;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/26
 */
@Data
public class EpcPage {

    private Long total;

    private Long page;

    private Long pagesize;
}
