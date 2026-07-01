package com.park.common.utils;

import cn.hutool.core.util.RandomUtil;

/*
 * @Description: 编号工具类
 * @Date:  2022/1/18 - 09:42
 * @Author: park
 */
public class BizNoUtil {

    //浙环科
    private final static String XJGS = "XJGS";
    private final static String XJJH = "XJJH";
    private final static String XJRW = "XJRW";
    private final static String ZHKB = "ZHKB";

    private final static String FILL_STR = "0";

    /**
     * @Description: 转换编号为获取指定长度的字符, 往前补0
     * @Author: park
     * @Date: 2021/8/25
     */
    public static String getNum(int num, int count) {
        StringBuffer sb = new StringBuffer(String.valueOf(num));
        while (sb.length() < count) {
            sb.insert(0, FILL_STR);
        }
        return sb.toString();
    }

    /**
     * 获取巡检公司编号
     *
     * @return
     */
    public static String getPatrolCompanyNo(String lastNo) {
        StringBuffer str = new StringBuffer();
        str.append(XJGS);
        str.append(DateUtils.dateTimeNow("yyyy"));
        if(null == lastNo || lastNo.length() != 13){
            str.append("00001");
        }else {
            str.append(getNum(Integer.valueOf(lastNo.substring(lastNo.length()-5)) + 1, 5));
        }
        return str.toString();
    }

    /**
     * 获取巡检计划编号
     *
     * @return
     */
    public static String getPatrolPlanNo(String lastNo) {
        StringBuffer str = new StringBuffer();
        str.append(XJJH);
        str.append(DateUtils.dateTimeNow("yyyy"));
        if(null == lastNo || lastNo.length() != 13){
            str.append("00001");
        }else{
            str.append(getNum(Integer.valueOf(lastNo.substring(lastNo.length()-5)) + 1, 5));
        }
        return str.toString();
    }

    /**
     * 获取巡检任务编号
     *
     * @return
     */
    public static String getPatrolTaskNo() {
        StringBuffer str = new StringBuffer();
        str.append(XJRW);
        str.append(DateUtils.dateTimeNow("yyyyMMddHHmm"));
        str.append(RandomUtil.randomNumbers(4));
        return str.toString();
    }

    /**
     * 获取问题点位编号
     *
     * @return
     */
    public static String getProblemReportPointSo() {
        StringBuffer str = new StringBuffer();
        str.append(DateUtils.dateTimeNow("yyyyMMddHHmmss"));
        str.append(RandomUtil.randomNumbers(4));
        return str.toString();
    }

    /**
     * 获取泵站档案编号
     *
     * @return
     */
    public static String getPumpStationArchiveNo(String lastNo) {
        StringBuffer str = new StringBuffer();
        str.append(ZHKB);
        str.append(getNum(Integer.valueOf(lastNo.substring(4)) + 1, 4));
        return str.toString();
    }
}
