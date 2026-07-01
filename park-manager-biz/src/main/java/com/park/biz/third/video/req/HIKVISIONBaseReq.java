package com.park.biz.third.video.req;

import lombok.Data;

/**
 * @ClassName HIKVISIONBaseReq
 * @Description TODO
 * @Author fanxq
 * @Date 2024/12/2 15:03
 * @Version 1.0
 */
@Data
public class HIKVISIONBaseReq {
    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer pageNo;
    /**
     * 每页返回的数据条数
     */
    private Integer pageSize;
}
