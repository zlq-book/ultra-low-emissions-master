package com.park.activiti.domain.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @Author: WenWeiJing
 * @Date: 2022/1/17
 */
@Data
public class SelectValue implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private String value;
}
