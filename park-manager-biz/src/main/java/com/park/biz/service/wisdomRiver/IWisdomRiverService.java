package com.park.biz.service.wisdomRiver;

import cn.hutool.http.HttpUtil;
import com.park.biz.domain.dto.wisdomRiver.WisdomRiverHttpResult;
import com.park.biz.domain.vo.wisdomRiver.WisdomRiverUrl;
import com.park.biz.manager.WaterQualityManager;
import com.park.biz.third.gmhj.config.GmhjConfig;
import com.park.common.core.domain.AjaxResult;
import com.park.common.exception.base.BaseException;
import com.park.common.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import org.apache.http.client.utils.HttpClientUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/16
 */
@Service
@RequiredArgsConstructor
public class IWisdomRiverService {

    private final GmhjConfig gmhjConfig;


//    /**
//     * 获取智慧河道所有模块路径
//     * @return
//     */
//    public AjaxResult<List<WisdomRiverUrl>> urlList(){
//
//        Map<String,Object> paramMap = new HashMap<>();
//        paramMap.put("usrAcct",gmhjConfig.getUser());
//        paramMap.put("usrPwd",gmhjConfig.getPassword());
//
//        String tokenUrl = gmhjConfig.getServerUrl() + gmhjConfig.getTokenUrl();
//
//        String post = HttpUtil.post(tokenUrl, paramMap);
//        WisdomRiverHttpResult wisdomRiverHttpResult = JsonUtils.parseObject(post, WisdomRiverHttpResult.class);
//        if(!wisdomRiverHttpResult.getCode().equals("000")){
//            throw new BaseException("调用智慧河道获取token接口失败");
//        }
//        Map<String, Object> data = wisdomRiverHttpResult.getData();
//        if(data==null){
//            throw new BaseException("获取智慧河道token接口无返回数据");
//        }
//        Object objToken = data.get("token");
//        if(objToken==null){
//            throw new BaseException("获取智慧河道token接口无返回数据");
//        }
//        String token = objToken.toString();
//
//        List<WisdomRiverUrl> wisdomRiverUrls = new ArrayList<>();
//
//        wisdomRiverUrls.add(new WisdomRiverUrl("监控大屏",
//            gmhjConfig.getServerUrl()+gmhjConfig.getScreenUrl()+"?token="+token));
//        wisdomRiverUrls.add(new WisdomRiverUrl("设备地图",
//            gmhjConfig.getServerUrl()+gmhjConfig.getMapUrl()+"?token="+token));
//        wisdomRiverUrls.add(new WisdomRiverUrl("设备信息",
//            gmhjConfig.getServerUrl()+gmhjConfig.getFacilityUrl()+"?token="+token));
//        wisdomRiverUrls.add(new WisdomRiverUrl("设备运维",
//            gmhjConfig.getServerUrl()+gmhjConfig.getMaintainUrl()+"?token="+token));
//        wisdomRiverUrls.add(new WisdomRiverUrl("数据汇总",
//            gmhjConfig.getServerUrl()+gmhjConfig.getCollectUrl()+"?token="+token));
//        wisdomRiverUrls.add(new WisdomRiverUrl("变更记录",
//            gmhjConfig.getServerUrl()+gmhjConfig.getChangeUrl()+"?token="+token));
//        wisdomRiverUrls.add(new WisdomRiverUrl("监测曲线",
//            gmhjConfig.getServerUrl()+gmhjConfig.getCurveUrl()+"?token="+token));
//        wisdomRiverUrls.add(new WisdomRiverUrl("监测数据",
//            gmhjConfig.getServerUrl()+gmhjConfig.getDetailUrl()+"?token="+token));
//
//
//        return AjaxResult.success(wisdomRiverUrls);
//    }



    /**
     * 获取智慧河道访问url
     * @return
     */
    public AjaxResult<String > getUrl(){

        Map<String,Object> paramMap = new HashMap<>();
        paramMap.put("usrAcct",gmhjConfig.getUser());
        paramMap.put("usrPwd",gmhjConfig.getPassword());

        String tokenUrl = gmhjConfig.getServerUrl() + gmhjConfig.getTokenUrl();

        String post = HttpUtil.post(tokenUrl, paramMap);
        WisdomRiverHttpResult wisdomRiverHttpResult = JsonUtils.parseObject(post, WisdomRiverHttpResult.class);
        if(!wisdomRiverHttpResult.getCode().equals("000")){
            throw new BaseException("调用智慧河道获取token接口失败");
        }
        Map<String, Object> data = wisdomRiverHttpResult.getData();
        if(data==null){
            throw new BaseException("获取智慧河道token接口无返回数据");
        }
        Object objToken = data.get("token");
        if(objToken==null){
            throw new BaseException("获取智慧河道token接口无返回数据");
        }
        String token = objToken.toString();

        return AjaxResult.success("ok",gmhjConfig.getServerUrl()+gmhjConfig.getIndexUrl()+"?token="+token);
    }
}
