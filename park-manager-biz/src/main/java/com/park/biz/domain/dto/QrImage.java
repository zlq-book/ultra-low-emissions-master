package com.park.biz.domain.dto;

import lombok.Data;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： z
 * @date： 2022/3/25
 * @description：二维码图片
 * @modifiedBy： z
 * @version: 1.0
 */
@Data
public class QrImage {
    private byte[] bytes;

    private String name;
}
