package com.park.biz.third.bluetron.resp;

import lombok.Data;

import java.util.Map;

/**
 * @ClassName BluetronCurrentListResp
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/17 9:55
 * @Version 1.0
 */
@Data
public class BluetronCurrentListResp {

    private int code;

    private String message;

    private Map<String, BluetronCurrentResp> data;
}
