package com.park.biz.manager;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.biz.third.Upstream.UpstreamDataApiManager;
import com.park.biz.third.Upstream.req.AssociatedDeviceDto;
import com.park.biz.third.Upstream.req.EnterpriseBasicInfoDto;
import com.park.biz.third.Upstream.req.ValveMonitorInfoDto;
import com.park.biz.third.Upstream.resp.UpstreamDataResp;
import com.park.biz.third.Upstream.utils.AddressUtil;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.mapper.DrainDeviceRelationMapper;
import com.park.biz.mapper.DrainValveMapper;
import com.park.common.enums.DelFlagEnum;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @Description: 上流数据处理
 * @Author: 王海林
 * @Date: 2023/11/16
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UpstreamDataManager {
    //企业基础信息
    private final CompanyMapper companyMapper;
    //设备关联企业
    private final DrainDeviceRelationMapper deviceRelationMapper;
    //阀门数据信息
    private final DrainValveMapper drainValveMapper;
    //企业信息上报
    private final UpstreamDataApiManager upstreamDataApiManager;

    //获取所有企业数据
    public List<Company> getCompanyData(){
        List<Company> companyList = companyMapper.selectList(Wrappers.<Company>query().lambda()
            .eq(Company::getDelFlag, DelFlagEnum.OK.getCode()));
        return companyList;
    };


    //获取企业关联设备信息
    public List<AssociatedDeviceDto> getValverelationInfo(){
        List<AssociatedDeviceDto> valverelationInfo = drainValveMapper.getValverelationInfo().stream().filter(info -> info.getFmmc() != "珀莱雅雨水排口数采仪（埭溪）" &&
            info.getFmmc() != "华宝油墨雨水排口数采仪（埭溪）").collect(Collectors.toList());
        return valverelationInfo;
    }


    //获取阀门监控信息
    public List<ValveMonitorInfoDto> getValveOperationLog(){
        List<ValveMonitorInfoDto> valveOperationLog = drainValveMapper.getValveOperationLog().stream().filter(info -> info.getSbxh() != "6L35177C3SK714QU" &&
            info.getSbxh() != "J65LQB47N0620Z6K").collect(Collectors.toList());
        return valveOperationLog;
    }

    //企业数据转换
    public List<EnterpriseBasicInfoDto> CompanyDataConversion(List<Company> companyList){
        if (companyList.isEmpty()){
            return null;
        }
        List<EnterpriseBasicInfoDto> enterpriseList = new ArrayList<>();
        companyList.stream().forEach(enterprise ->{
            if(enterprise != null){
                EnterpriseBasicInfoDto enterpriseBasicInfoDto = new EnterpriseBasicInfoDto();
                enterpriseBasicInfoDto.setQymc(enterprise.getCompanyName());
                enterpriseBasicInfoDto.setTyshxydm(enterprise.getCompanyCreditCode());
                enterpriseBasicInfoDto.setSssf("浙江省");
                enterpriseBasicInfoDto.setSsds(AddressUtil.resolveAddress(enterprise.getCompanyPosition()).getCity());
                enterpriseBasicInfoDto.setSsqx(AddressUtil.resolveAddress(enterprise.getCompanyPosition()).getCounty());
                enterpriseList.add(enterpriseBasicInfoDto);
            }
        });
        return enterpriseList;
    }
    //企业基础信息同步到省上游
    public void CompanyDataSync(){
        UpstreamDataResp upstreamDataResp = upstreamDataApiManager.api_enterinfo(CompanyDataConversion(getCompanyData()));
        if (upstreamDataResp.getStatus().equals("success")){
            log.info("企业数据同步成功");
        }
    }

    //企业关联设备信息同步到省上游
    public void valverelationDataSync(){
        UpstreamDataResp upstreamDataResp = upstreamDataApiManager.api_valverelation(getValverelationInfo());
        if (upstreamDataResp.getStatus().equals("success")){
            log.info("企业关联设备信息同步成功");
        }
    }

    //阀门监控信息同步到省上游
    public void operationlogDataSync(){
        List<ValveMonitorInfoDto> valveOperationLog = getValveOperationLog();
        valveOperationLog.forEach(oper->{
            oper.setJkxh(String.valueOf(UUID.randomUUID()));
        });
        //System.out.println(valveOperationLog+"============");
        UpstreamDataResp upstreamDataResp = upstreamDataApiManager.api_operationlog(valveOperationLog);
        if (upstreamDataResp.getStatus().equals("success")){
            log.info("阀门监控信息同步成功");
        }
    }

}
