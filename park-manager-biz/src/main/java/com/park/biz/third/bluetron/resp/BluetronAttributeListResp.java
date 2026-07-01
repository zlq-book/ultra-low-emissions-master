package com.park.biz.third.bluetron.resp;

import lombok.Data;

import java.util.List;

/**
 * @ClassName BluetronAttributeResp
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/21 16:27
 * @Version 1.0
 */
@Data
public class BluetronAttributeListResp {

    private Integer total;

    private Integer pageSize;

    private Integer pageIndex;

    private List<BluetronAttributeResp> data;
}
