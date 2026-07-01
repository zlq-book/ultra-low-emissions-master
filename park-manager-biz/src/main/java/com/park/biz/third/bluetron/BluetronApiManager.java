package com.park.biz.third.bluetron;

import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.park.biz.third.bluetron.config.BluetronConfig;
import com.park.biz.third.bluetron.constant.BluetronConstant;
import com.park.biz.third.bluetron.resp.BluetronAttributeListResp;
import com.park.biz.third.bluetron.resp.BluetronCurrentListResp;
import com.park.biz.third.bluetron.untils.SignUtil;
import com.park.biz.third.video.resp.HIKVISIONListResp;
import com.park.biz.third.video.resp.HIKVISIONStationResp;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName BluetronApiManager
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/10 14:38
 * @Version 1.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BluetronApiManager {

    private final BluetronConfig bluetronConfig;

    public BluetronAttributeListResp api_instance(String pageIndex, String pageSize){
        try{
            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            Map<String, Object> query = new HashMap<>();
            query.put("pageIndex", pageIndex);
            query.put("pageSize", pageSize);
            SignUtil.signHeader(BluetronConstant.API_INSTANCE,"GET",headers,query,bluetronConfig);
            String authorization = headers.get("Authorization");
            String url = bluetronConfig.getServerUrl() + BluetronConstant.API_INSTANCE;
            String result = HttpRequest.get(url)
                .header(Header.AUTHORIZATION, authorization)
                .header(Header.CONTENT_TYPE, BluetronConstant.CONTENT_TYPE)
                .form(query)
                .timeout(20000)
                .execute().body();
            Map data = JSON.parseObject(result, Map.class);
            if("200".equals(data.get("code").toString())){
                BluetronAttributeListResp resp = JSON.parseObject(data.get("data").toString(), new TypeReference<BluetronAttributeListResp>() {
                });
                return resp;
            }
        }catch (Exception e){
            log.error("获取当前实例创建的属性接口,异常 -> {}", e);
        }
        return null;
    }

    public BluetronCurrentListResp api_current(List<String> list){
        try{
            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            Map<String, Object> query = new HashMap<>();
            SignUtil.signHeader(BluetronConstant.API_CURRENT,"POST",headers,query,bluetronConfig);
            String authorization = headers.get("Authorization");
            String url = bluetronConfig.getServerUrl() + BluetronConstant.API_CURRENT;
            Map<String, Object> bodyMap = new HashMap<>();
//            bodyMap.put("inputs", Arrays.asList(
//                "system.RemoteCollector.test.system.testTAG0",
//                "system.RemoteCollector.test.system.testTAG1"
//            ));
            bodyMap.put("inputs", list);
            String jsonBody = JSONUtil.toJsonStr(bodyMap);
            String result = HttpRequest.post(url)
                .header(Header.AUTHORIZATION, authorization)
                .header(Header.CONTENT_TYPE, BluetronConstant.CONTENT_TYPE)
                .body(jsonBody)
                .timeout(20000)
                .execute().body();

            return JSON.parseObject(result, new TypeReference<BluetronCurrentListResp>() {});
        }catch (Exception e){
            log.error("查询对象属性的实时数据,异常 -> {}", e);
        }
        return null;
    }
}
