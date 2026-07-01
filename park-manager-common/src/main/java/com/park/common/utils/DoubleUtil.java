package com.park.common.utils;

import java.math.RoundingMode;

import cn.hutool.core.util.NumberUtil;

/*
 * @Description: double工具类型
 * @Date:  2022/2/24 - 00:08
 * @Author: park
 */
public class DoubleUtil {

    /**
     * 四舍五入
     *
     * @param num
     * @return
     */
    public static Double rounding(Double num) {
        if (num == null) {
            return num;
        }
        return NumberUtil.toBigDecimal(num).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
