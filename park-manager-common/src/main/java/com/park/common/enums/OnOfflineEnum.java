package com.park.common.enums;

import lombok.Getter;
/**
 * 公共是否枚举
 */
@Getter
public enum OnOfflineEnum {
    OFFLINE(0, "离线"),
    ONLINE(1, "在线"),
    ;

    private final Integer code;
    private final String info;

    OnOfflineEnum(Integer code, String info) {
        this.code = code;
        this.info = info;
    }
}
