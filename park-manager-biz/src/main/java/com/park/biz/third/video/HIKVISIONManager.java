package com.park.biz.third.video;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.hikvision.artemis.sdk.ArtemisHttpUtil;
import com.hikvision.artemis.sdk.config.ArtemisConfig;
import com.park.biz.third.video.config.HIKVISIONConfig;
import com.park.biz.third.video.constant.HIKVISIONConstant;
import com.park.biz.third.video.req.HIKVISIONCameraReq;
import com.park.biz.third.video.req.HIKVISIONQueryDeviceReq;
import com.park.biz.third.video.req.HIKVISIONQueryEventReq;
import com.park.biz.third.video.req.HIKVISIONQueryStationReq;
import com.park.biz.third.video.resp.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @ClassName HIKVISIONManager
 * @Description TODO
 * @Author fanxq
 * @Date 2024/12/2 15:38
 * @Version 1.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HIKVISIONManager {

    private final HIKVISIONConfig hikvisionConfig;

    public static void main(String[] args) {
        ArtemisConfig artemisConfig = new ArtemisConfig();
        artemisConfig.setHost("121.37.131.167:1443"); //平台（nginx）IP和端口
        artemisConfig.setAppKey("27636393"); //合作方key
        artemisConfig.setAppSecret("sOqLzdOhEHrKMdKvFvAj");//合作方Secret
        final String getSecurityApi = "/artemis" + "/api/resource/v1/regions"; // 接口地址
        Map<String, String> path = new HashMap<String, String>(2) {
            {
                put("https://", getSecurityApi);
            }
        };
        Map<String,String> querys = new HashMap<String,String>();//get请求的查询参数
        querys.put("pageNo", "1");
        querys.put("pageSize", "20");
        String body= JSON.toJSONString(querys);
        String result = ArtemisHttpUtil.doPostStringArtemis(path, body, null, null, HIKVISIONConstant.CONTENTTYPE);
//        String result = ArtemisHttpUtil.doGetArtemis(path, querys,  null, HIKVISIONConstant.CONTENTTYPE);
//        String result = ArtemisHttpUtil.doGetArtemis(artemisConfig,path, querys, null, null);
        System.out.println(result);
    }

    private void config(){
        ArtemisConfig artemisConfig = new ArtemisConfig();
        artemisConfig.setHost(hikvisionConfig.getHost()); //平台（nginx）IP和端口
        artemisConfig.setAppKey(hikvisionConfig.getAppKey()); //合作方key
        artemisConfig.setAppSecret(hikvisionConfig.getAppSecret());//合作方Secret
    }

    /**
     * @param
     * return List<String>
     * @author fanxq
     * @date 2024/12/6
     * @description 获取海康站点列表数据
     */
    public List<String> stationIdListData(){
        List<String> res = null;
        try {
            config();
            String stationDataApi = HIKVISIONConstant.ARTEMIS_PATH + HIKVISIONConstant.API_STATION;
            Map<String,String> path = new HashMap<String,String>(2){
                {
                    put("https://",stationDataApi);
                }
            };
            HIKVISIONQueryStationReq req = new HIKVISIONQueryStationReq();
            req.setPageNo(1);
            req.setPageSize(100);
            req.setRegionId(hikvisionConfig.getRegionId());
            String body= JSON.toJSONString(req);
            String result = ArtemisHttpUtil.doPostStringArtemis(path, body, null, null, HIKVISIONConstant.CONTENTTYPE);
            Map data = JSON.parseObject(result, Map.class);
            if("0".equals(data.get("code").toString())){
                HIKVISIONListResp<HIKVISIONStationResp> list = JSON.parseObject(data.get("data").toString(), new TypeReference<HIKVISIONListResp<HIKVISIONStationResp>>() {});
                List<HIKVISIONStationResp> stationList = list.getList();
                res = stationList.stream().map(HIKVISIONStationResp::getStationId).collect(Collectors.toList());
            }
        } catch (Exception e) {
            log.error("请求海康站点列表接口 -> 刷新token,异常 -> {}", e);
        }

        return res;
    }

    /**
     * @param
     * return List<HIKVISIONDeviceResp>
     * @author fanxq
     * @date 2024/12/6
     * @description 获取海康设备列表数据
     */
    public List<HIKVISIONDeviceResp> deviceListData(){
        List<HIKVISIONDeviceResp> deviceList = new ArrayList<>();
        try {
            config();
            String url = HIKVISIONConstant.ARTEMIS_PATH + HIKVISIONConstant.API_DEVICE;
            Map<String,String> path = new HashMap<String,String>(2){
                {
                    put("https://",url);
                }
            };
            HIKVISIONQueryDeviceReq req = new HIKVISIONQueryDeviceReq();
            req.setPageNo(1);
            req.setPageSize(100);
            req.setRegionIndexCode(hikvisionConfig.getWasteWaterRegionId());
            String body= JSON.toJSONString(req);
            String result = ArtemisHttpUtil.doPostStringArtemis(path, body, null, null, HIKVISIONConstant.CONTENTTYPE);
            Map data = JSON.parseObject(result, Map.class);
            if("0".equals(data.get("code").toString())){
                HIKVISIONListResp<HIKVISIONDeviceResp> list = JSON.parseObject(data.get("data").toString(), new TypeReference<HIKVISIONListResp<HIKVISIONDeviceResp>>() {});
                deviceList = list.getList();
            }
        } catch (Exception e) {
            log.error("请求海康设备列表接口 -> 刷新token,异常 -> {}", e);
        }
        return deviceList;
    }

    /**
     * @param
     * return List<HIKVISIONCameraResp>
     * @author fanxq
     * @date 2024/12/6
     * @description 获取海康设备通道列表数据
     */
    public List<HIKVISIONCameraResp> cameraListData(){
        List<HIKVISIONCameraResp> cameraList = new ArrayList<>();
        try {
            config();
            String url = HIKVISIONConstant.ARTEMIS_PATH + HIKVISIONConstant.API_CAMERAS;
            Map<String,String> path = new HashMap<String,String>(2){
                {
                    put("https://",url);
                }
            };
            HIKVISIONQueryDeviceReq req = new HIKVISIONQueryDeviceReq();
            req.setPageNo(1);
            req.setPageSize(100);
            req.setRegionIndexCode(hikvisionConfig.getWasteWaterRegionId());
            String body= JSON.toJSONString(req);
            String result = ArtemisHttpUtil.doPostStringArtemis(path, body, null, null, HIKVISIONConstant.CONTENTTYPE);
            Map data = JSON.parseObject(result, Map.class);
            if("0".equals(data.get("code").toString())){
                HIKVISIONListResp<HIKVISIONCameraResp> list = JSON.parseObject(data.get("data").toString(), new TypeReference<HIKVISIONListResp<HIKVISIONCameraResp>>() {});
                cameraList = list.getList();
            }
        } catch (Exception e) {
            log.error("请求海康设备通道列表接口 -> 刷新token,异常 -> {}", e);
        }
        return cameraList;
    }

    /**
     * @param
     * return List<HIKVISIONAlarmResp>
     * @author fanxq
     * @date 2024/12/6
     * @description 获取海康报警列表数据
     */
    public List<HIKVISIONAlarmResp> alarmListData(){
        List<HIKVISIONAlarmResp> alarmList = new ArrayList<>();
        try {
            List<String> stationList = stationIdListData();
            String eventDataApi = HIKVISIONConstant.ARTEMIS_PATH + HIKVISIONConstant.API_EVENTQUERYPAGE;
            Map<String,String> path = new HashMap<String,String>(2){
                {
                    put("https://",eventDataApi);
                }
            };
            SimpleDateFormat dateFormat= new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String end = dateFormat.format(new Date());
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(dateFormat.parse(end));
            calendar.add(Calendar.HOUR_OF_DAY, -2);
            String start = dateFormat.format(calendar.getTime());
            HIKVISIONQueryEventReq req = new HIKVISIONQueryEventReq();
            req.setPageNo(1);
            req.setPageSize(100);
            req.setStartTime(start);
            req.setEndTime(end);
            req.setStationIdList(stationList);
            String body= JSON.toJSONString(req);
            String result = ArtemisHttpUtil.doPostStringArtemis(path, body, null, null, HIKVISIONConstant.CONTENTTYPE);
            Map data = JSON.parseObject(result, Map.class);
            if("0".equals(data.get("code").toString())){
                HIKVISIONListResp<HIKVISIONAlarmResp> list = JSON.parseObject(data.get("data").toString(), new TypeReference<HIKVISIONListResp<HIKVISIONAlarmResp>>() {});
                alarmList = list.getList();
            }
        } catch (Exception e) {
            log.error("请求海康报警列表接口 -> 刷新token,异常 -> {}", e);
        }
        return alarmList;
    }

    /**
     * @param cameraIndexCode
     * return HIKVISIONCameraUrlResp
     * @author fanxq
     * @date 2024/12/6
     * @description 获取海康实时视频url
     */
    public HIKVISIONCameraUrlResp previewURLs(String cameraIndexCode){
        HIKVISIONCameraUrlResp resp = new HIKVISIONCameraUrlResp();
        try {
            config();
            String url = HIKVISIONConstant.ARTEMIS_PATH + HIKVISIONConstant.API_PREVIEWURLS;
            Map<String,String> path = new HashMap<String,String>(2){
                {
                    put("https://",url);
                }
            };
            HIKVISIONCameraReq req = new HIKVISIONCameraReq();
            req.setCameraIndexCode(cameraIndexCode);
            req.setStreamType(0);
            req.setProtocol("ws");
            req.setTransmode(1);
            String body= JSON.toJSONString(req);
            String result = ArtemisHttpUtil.doPostStringArtemis(path, body, null, null, HIKVISIONConstant.CONTENTTYPE);
            Map data = JSON.parseObject(result, Map.class);
            if("0".equals(data.get("code").toString())){
                resp = JSON.parseObject(data.get("data").toString(), new TypeReference<HIKVISIONCameraUrlResp>() {});
            }
        } catch (Exception e) {
            log.error("请求海康实时视频url接口 -> 刷新token,异常 -> {}", e);
        }
        return resp;
    }

    /**
     * @param cameraIndexCode
     * @param beginTime
     * @param endTime
     * return HIKVISIONCameraUrlResp
     * @author fanxq
     * @date 2024/12/6
     * @description 获取海康历史视频url
     */
    public HIKVISIONCameraUrlResp playbackURLs(String cameraIndexCode, Date beginTime, Date endTime){
        HIKVISIONCameraUrlResp resp = new HIKVISIONCameraUrlResp();
        try {
            config();
            String url = HIKVISIONConstant.ARTEMIS_PATH + HIKVISIONConstant.API_PLAYBACKURLS;
            Map<String,String> path = new HashMap<String,String>(2){
                {
                    put("https://",url);
                }
            };
            DateFormat dft = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");
            String begin = dft.format(beginTime);
            String end = dft.format(endTime);
            HIKVISIONCameraReq req = new HIKVISIONCameraReq();
            req.setCameraIndexCode(cameraIndexCode);
            req.setBeginTime(begin);
            req.setEndTime(end);
            req.setRecordLocation("1");
            req.setProtocol("ws");
            String body= JSON.toJSONString(req);
            String result = ArtemisHttpUtil.doPostStringArtemis(path, body, null, null, HIKVISIONConstant.CONTENTTYPE);
            Map data = JSON.parseObject(result, Map.class);
            if("0".equals(data.get("code").toString())){
                resp = JSON.parseObject(data.get("data").toString(), new TypeReference<HIKVISIONCameraUrlResp>() {});
            }
        } catch (Exception e) {
            log.error("请求海康历史视频url接口 -> 刷新token,异常 -> {}", e);
        }
        return resp;
    }

    /**
     * @param magicUrl
     * return String
     * @author fanxq
     * @date 2024/12/17
     * @description 海康url转换
     */
    public String urlBase(String magicUrl){
        String resultUrl = "";
        try {
            String url = HIKVISIONConstant.ARTEMIS_PATH + HIKVISIONConstant.API_BASE64;
            Map<String,String> path = new HashMap<String,String>(2){
                {
                    put("https://",url);
                }
            };
            Map<String,String> querys = new HashMap<>();//get请求的查询参数
            querys.put("url", magicUrl);
            String result = ArtemisHttpUtil.doGetArtemis(path, querys,  null, HIKVISIONConstant.CONTENTTYPE);
            Map data = JSON.parseObject(result, Map.class);
            if("0".equals(data.get("code").toString())){
                resultUrl = JSON.parseObject(data.get("data").toString(), new TypeReference<String>() {});
            }
        } catch (Exception e) {
            log.error("请求海康url转换接口 -> 刷新token,异常 -> {}", e);
        }
        return resultUrl;
    }
}
