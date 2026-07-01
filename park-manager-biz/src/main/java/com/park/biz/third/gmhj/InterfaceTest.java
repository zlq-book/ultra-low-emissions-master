package com.park.biz.third.gmhj;

import com.park.biz.third.gmhj.util.SignClient;

import java.util.HashMap;
import java.util.Map;

import cn.hutool.core.date.DateUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class InterfaceTest {

    //获取河长设备列表
    public static void test1() {
        long time = System.currentTimeMillis();
        Map<String, String> param = new HashMap<>();
        param.put("timestamp", String.valueOf(time));
        param.put("appid", "zjhk7f30ca5bh");
        param.put("secretKey", "fd868dd3-e91e-042d-a874-0cf21a817a2a");
        try {
            Map reqParam = SignClient.sign(param);
            String jsonObject = HttpUtil.get("http://www.iot-env.com/gmhj/output/queryBaseFacilityList",
                reqParam);
            System.out.println(jsonObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        //河长
//        test1();
//        test5();
//        //井下
//        test3();
//        test4();
//        test2();
        getValveStatus();
    }

    //获取视频播放地址
    public static void test2() {
        long time = System.currentTimeMillis();
        Map<String, String> param = new HashMap<>();
        param.put("camera", "J13740128");
        param.put("timestamp", String.valueOf(time));
        param.put("appid", "zjhk7f30ca5bh");
        param.put("secretKey", "fd868dd3-e91e-042d-a874-0cf21a817a2a");
        try {
            Map reqParam = SignClient.sign(param);
            String jsonObject = HttpUtil.post("http://www.iot-env.com/gmhj/output/getViodeAddress",
                reqParam);
            System.out.println(jsonObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //获取井下设备列表
    public static void test3() {
        long time = System.currentTimeMillis();
        Map<String, String> param = new HashMap<>();
        param.put("timestamp", String.valueOf(time));
        param.put("appid", "zjhk7f30ca5bh");
        param.put("secretKey", "fd868dd3-e91e-042d-a874-0cf21a817a2a");
        try {
            Map reqParam = SignClient.sign(param);
            Object jsonObject = HttpUtil.post("http://www.iot-env.com/gmhj/output/queryYzWellFacilityList",
                reqParam);
            System.out.println(jsonObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //获取井下设备历史数据
    public static void test4() {
        long time = System.currentTimeMillis();
        Map<String, String> param = new HashMap<>();
        param.put("id", "Y121301");
        param.put("startDt", "2022-01-01 00:00:00");
        param.put("endDt", "2022-01-11 00:00:00");
        param.put("pageNumber", "1");
        param.put("pageSize", "50");
        param.put("timestamp", String.valueOf(time));
        param.put("appid", "zjhk7f30ca5bh");
        param.put("secretKey", "fd868dd3-e91e-042d-a874-0cf21a817a2a");
        try {
            Map reqParam = SignClient.sign(param);
            Object jsonObject = HttpUtil.post("http://www.iot-env.com/gmhj/output/queryYzWellDataList",
                reqParam);
            System.out.println(jsonObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //获取河长历史数据
    public static void test5() {
        long time = System.currentTimeMillis();
        Map<String, String> param = new HashMap<>();
        param.put("id", "H621365");
        param.put("startDt", "2022-01-13 10:00:00");
        param.put("endDt", "2022-01-13 10:05:00");
        param.put("pageNumber", "1");
        param.put("pageSize", "100");
        param.put("timestamp", String.valueOf(time));
        param.put("appid", "zjhk7f30ca5bh");
        param.put("secretKey", "fd868dd3-e91e-042d-a874-0cf21a817a2a");
        try {
            Map reqParam = SignClient.sign(param);
            Object jsonObject = HttpUtil.post("http://www.iot-env.com/gmhj/output/queryBizMonitorList",
                reqParam);
            System.out.println(jsonObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //手动开启水泵(共2个水泵)
    public static void test6() {
        long time = System.currentTimeMillis();
        Map<String, String> param = new HashMap<>();
        param.put("timestamp", String.valueOf(time));
        param.put("appid", "zjhk7f30ca5bh");
        param.put("secretKey", "fd868dd3-e91e-042d-a874-0cf21a817a2a");
        param.put("id", "Y121301");
        param.put("status", "16");//status的值范围: 水泵1开:16, 水泵2开:32, 2个都开:48, 2个都关0
        try {
            Map reqParam = SignClient.sign(param);
            Object jsonObject = HttpUtil.post("http://www.iot-env.com/gmhj/output/setValveStatus",
                reqParam);
            System.out.println(jsonObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getValveStatus() {
        Long time = System.currentTimeMillis();
        Map<String, String> param = new HashMap<>();
        param.put("timestamp", time.toString());
        param.put("appid", "zjhk7f30ca5bh");
        param.put("secretKey", "fd868dd3-e91e-042d-a874-0cf21a817a2a");
        param.put("id", "Y121343");
        try {
            Map reqParam = SignClient.sign(param);
            long timeMillis1 = System.currentTimeMillis();
            HttpResponse httpResponse = HttpRequest.get("https://www.iot-env.com/gmhj/output/getValveStatus").form(reqParam).execute();
            long timeMillis2 = System.currentTimeMillis();
            log.info("getValveStatus -> httpResponse:{}", httpResponse);
            log.info("getValveStatus -> 请求前时间:{}", DateUtil.date(timeMillis1));
            log.info("getValveStatus -> 请求后时间:{}", DateUtil.date(timeMillis2));
            log.info("getValveStatus -> 请求时间:{}", timeMillis2 - timeMillis1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
