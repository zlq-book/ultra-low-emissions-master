package com.park.biz.service.epc;

import cn.hutool.core.date.DateUtil;
import cn.hutool.http.HttpUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.biz.domain.dto.epc.EpcCompanyDto;
import com.park.biz.domain.dto.epc.EpcListResult;
import com.park.biz.domain.dto.epc.EpcPageListDto;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.vo.epc.EpcStatDay;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.third.epc.config.EpcConfig;
import com.park.common.core.domain.AjaxResult;
import com.park.common.enums.DelFlagEnum;
import com.park.common.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author: WenWeiJing
 * @Date: 2022/3/31
 */
@Service
@RequiredArgsConstructor
public class IEpcStatService {

    private final CompanyMapper companyMapper;

    private final EpcConfig epcConfig;


    /**
     * 企业环保码当日统计
     * @return
     */
    public AjaxResult<EpcStatDay> toDayStat(){

        EpcStatDay epcStatDay = new EpcStatDay();
        //查询企业列表
        List<Company> companies = companyMapper.selectList(Wrappers.<Company>query().lambda()
            .eq(Company::getDelFlag, DelFlagEnum.OK.getCode()));
        if (companies.isEmpty()) {
            return AjaxResult.success(epcStatDay);
        }

        Map<String, Company> companyMap = new HashMap<>();
        String code = "";
        for (Company company : companies) {
            code += (company.getCompanyCreditCode() + ",");
            companyMap.put(company.getCompanyCreditCode(), company);
        }
        code = code.substring(0, code.length() - 1);

        Long temptime = System.currentTimeMillis() / 1000;
        String pattrn = "yyyy-MM-dd";
        Calendar instance = Calendar.getInstance();
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("dsKeys", epcConfig.getDsKeys());
        paramMap.put("organization_code", code);//企业信用码
        paramMap.put("temptime", temptime);//时间戳
        String toDay = DateUtil.format(Calendar.getInstance().getTime(), pattrn);
        paramMap.put("end_time", toDay);//查询截止时间
        instance.add(Calendar.DAY_OF_YEAR, -1);//天数减1
        paramMap.put("start_time", DateUtil.format(instance.getTime(), pattrn));//查询开始时间
        paramMap.put("page", 1);//分页数量
        paramMap.put("pagesize", 9999);//分页条数

        String url = epcConfig.getServerUrl() + epcConfig.getEpcUrl();

        String post;
        try {
            post = HttpUtil.post(url, paramMap);
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error("调用查询环保码信息接口异常", null);
        }

        EpcListResult epcHttpResult = JsonUtils.parseObject(post, EpcListResult.class);

        //正常
        if (epcHttpResult.getRet().equals(200)) {

            EpcPageListDto epcPageListDto = epcHttpResult.getData();
            List<EpcCompanyDto> list = epcPageListDto.getList();
            if (list == null || list.isEmpty()) {
                return AjaxResult.success(epcStatDay);
            }

            Integer toDayRed = 0;
            Integer toDayYellow = 0;
            Integer toDayGreen = 0;
            Integer lastDayRed = 0;
            Integer lastDayYellow = 0;
            Integer lastDayGreen = 0;
            for (EpcCompanyDto  epcCompanyDto :list) {

                String date = epcCompanyDto.getYear() + "-" + epcCompanyDto.getMonth() + "-" + epcCompanyDto.getDay();

                if(date.equals(toDay) && epcCompanyDto.getEnvironmental_code_name().equals("绿码")){
                    toDayGreen++;
                }
                if(date.equals(toDay) && epcCompanyDto.getEnvironmental_code_name().equals("黄码")){
                    toDayYellow++;
                }
                if(date.equals(toDay) && epcCompanyDto.getEnvironmental_code_name().equals("红码")){
                    toDayRed++;
                }

                if(!date.equals(toDay) && epcCompanyDto.getEnvironmental_code_name().equals("绿码")){
                    lastDayGreen++;
                }
                if(!date.equals(toDay) && epcCompanyDto.getEnvironmental_code_name().equals("黄码")){
                    lastDayYellow++;
                }
                if(!date.equals(toDay) && epcCompanyDto.getEnvironmental_code_name().equals("红码")){
                    lastDayRed++;
                }
            }

            epcStatDay.setTotal(toDayRed+toDayYellow+toDayGreen);
            epcStatDay.setRedCount(toDayRed);
            epcStatDay.setGreenCount(toDayGreen);
            epcStatDay.setYellowCount(toDayYellow);

            if(lastDayRed>toDayRed){
                epcStatDay.setRedSub(lastDayRed-toDayRed);
            }
            if(toDayRed>lastDayRed){
                epcStatDay.setRedAdd(toDayRed-lastDayRed);
            }

            if(lastDayYellow>toDayYellow){
                epcStatDay.setYellowSub(lastDayYellow-toDayYellow);
            }
            if(toDayYellow>lastDayYellow){
                epcStatDay.setYellowAdd(toDayYellow-lastDayYellow);
            }


            if(lastDayGreen>toDayGreen){
                epcStatDay.setGreenSub(lastDayGreen-toDayGreen);
            }
            if(toDayGreen>lastDayGreen){
                epcStatDay.setGreenAdd(toDayGreen-lastDayGreen);
            }

            return  AjaxResult.success(epcStatDay);
        }else{
            return AjaxResult.error(epcHttpResult.getMsg(),null);
        }
    }
}
