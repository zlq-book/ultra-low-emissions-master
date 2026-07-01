package com.park.biz.domain.dto.epc;

import lombok.Data;

import java.util.List;

/**
 * 环保码列表分页对象
 * @Author: WenWeiJing
 * @Date: 2022/2/26
 */
@Data
public class EpcPageListDto {

    private List<EpcCompanyDto> list;

    private EpcPage page_info;
}
