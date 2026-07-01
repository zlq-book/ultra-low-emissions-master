package com.park.biz.third.Upstream.resp;

import lombok.Data;

@Data
public class UpstreamDataResp {
    /**
     * 状态
     */
    private String status;

    /**
     * 信息
     */
    private String message;
}
