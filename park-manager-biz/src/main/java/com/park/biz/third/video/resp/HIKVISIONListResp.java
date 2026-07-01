package com.park.biz.third.video.resp;

import lombok.Data;

import java.util.List;

/**
 * @ClassName HIKVISIONListResp
 * @Description TODO
 * @Author fanxq
 * @Date 2024/12/2 16:00
 * @Version 1.0
 */
@Data
public class HIKVISIONListResp<T> {
    /**
     * 当前页码
     */
    private Integer pageNo;
    /**
     * 当前页的大小
     */
    private Integer pageSize;
    /**
     * 总条数
     */
    private Integer total;
    /**
     * 当前页的数据内容
     */
    private List<T> list;
}
