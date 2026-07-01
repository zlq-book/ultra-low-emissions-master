package com.park.biz.third.bluetron.resp;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @ClassName BluetronCurrentResp
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/17 9:56
 * @Version 1.0
 */
@Data
public class BluetronCurrentResp {

    private String name;

    private String value;

    private String status;

    @JsonProperty("timeStamp")
    private Long timeStamp;

    private String targetId;
}
