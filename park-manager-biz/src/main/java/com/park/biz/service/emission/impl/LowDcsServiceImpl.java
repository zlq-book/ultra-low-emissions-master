package com.park.biz.service.emission.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.emission.LowDcsBo;
import com.park.biz.domain.dto.CemsDto;
import com.park.biz.domain.dto.DcsDataDto;
import com.park.biz.domain.dto.DcsDto;
import com.park.biz.domain.entity.emission.LowDcs;
import com.park.biz.domain.vo.emission.LowCemsVo;
import com.park.biz.domain.vo.emission.LowDcsReportVo;
import com.park.biz.domain.vo.emission.LowDcsVo;
import com.park.biz.manager.InfluxDbManager;
import com.park.biz.mapper.LowDcsMapper;
import com.park.biz.service.emission.ILowDcsService;
import com.park.biz.third.bluetron.BluetronApiManager;
import com.park.biz.third.bluetron.resp.BluetronAttributeListResp;
import com.park.biz.third.bluetron.resp.BluetronAttributeResp;
import com.park.biz.third.bluetron.resp.BluetronCurrentListResp;
import com.park.biz.third.bluetron.resp.BluetronCurrentResp;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.low.CemsEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.DateUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @ClassName LowDcsServiceImpl
 * @Description TODO
 * @Author fanxq
 * @Date 2026/4/22 16:07
 * @Version 1.0
 */
@Service
@RequiredArgsConstructor
public class LowDcsServiceImpl extends ServicePlusImpl<LowDcsMapper, LowDcs, LowDcsVo> implements ILowDcsService {

    private final BluetronApiManager bluetronApiManager;
    private final InfluxDbManager influxDbManager;

    @Override
    public TableDataInfo<LowDcsVo> queryPageList(LowDcsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<LowDcs> lqw = buildQueryWrapper(bo);
        Page<LowDcsVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public void synBluetronAttributeData() {
        Integer pageIndex = 1;
        Integer pageSize = 10;
        List<BluetronAttributeResp> allDataList = new ArrayList<>();
        int total = 0;
        do {
            BluetronAttributeListResp resp = bluetronApiManager.api_instance(pageIndex.toString(), pageSize.toString());
            if (resp != null && resp.getData() != null) {
                allDataList.addAll(resp.getData());

                if (resp.getTotal() != null) {
                    total = resp.getTotal();
                }
            }
            pageIndex++;
        }while (allDataList.size() < total);
        List<LowDcs> lowDcsList = allDataList.stream()
            .map(attr -> {
                LowDcs dcs = new LowDcs();
                dcs.setSensorName(attr.getDisplayName());
                dcs.setSensorCode(attr.getEnName());
                return dcs;
            }).collect(Collectors.toList());
        for(LowDcs dcs : lowDcsList){
            validEntityBeforeSave(dcs);
            baseMapper.insert(dcs);
        }
    }

    @Override
    public void synBluetronCurrentData() {
        List<String> codeList = baseMapper.getSensorCode();
        int batchSize = 500;
        List<List<String>> partitions = CollUtil.split(codeList, batchSize);
        for (int i = 0; i < partitions.size(); i++) {
            List<String> batch = partitions.get(i);
            handleApiRequest(batch);
        }
    }

    @Override
    public List<LowDcsReportVo> reportDcsData(List<LowDcsBo> listBo) {
        List<LowDcsReportVo> reportVos = new ArrayList<>();
        for(LowDcsBo bo : listBo){
            if(1 == bo.getSearchType()){
                bo.setSearchEndTime(new Date());
                bo.setSearchStartTime(new Date(bo.getSearchEndTime().getTime() - 30 * 60 * 1000));
            }
            List<DcsDto> dcsDtos = influxDbManager.queryDcs(bo);
            LowDcsReportVo reportVo = new LowDcsReportVo();
            reportVo.setName(bo.getSensorName());
            reportVo.setUnit(bo.getUnit());
            reportVo.setList(dcsDtos);
            reportVos.add(reportVo);
        }
        return reportVos;
    }

    @Override
    public List<LowDcsVo> queryList(LowDcsBo bo) {
        LambdaQueryWrapper<LowDcs> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    public List<LowCemsVo> cemsDataList(LowDcsBo bo) {
        List<CemsDto> pojo;
        if(1 == bo.getSearchType()){
            bo.setSearchEndTime(new Date());
            bo.setSearchStartTime(new Date(bo.getSearchEndTime().getTime() - 60 * 60 * 1000));
            pojo = influxDbManager.queryCems(bo);
        }else {
            pojo = influxDbManager.meanGroupQueryCems(bo);
        }

        if (pojo == null || pojo.isEmpty()) {
            return new ArrayList<>();
        }

        // 1. 修改这里：按照 create_time 字段进行分组
        Map<Object, List<CemsDto>> groupedByCreateTime;
        if(1 == bo.getSearchType()){
            groupedByCreateTime = pojo.stream()
                .collect(Collectors.groupingBy(CemsDto::getCreate_time));
        }else {
            groupedByCreateTime = pojo.stream()
                .collect(Collectors.groupingBy(cems ->
                    cems.getTime().toString().replace("T", " ").replace("Z", "")
                ));
        }

        List<LowCemsVo> result = new ArrayList<>();
        for (Map.Entry<Object, List<CemsDto>> entry : groupedByCreateTime.entrySet()) {
            LowCemsVo vo = new LowCemsVo();
            // 2. 将分组用的 create_time 设置到 VO 中
            vo.setCreateTime(entry.getKey().toString());
            vo.setPoint(bo.getPoint());

            // 3. 遍历该时间点下的所有指标，进行字段映射
            for (CemsDto dto : entry.getValue()) {
                String alias = dto.getAlias();
                if (dto.getSensor_value() == null) continue;

                try {
                    BigDecimal value = new BigDecimal(dto.getSensor_value());
                    switch (alias) {
                        case "SO2": vo.setSo2(value); break;
                        case "particles": vo.setParticles(value); break;
                        case "NOx": vo.setNox(value); break;
                        case "HCL": vo.setHcl(value); break;
                        case "CO": vo.setCo(value); break;
                        case "NH3": vo.setNh3(value); break;
                        case "O2": vo.setO2(value); break;
                        case "temperature": vo.setTemperature(value); break;
                        case "pressure": vo.setPressure(value); break;
                        case "flow": vo.setFlow(value); break;
                        default: break;
                    }
                } catch (NumberFormatException e) {
                    // 忽略非数字的脏数据
                }
            }
            result.add(vo);
        }

        // 4. 按照 createTime 字符串排序（如果你的 createTime 格式是 yyyy-MM-dd HH:mm:ss，字符串排序即时间排序）
        result.sort(Comparator.comparing(LowCemsVo::getCreateTime));

        return result;
    }

    @Override
    public List<LowDcsReportVo> reportCemsData(LowDcsBo bo) {
        List<LowDcsReportVo> result = new ArrayList<>();
        List<CemsDto> pojo;
        if(1 == bo.getSearchType()){
            bo.setSearchEndTime(new Date());
            bo.setSearchStartTime(new Date(bo.getSearchEndTime().getTime() - 60 * 60 * 1000));
            pojo = influxDbManager.queryCems(bo);
        }else {
            pojo = influxDbManager.meanGroupQueryCems(bo);
        }

        if (pojo == null || pojo.isEmpty()) {
            return new ArrayList<>();
        }

        Map<String, List<CemsDto>> groupedData = pojo.stream()
            .collect(Collectors.groupingBy(CemsDto::getAlias));

        for (CemsEnum item : CemsEnum.values()) {
            String code = item.getCode();
            List<CemsDto> rawList = groupedData.get(code);
            if (rawList != null && !rawList.isEmpty()) {
                List<DcsDto> currentGasList = rawList.stream()
                    .map(cems -> {
                        // 执行对象转换 (CemsDto -> DcsDto)
                        DcsDto dcs = new DcsDto();
                        dcs.setTime(cems.getTime());
                        dcs.setCreate_time(cems.getCreate_time());
                        String val = cems.getSensor_value();
                        if (val != null && !val.isEmpty()) {
                            dcs.setSensor_value(val);
                        } else {
                            dcs.setSensor_value(null); // 或者 null，视前端展示需求而定
                        }
                        return dcs;
                    })
                    .collect(Collectors.toList());
                if (!currentGasList.isEmpty()) {
                    LowDcsReportVo vo = new LowDcsReportVo();
                    vo.setName(item.getName());
                    vo.setUnit(item.getUnit());
                    vo.setList(currentGasList);
                    result.add(vo);
                }
            }
        }
        return result;
    }

    private void handleApiRequest(List<String> codes) {
        try {
            List<String> list = new ArrayList<>();
            for(String s : codes){
                String result = "system.RemoteCollector.realtime.system." + s;
                list.add(result);
            }
            BluetronCurrentListResp resp = bluetronApiManager.api_current(list);
            if(null != resp){
                for (Map.Entry<String, BluetronCurrentResp> entry : resp.getData().entrySet()) {
                    BluetronCurrentResp currentResp = entry.getValue();
                    String value = currentResp.getValue();
                    if(null == value){
                        continue;
                    }
                    if(!isNumeric(value)){
                        continue;
                    }
                    String name = currentResp.getName();
                    Long time = currentResp.getTimeStamp();
                    Instant instant = Instant.ofEpochMilli(time);
                    LocalDateTime localDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                    String timeStr = localDateTime.format(formatter);
                    int lastDotIndex = name.lastIndexOf(".");
                    String result = (lastDotIndex != -1) ? name.substring(lastDotIndex + 1) : name;
                    baseMapper.updateBySensorCode(currentResp.getValue(),new Date(time),result);
                    LowDcs lowDcs = baseMapper.selectOne(
                        Wrappers.<LowDcs>query().lambda()
                            .eq(LowDcs::getDelFlag, DelFlagEnum.OK.getCode())
                            .eq(LowDcs::getSensorCode, result)
                    );
                    if(null != lowDcs){
                        DcsDataDto dcsDataDto = LowDcs.convertToDcsDataDto(lowDcs);
                        dcsDataDto.setCreate_time(timeStr);
                        dcsDataDto.setTimestamp(time.toString());
                        dcsDataDto.setSensor_value(Double.parseDouble(currentResp.getValue()));
                        influxDbManager.insertDCS(dcsDataDto);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            // 尝试转换为 double，因为传感器数据通常包含小数
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private LambdaQueryWrapper<LowDcs> buildQueryWrapper(LowDcsBo bo) {
        LambdaQueryWrapper<LowDcs> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
        lqw.eq(bo.getWorkUnit() != null, LowDcs::getWorkUnit, bo.getWorkUnit());
        lqw.eq(bo.getPoint() != null, LowDcs::getPoint, bo.getPoint());
        lqw.eq(bo.getDataType() != null, LowDcs::getDataType,bo.getDataType());
        lqw.orderByAsc(LowDcs::getId);
        return lqw;
    }

    private void validEntityBeforeSave(LowDcs entity) {
        LowDcs mod = baseMapper.selectOne(
            Wrappers.<LowDcs>query().lambda()
                .eq(LowDcs::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(LowDcs::getSensorCode, entity.getSensorCode())
        );

        if (mod != null && !mod.getId().equals(entity.getId())) {
            throw new ServiceException("已经存在相同数据");
        }
    }
}
