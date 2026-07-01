package com.park.biz.service.cockpit;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.http.HttpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.activiti.domain.FlAlarmInfo;
import com.park.activiti.domain.FlReportInfo;
import com.park.activiti.mapper.FlAlarmInfoMapper;
import com.park.activiti.mapper.FlReportInfoMapper;
import com.park.biz.domain.dto.MonthStatsDto;
import com.park.biz.domain.dto.WaterQualityDto;
import com.park.biz.domain.dto.epc.EpcCompanyDto;
import com.park.biz.domain.dto.epc.EpcListResult;
import com.park.biz.domain.dto.epc.EpcPageListDto;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.company.CompanyDrainRecord;
import com.park.biz.domain.entity.company.CompanyUsewaterRecord;
import com.park.biz.domain.entity.drain.*;
import com.park.biz.domain.vo.cockpit.*;
import com.park.biz.manager.DeviceManager;
import com.park.biz.manager.WaterQualityManager;
import com.park.biz.mapper.*;
import com.park.biz.third.epc.config.EpcConfig;
import com.park.common.core.domain.AjaxResult;
import com.park.common.enums.AlarmPointTypeEnum;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.PointTypeEnum;
import com.park.common.enums.WaterQualityLevelEnum;
import com.park.common.enums.device.DeviceStatusEnum;
import com.park.common.enums.device.DeviceTypeEnum;
import com.park.common.enums.device.DrainTypeEnum;
import com.park.common.enums.device.WellTypeEnum;
import com.park.common.enums.eventCenter.AlarmInfoState;
import com.park.common.enums.eventCenter.ProblemType;
import com.park.common.exception.ServiceException;
import com.park.common.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class IParkCockpitService {

    private final WaterQualityManager waterQualityManager;
    private final DeviceManager deviceManager;

    private final CompanyMapper companyMapper;
    private final DrainDeviceMapper drainDeviceMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;
    private final FlAlarmInfoMapper flAlarmInfoMapper;
    private final FlReportInfoMapper flReportInfoMapper;
    private final DrainIntoRiverArchivesMapper drainIntoRiverArchivesMapper;
    private final PatrolTaskMapper patrolTaskMapper;
    private final CompanyUsewaterRecordMapper companyUsewaterRecordMapper;
    private final CompanyDrainRecordMapper companyDrainRecordMapper;
    private final DrainPipeNetworkArchivesMapper drainPipeNetworkArchivesMapper;
    private final DrainRainSewageWellArchivesMapper drainRainSewageWellArchivesMapper;
    private final DrainPumpStationArchivesMapper drainPumpStationArchivesMapper;
    private final PatrolTaskPointMapper patrolTaskPointMapper;
    private final AlarmInfoMapper alarmInfoMapper;

    private final EpcConfig epcConfig;

    /**
     * 雨水管网长度
     */
    private final static BigDecimal RAIN_PIPE_LENGTH = BigDecimal.valueOf(7.1);
    /**
     * 污水管网长度
     */
    private final static BigDecimal WASTE_PIPE_LENGTH = BigDecimal.valueOf(6.8);

    /**
     * 企业数量
     *
     * @return 数量统计
     */
    public EntNumResponse entNum() {

        Long wasteWaterNum = companyMapper.selectCount(Wrappers.<Company>query().lambda()
            .eq(Company::getEmissionType, 2)
            .eq(Company::getDelFlag, DelFlagEnum.OK.getCode()));
        Long wasteGasNum = companyMapper.selectCount(Wrappers.<Company>query().lambda()
            .eq(Company::getEmissionType, 3)
            .eq(Company::getDelFlag, DelFlagEnum.OK.getCode()));
        Long all = companyMapper.selectCount(Wrappers.<Company>query().lambda()
            .eq(Company::getEmissionType, 1));

        EntNumResponse map = new EntNumResponse();
        map.setWasteWaterNum(wasteWaterNum.intValue() + all.intValue());
        map.setWasteGasNum(wasteGasNum.intValue() + all.intValue());

        return map;
    }

    /**
     * 近一周各健康码数量
     *
     * @return 各状态健康码数量
     */
    public AjaxResult<List<NameType>> entCodeNum() {
        //查询企业列表
        List<Company> companies = companyMapper.selectList(Wrappers.<Company>query().lambda()
            .eq(Company::getDelFlag, DelFlagEnum.OK.getCode()));
        if (companies.isEmpty()) {
            return errorEntCodeNum("无企业列表信息");
            //            return AjaxResult.error("无企业列表信息", null);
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
        instance.add(Calendar.DAY_OF_YEAR, -6);
        paramMap.put("start_time", DateUtil.format(instance.getTime(), pattrn));//查询开始时间
        paramMap.put("end_time", DateUtil.format(Calendar.getInstance().getTime(), pattrn));//查询截止时间
        paramMap.put("page", 1);//分页数量
        paramMap.put("pagesize", 9999);//分页条数

        String url = epcConfig.getServerUrl() + epcConfig.getEpcUrl();

        String post;
        try {
            post = HttpUtil.post(url, paramMap);
        } catch (Exception e) {
            e.printStackTrace();
            return errorEntCodeNum("调用查询环保码信息接口异常");
            //            return AjaxResult.error("调用查询环保码信息接口异常", null);
        }

        EpcListResult epcHttpResult = JsonUtils.parseObject(post, EpcListResult.class);

        //正常
        if (epcHttpResult.getRet().equals(200)) {

            EpcPageListDto epcPageListDto = epcHttpResult.getData();
            List<EpcCompanyDto> list = epcPageListDto.getList();
            if (list == null || list.isEmpty()) {
                return errorEntCodeNum("调用查询环保码信息接口返回列表数据为空");
                //                return AjaxResult.success(new ArrayList<>());
            }

            Map<String, Integer> yellow = new HashMap<>();
            Map<String, Integer> red = new HashMap<>();
            Map<String, Integer> green = new HashMap<>();
            for (int i = 0; i < 7; i++) {
                instance = Calendar.getInstance();
                instance.add(Calendar.DAY_OF_YEAR, -i);
                String date = DateUtil.format(instance.getTime(), "MM.dd");
                yellow.put(date, 0);
                red.put(date, 0);
                green.put(date, 0);
            }

            for (EpcCompanyDto epcCompanyDto : list) {
                String date = epcCompanyDto.getMonth() + "." + epcCompanyDto.getDay();
                if (epcCompanyDto.getEnvironmental_code_name().equals("绿码")) {
                    green.put(date, green.get(date) + 1);
                }
                if (epcCompanyDto.getEnvironmental_code_name().equals("黄码")) {
                    yellow.put(date, yellow.get(date) + 1);
                }
                if (epcCompanyDto.getEnvironmental_code_name().equals("红码")) {
                    red.put(date, red.get(date) + 1);
                }
            }

            List<NameValue> yellows = new ArrayList<>();
            List<NameValue> reds = new ArrayList<>();
            List<NameValue> greens = new ArrayList<>();
            for (int i = 6; i >= 0; i--) {
                instance = Calendar.getInstance();
                instance.add(Calendar.DAY_OF_YEAR, -i);
                String date = DateUtil.format(instance.getTime(), "MM.dd");
                yellows.add(new NameValue(date, new BigDecimal(yellow.get(date))));
                reds.add(new NameValue(date, new BigDecimal(red.get(date))));
                greens.add(new NameValue(date, new BigDecimal(green.get(date))));
            }

            List<NameType> result = new ArrayList<>();
            NameType greenName = new NameType();
            greenName.setName("绿码");
            greenName.setData(greens);

            NameType yellowName = new NameType();
            yellowName.setName("黄码");
            yellowName.setData(yellows);

            NameType redName = new NameType();
            redName.setName("红码");
            redName.setData(reds);
            result.add(greenName);
            result.add(yellowName);
            result.add(redName);
            return AjaxResult.success(result);

            //        //其它错误
            //        }else{
        } else {
            return errorEntCodeNum(epcHttpResult.getMsg());
            //            return AjaxResult.error(epcHttpResult.getMsg(),null);
        }

    }

    /**
     * 错误返回
     *
     * @return
     */
    public AjaxResult<List<NameType>> errorEntCodeNum(String msg) {

        Calendar instance = Calendar.getInstance();

        List<NameValue> yellows = new ArrayList<>();
        List<NameValue> reds = new ArrayList<>();
        List<NameValue> greens = new ArrayList<>();
        for (int i = 6; i >= 0; i--) {
            instance = Calendar.getInstance();
            instance.add(Calendar.DAY_OF_YEAR, -i);
            String date = DateUtil.format(instance.getTime(), "MM.dd");
            yellows.add(new NameValue(date, new BigDecimal(0)));
            reds.add(new NameValue(date, new BigDecimal(0)));
            greens.add(new NameValue(date, new BigDecimal(0)));
        }

        List<NameType> result = new ArrayList<>();
        NameType greenName = new NameType();
        greenName.setName("绿码");
        greenName.setData(greens);

        NameType yellowName = new NameType();
        yellowName.setName("黄码");
        yellowName.setData(yellows);

        NameType redName = new NameType();
        redName.setName("红码");
        redName.setData(reds);
        result.add(greenName);
        result.add(yellowName);
        result.add(redName);
        return AjaxResult.success(msg, result);
    }

    /**
     * 所有智能感知
     *
     * @return 智能感知统计
     */
    public List<List<NameValue>> intellisenseAll() {

        List<List<NameValue>> list = new ArrayList<>();
        list.add(intellisense(1));
        list.add(intellisense(2));
//        list.add(intellisense(3));
        list.add(intellisense(4));

        return list;
    }

    /**
     * 智能感知统计
     *
     * @param type 类型：1 雨水排放监控、2 雨水自动控制、3 河道水质监控、4 入河排口监测
     * @return 智能感知统计
     */
    public List<NameValue> intellisense(int type) {
        List<NameValue> result = new ArrayList<>();
        NameValue alarm = null;
        NameValue online = null;
        NameValue offline = null;

        switch (type) {
        case 1: {
            //污水管网监控设备
            alarm = new NameValue("报警",
                BigDecimal.valueOf(drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceStatus, DeviceStatusEnum.ALARM.getCode())
                    .eq(DrainDevice::getDeviceType, DeviceTypeEnum.JiaPu_SewagePipe.getCode())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode()))));
            online = new NameValue("在线",
                BigDecimal.valueOf(drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceStatus, DeviceStatusEnum.NORMAL.getCode())
                    .eq(DrainDevice::getDeviceType,DeviceTypeEnum.JiaPu_SewagePipe.getCode())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode()))));
            offline = new NameValue("离线",
                BigDecimal.valueOf(drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceStatus, DeviceStatusEnum.OFFLINE.getCode())
                    .eq(DrainDevice::getDeviceType,DeviceTypeEnum.JiaPu_SewagePipe.getCode())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode()))));
            break;
        }
        case 2: {
            //雨水管网监控设备
            alarm = new NameValue("报警",
                BigDecimal.valueOf(drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceStatus, DeviceStatusEnum.ALARM.getCode())
                    .eq(DrainDevice::getDeviceType, DeviceTypeEnum.JiaPu_RainWaterPipe.getCode())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode()))));
            online = new NameValue("在线",
                BigDecimal.valueOf(drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceStatus, DeviceStatusEnum.NORMAL.getCode())
                    .eq(DrainDevice::getDeviceType, DeviceTypeEnum.JiaPu_RainWaterPipe.getCode())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode()))));
            offline = new NameValue("离线",
                BigDecimal.valueOf(drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceStatus, DeviceStatusEnum.OFFLINE.getCode())
                    .eq(DrainDevice::getDeviceType, DeviceTypeEnum.JiaPu_RainWaterPipe.getCode())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode()))));
            break;
        }
        case 3: {
            //河道水质监控设备
            alarm = new NameValue("报警",
                BigDecimal.valueOf(drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceStatus, DeviceStatusEnum.ALARM.getCode())
                    .eq(DrainDevice::getDeviceType, DeviceTypeEnum.ShaoXing_River.getCode())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode()))));
            online = new NameValue("在线",
                BigDecimal.valueOf(drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceStatus, DeviceStatusEnum.NORMAL.getCode())
                    .eq(DrainDevice::getDeviceType, DeviceTypeEnum.ShaoXing_River.getCode())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode()))));
            offline = new NameValue("离线",
                BigDecimal.valueOf(drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceStatus, DeviceStatusEnum.OFFLINE.getCode())
                    .eq(DrainDevice::getDeviceType, DeviceTypeEnum.ShaoXing_River.getCode())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode()))));
            break;
        }
        case 4: {
            // AI视频监控
            alarm = new NameValue("报警",
                BigDecimal.valueOf(alarmInfoMapper.getCountAI(DeviceTypeEnum.JiaPu_Video.getCode())));
            online = new NameValue("在线",
                BigDecimal.valueOf(drainDeviceMapper.selectCount(Wrappers.<DrainDevice>query().lambda()
                    .eq(DrainDevice::getDeviceStatus, DeviceStatusEnum.NORMAL.getCode())
                    .eq(DrainDevice::getDeviceType, DeviceTypeEnum.JiaPu_Video.getCode())
                    .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode()))));
            offline = new NameValue("离线",
                BigDecimal.valueOf(0));
            break;
        }
        default: {
            throw new ServiceException("不能识别的智能感知统计类别");
        }
        }

        if (alarm == null) {
            result.add(new NameValue("报警", new BigDecimal(0)));
        } else {
            result.add(alarm);
        }
        result.add(online);
        result.add(offline);
        return result;
    }

    /**
     * 设备概况统计
     *
     * @return 设备概况统计
     */
    public DeviceNumResponse deviceNum() {
        DeviceNumResponse result = new DeviceNumResponse();

        Long rainOutlet = drainIntoRiverArchivesMapper.selectCount(Wrappers.<DrainIntoRiverArchives>query().lambda()
            .eq(DrainIntoRiverArchives::getDrainType, DrainTypeEnum.RAIN_AIRVENT.getCode())
            .eq(DrainIntoRiverArchives::getDelFlag, DelFlagEnum.OK.getCode()));

        Long wasteOutlet = drainIntoRiverArchivesMapper.selectCount(Wrappers.<DrainIntoRiverArchives>query().lambda()
            .eq(DrainIntoRiverArchives::getDrainType, DrainTypeEnum.WASTER_AIRVENT.getCode())
            .eq(DrainIntoRiverArchives::getDelFlag, DelFlagEnum.OK.getCode()));

        Long waterWellCount = drainRainSewageWellArchivesMapper.selectCount(Wrappers.<DrainRainSewageWellArchives>query().lambda()
            .eq(DrainRainSewageWellArchives::getWellType, WellTypeEnum.WATER.getCode())
            .eq(DrainRainSewageWellArchives::getDelFlag, DelFlagEnum.OK.getCode()));

        Long sewageWellCount = drainRainSewageWellArchivesMapper.selectCount(Wrappers.<DrainRainSewageWellArchives>query().lambda()
            .eq(DrainRainSewageWellArchives::getWellType, WellTypeEnum.SEWAGE.getCode())
            .eq(DrainRainSewageWellArchives::getDelFlag, DelFlagEnum.OK.getCode()));

        result.setWastePipe(WASTE_PIPE_LENGTH) //污水管长度
            .setRainPipe(RAIN_PIPE_LENGTH) // 雨水管长度
            .setWasteOutlet(wasteOutlet.intValue())    // 污水排口数量
            .setRainOutlet(rainOutlet.intValue())   // 雨水排口数量
            .setWaterWellCount(waterWellCount.intValue())//雨水井
            .setSewageWellCount(sewageWellCount.intValue());//污水井

        return result;
    }

    /**
     * 巡检维护统计
     *
     * @return 巡检维护数量
     */
    public List<NameData> patrolNum() {

        Map<String, Integer> monthMap = new TreeMap<>();
        Map<Integer, Integer> totalMap = new TreeMap<>();

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.MONTH, 0);
        calendar.add(Calendar.MONTH, -1);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyMM");
        for (int i = 0; i < 12; i++) {
            calendar.add(Calendar.MONTH, 1);
            int month = calendar.get(Calendar.MONTH) + 1;
            String format = sdf.format(calendar.getTime());

            monthMap.put(format, 0);
            totalMap.put(month, 0);
        }

        List<MonthStatsDto> monthStatsDtos = patrolTaskMapper.countMonthPatrolTask();
        for (MonthStatsDto monthStatsDto : monthStatsDtos) {

            String yearMonth = monthStatsDto.getMonth();
            Integer integer = monthMap.get(yearMonth);
            if (integer != null) {
                monthMap.put(yearMonth, integer + monthStatsDto.getSize());
            }

            Integer month = Integer.valueOf(yearMonth.substring(yearMonth.length() - 2, yearMonth.length()));
            Integer integer1 = totalMap.get(month);
            if (integer1 != null) {
                totalMap.put(month, integer1 + monthStatsDto.getSize());
            }
        }

        List<BigDecimal> total = new ArrayList<>();
        for (Integer key : totalMap.keySet()) {
            total.add(new BigDecimal(totalMap.get(key)));
        }

        List<BigDecimal> month = new ArrayList<>();
        for (String key : monthMap.keySet()) {
            month.add(new BigDecimal(monthMap.get(key)));
        }

        List<NameData> result = new ArrayList<>();

        NameData green = new NameData();
        green.setName("累计巡检次数");
        green.setData(total);

        NameData yellow = new NameData();
        yellow.setName("本年巡检次数");
        yellow.setData(month);

        result.add(green);
        result.add(yellow);
        return result;
    }

    /**
     * 巡检维护-累计巡检
     *
     * @return
     */
    public List<NameValue> patrolTotalNum() {
        List<NameValue> result = new ArrayList<>();

        Map<String, Integer> monthMap = new TreeMap<>();

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.MONTH, 0);
        calendar.add(Calendar.MONTH, -1);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyMM");
        for (int i = 0; i < 12; i++) {
            calendar.add(Calendar.MONTH, 1);
            String format = sdf.format(calendar.getTime());

            monthMap.put(format, 0);
        }

        Integer total = 0;
        Integer currYear = 0;
        List<MonthStatsDto> monthStatsDtos = patrolTaskMapper.countMonthPatrolTask();
        for (MonthStatsDto monthStatsDto : monthStatsDtos) {

            String yearMonth = monthStatsDto.getMonth();
            if (monthMap.get(yearMonth) != null) {
                currYear += monthStatsDto.getSize();
            }
            total += monthStatsDto.getSize();
        }

        NameValue green = new NameValue("累计巡检", new BigDecimal(total));

        NameValue yellow = new NameValue("本年巡检", new BigDecimal(currYear));

        result.add(green);
        result.add(yellow);
        return result;
    }

    /**
     * 河道水质
     */
    public List<WaterLevelResponse> waterLevel() {
        List<WaterQualityDto> waterQualityDtoList = waterQualityManager.computeWaterQuality();
        List<WaterLevelResponse> voList = waterQualityDtoList.stream()
            .map(dto -> {
                WaterLevelResponse vo = new WaterLevelResponse();
                vo.setSiteName(dto.getDeviceName());
                vo.setRiverName(dto.getWadi());
                vo.setLevel(WaterQualityLevelEnum.getByWaterQuality(dto.getWaterQuality()).getDesc());
                return vo;
            })
            .collect(Collectors.toList());
        return voList;
    }

    /**
     * 异常概况
     *
     * @return
     */
    public List<NameValue> alarmNum() {

        return alarmAndProblemDetail(false);
    }

    /**
     * 驾驶舱长-设备告警&问题上报
     *
     * @return
     */
    public List<NameValue> alarmAndProblem() {
        return alarmAndProblemDetail(true);
    }

    /**
     * 水量统计
     *
     * @return 水量统计数据
     */
    public List<NameData> waterStat() {

        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        calendar.set(Calendar.MONTH, -1);

        Map<String, BigDecimal> useMap = new TreeMap<>();
        Map<String, BigDecimal> drainMap = new TreeMap<>();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
        for (int i = 0; i < 12; i++) {
            int month = calendar.get(Calendar.MONTH) + 1;
            calendar.set(Calendar.MONTH, month);
            String format = sdf.format(calendar.getTime());

            useMap.put(format, new BigDecimal(0));
            drainMap.put(format, new BigDecimal(0));
        }

        List<CompanyUsewaterRecord> companyUsewaterRecords = companyUsewaterRecordMapper.selectList(
            Wrappers.<CompanyUsewaterRecord>query().lambda()
                .like(CompanyUsewaterRecord::getRecordMonth, year + "%")
                .eq(CompanyUsewaterRecord::getDelFlag, DelFlagEnum.OK.getCode()));
        for (CompanyUsewaterRecord companyUsewaterRecord : companyUsewaterRecords) {
            BigDecimal bigDecimal = useMap.get(companyUsewaterRecord.getRecordMonth());
            if (bigDecimal == null) {
                bigDecimal = new BigDecimal(0);
            }
            bigDecimal = bigDecimal.add(companyUsewaterRecord.getWaterVolume());
            useMap.put(companyUsewaterRecord.getRecordMonth(), bigDecimal);
        }

        List<CompanyDrainRecord> companyDrainRecords = companyDrainRecordMapper.selectList(
            Wrappers.<CompanyDrainRecord>query().lambda()
                .like(CompanyDrainRecord::getRecordMonth, year + "%")
                .eq(CompanyDrainRecord::getDelFlag, DelFlagEnum.OK.getCode()));
        for (CompanyDrainRecord companyDrainRecord : companyDrainRecords) {
            BigDecimal bigDecimal = drainMap.get(companyDrainRecord.getRecordMonth());
            if (bigDecimal == null) {
                bigDecimal = new BigDecimal(0);
            }
            bigDecimal = bigDecimal.add(companyDrainRecord.getWaterVolume());
            drainMap.put(companyDrainRecord.getRecordMonth(), bigDecimal);
        }

        List<BigDecimal> use = new ArrayList<>();
        for (String key : useMap.keySet()) {
            use.add(useMap.get(key));
        }

        List<BigDecimal> drain = new ArrayList<>();
        for (String key : drainMap.keySet()) {
            drain.add(drainMap.get(key));
        }

        List<NameData> result = new ArrayList<>();

        NameData green = new NameData();
        green.setName("用水量");
        green.setData(use);

        NameData yellow = new NameData();
        yellow.setName("排水量");
        yellow.setData(drain);

        result.add(green);
        result.add(yellow);
        return result;

    }

    /**
     * 数据归集
     *
     * @return
     */
    public List<NameValue> dataCollection() {

        Long hbSize = companyMapper.selectCount(Wrappers.<Company>query().lambda()
            .eq(Company::getDelFlag, DelFlagEnum.OK.getCode()));

        Long gwSize = drainPipeNetworkArchivesMapper.selectCount(Wrappers.<DrainPipeNetworkArchives>query().lambda()
            .eq(DrainPipeNetworkArchives::getDelFlag, DelFlagEnum.OK.getCode()));

        Long pkSize = drainIntoRiverArchivesMapper.selectCount(Wrappers.<DrainIntoRiverArchives>query().lambda()
            .eq(DrainIntoRiverArchives::getDelFlag, DelFlagEnum.OK.getCode()));

        Long ywrjSize = drainRainSewageWellArchivesMapper.selectCount(
            Wrappers.<DrainRainSewageWellArchives>query().lambda()
                .eq(DrainRainSewageWellArchives::getDelFlag, DelFlagEnum.OK.getCode()));

        Long bzSize = drainPumpStationArchivesMapper.selectCount(Wrappers.<DrainPumpStationArchives>query().lambda()
            .eq(DrainPumpStationArchives::getDelFlag, DelFlagEnum.OK.getCode()));

        List<NameValue> result = new ArrayList<>();

        NameValue one = new NameValue("企业环保档案", new BigDecimal(hbSize));
        NameValue two = new NameValue("管网档案", new BigDecimal(gwSize));
        NameValue three = new NameValue("入河排口档案", new BigDecimal(pkSize));
        NameValue four = new NameValue("雨污染井档案", new BigDecimal(ywrjSize));
        NameValue five = new NameValue("泵站档案", new BigDecimal(bzSize));

        result.add(one);
        result.add(two);
        result.add(three);
        result.add(four);
        result.add(five);

        return result;
    }

    /**
     * 设备告警与问题上报详细
     *
     * @return
     */
    public List<NameValue> alarmAndProblemDetail(Boolean isDetail) {

        Long gwgjSize = flAlarmInfoMapper.selectCount(Wrappers.<FlAlarmInfo>query().lambda()
            .in(FlAlarmInfo::getPointType,
                Arrays.asList(PointTypeEnum.YSGW_MONITOR.getCode(), PointTypeEnum.WSGW_MONITOR.getCode()))
            .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        Long pkSize = flAlarmInfoMapper.selectCount(Wrappers.<FlAlarmInfo>query().lambda()
            .eq(FlAlarmInfo::getPointType, PointTypeEnum.YPK_SYSTEM.getCode())
            .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        Long hdSize = flAlarmInfoMapper.selectCount(Wrappers.<FlAlarmInfo>query().lambda()
            .eq(FlAlarmInfo::getPointType, PointTypeEnum.HDSZ_MONITOR.getCode())
            .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        Long xjSize = flReportInfoMapper.selectCount(Wrappers.<FlReportInfo>query().lambda()
            .eq(FlReportInfo::getProblemType, ProblemType.ABNORMAL_INSPECTION.getCode())
            .eq(FlReportInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        Long jgSize = flReportInfoMapper.selectCount(Wrappers.<FlReportInfo>query().lambda()
            .eq(FlReportInfo::getProblemType, ProblemType.SUPERVISION_REPORT.getCode())
            .eq(FlReportInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        List<NameValue> result = new ArrayList<>();

        if (!isDetail) {
            NameValue one = new NameValue("管网告警", BigDecimal.valueOf(gwgjSize));
            NameValue two = new NameValue("排口告警", BigDecimal.valueOf(pkSize));
            NameValue three = new NameValue("河道告警", BigDecimal.valueOf(hdSize));
            NameValue four = new NameValue("巡检问题", BigDecimal.valueOf(xjSize));
            NameValue five = new NameValue("监管问题", BigDecimal.valueOf(jgSize));
            result.add(one);
            result.add(two);
            result.add(three);
            result.add(four);
            result.add(five);

        } else {

            List<NameType> nameData = alarmSolve();
            NameType alarmData = nameData.get(1);

            NameValue one = new NameValue("管网告警", BigDecimal.valueOf(gwgjSize));
            NameValue two = new NameValue("排口告警", BigDecimal.valueOf(pkSize));
            NameValue three = new NameValue("河道告警", BigDecimal.valueOf(hdSize));
            NameValue four = new NameValue("待处置", alarmData.getData().get(0).getValue());
            NameValue five = new NameValue("处置中", alarmData.getData().get(1).getValue());
            NameValue six = new NameValue("已处置", alarmData.getData().get(2).getValue());

            NameType problemData = nameData.get(0);
            NameValue seven = new NameValue("巡检问题", BigDecimal.valueOf(xjSize));
            NameValue eight = new NameValue("监管问题", BigDecimal.valueOf(jgSize));
            NameValue nine = new NameValue("待处置", problemData.getData().get(0).getValue());
            NameValue ten = new NameValue("处置中", problemData.getData().get(1).getValue());
            NameValue eleven = new NameValue("已处置", problemData.getData().get(2).getValue());

            result.add(one);
            result.add(two);
            result.add(three);
            result.add(four);
            result.add(five);
            result.add(six);
            result.add(seven);
            result.add(eight);
            result.add(nine);
            result.add(ten);
            result.add(eleven);

        }

        return result;
    }

    /**
     * 协同处置
     *
     * @return
     */
    public List<NameType> alarmSolve() {
        List<NameType> result = new ArrayList<>();
        NameType green = new NameType();
        green.setName("问题上报事件");

        List<FlReportInfo> flReportInfos = flReportInfoMapper.selectList(Wrappers.<FlReportInfo>query().lambda()
            .eq(FlReportInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        Integer wait = 0;
        Integer process = 0;
        Integer finish = 0;

        for (FlReportInfo flReportInfo : flReportInfos) {
            if (flReportInfo.getState() == 0) {
                wait++;
            } else if (flReportInfo.getState() == 2) {
                process++;
            } else {
                finish++;
            }
        }
        green.setData(Arrays.asList(
            new NameValue("待处置", BigDecimal.valueOf(wait)),
            new NameValue("处置中", BigDecimal.valueOf(process)),
            new NameValue("已完成", BigDecimal.valueOf(finish))));

        List<FlAlarmInfo> flAlarmInfos = flAlarmInfoMapper.selectList(Wrappers.<FlAlarmInfo>query().lambda()
            .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode()));

        wait = 0;
        process = 0;
        finish = 0;
        for (FlAlarmInfo flAlarmInfo : flAlarmInfos) {
            if (flAlarmInfo.getState() == 0) {
                wait++;
            } else if (flAlarmInfo.getState() == 2) {
                process++;
            } else {
                finish++;
            }
        }

        NameType yellow = new NameType();
        yellow.setName("设备告警事件");
        yellow.setData(Arrays.asList(
            new NameValue("待处置", BigDecimal.valueOf(wait)),
            new NameValue("处置中", BigDecimal.valueOf(process)),
            new NameValue("已完成", BigDecimal.valueOf(finish))));
        result.add(green);
        result.add(yellow);
        return result;
    }

    /**
     * 事件归档
     *
     * @return
     */
    public List<NameData> alarmArchives() {

        List<BigDecimal> eventList = new ArrayList<>();
        List<BigDecimal> hours = new ArrayList<>();

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.MONTH, 0);
        calendar.add(Calendar.MONTH, -1);
        for (int i = 0; i < 12; i++) {
            int month = calendar.get(Calendar.MONTH) + 1;
            calendar.set(Calendar.MONTH, month);
            List<BigDecimal> events = events(calendar.getTime());

            eventList.add(events.get(0));
            hours.add(events.get(1));
        }

        List<NameData> result = new ArrayList<>();
        NameData green = new NameData();
        green.setName("归档事件数");
        green.setData(eventList);
        NameData yellow = new NameData();
        yellow.setName("事件平均处置时效");
        yellow.setData(hours);
        result.add(green);
        result.add(yellow);

        return result;
    }

    /**
     * 统计指定月份归档时间数量
     *
     * @param date 日期(月份)
     * @return
     */
    private List<BigDecimal> events(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        calendar.set(Calendar.DAY_OF_MONTH, 1);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        Date startTime = calendar.getTime();

        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        Date endTime = calendar.getTime();

        //查询数据
        List<FlAlarmInfo> flAlarmInfos = flAlarmInfoMapper.selectList(Wrappers.<FlAlarmInfo>query().lambda()
            .between(FlAlarmInfo::getReportTime, startTime, endTime)
            .eq(FlAlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .isNotNull(FlAlarmInfo::getFilingTime));

        Integer size = 0;
        long time = 0;

        for (FlAlarmInfo flAlarmInfo : flAlarmInfos) {
            size++;
            time += DateUtil.between(flAlarmInfo.getReportTime(), flAlarmInfo.getFilingTime(), DateUnit.MINUTE);
        }

        List<FlReportInfo> flReportInfos = flReportInfoMapper.selectList(Wrappers.<FlReportInfo>query().lambda()
            .between(FlReportInfo::getReportTime, startTime, endTime)
            .eq(FlReportInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .isNotNull(FlReportInfo::getFilingTime));
        for (FlReportInfo flReportInfo : flReportInfos) {
            size++;
            time += DateUtil.between(flReportInfo.getReportTime(), flReportInfo.getFilingTime(), DateUnit.MINUTE);
        }

        BigDecimal day = new BigDecimal("0");
        if (size > 0) {
            //计算平均处理时间
            BigDecimal div = NumberUtil.div(new BigDecimal(time + ""), new BigDecimal(size + ""));
            day = NumberUtil.div(div, new BigDecimal("1440"), 2);
        }

        List<BigDecimal> bigDecimals = new ArrayList<>();
        bigDecimals.add(new BigDecimal(size));
        bigDecimals.add(day);

        return bigDecimals;
    }

    public Map<String, Object> getPieChatData() {
        Map<String, Object> resultMap = new HashMap<>();
        long count = companyMapper.selectCount(new LambdaQueryWrapper<Company>().eq(Company::getDelFlag, DelFlagEnum.OK.getCode()));
        long waterCount = companyMapper.selectCount(
            new LambdaQueryWrapper<Company>()
                .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(Company::getIsWater, 1)
        );
        List<NameValue> pieChatData = companyMapper.getPieChatData();
        resultMap.put("count", count);
        resultMap.put("waterCount", waterCount);
        resultMap.put("notWaterCount", count-waterCount);
        resultMap.put("pieChatData", pieChatData);
        return resultMap;
    }

    public Map<String, Object> getLast12MonthsTaskData() {
        Map<String, Object> resultMap = new HashMap<>();
        List<String> dateList = new ArrayList<>();
        List<NameValue> result = new ArrayList<>();
        List<NameValue> data = patrolTaskPointMapper.getLast12MonthsTaskData();
        List<String> collect = data.stream().map(NameValue::getName).collect(Collectors.toList());
        LocalDate currentDate = LocalDate.now();
        for (int i = 0; i < 12; i++) {
            LocalDate date = currentDate.minusMonths(i);
            dateList.add(date.toString().substring(0, 7));
        }
        for (String c : dateList) {
            BigDecimal value = new BigDecimal(0);
            int index = collect.indexOf(c);
            if (index != -1) {
                value = data.get(index).getValue();
            }
            result.add(new NameValue(c, value));
        }
        resultMap.put("list", result);
        resultMap.put("thisYearCount", patrolTaskPointMapper.getTaskThisYear());
        resultMap.put("allCount", patrolTaskPointMapper.getTaskAll());
        return resultMap;
    }

    public Map<String, Object> getAlarmCount(Integer type){
        Map<String, Object> resultMap = new LinkedHashMap<>();
        if(1 == type){//本周
            resultMap.put("device",alarmInfoMapper.getCountWeek(AlarmPointTypeEnum.DEVICE.getCode()));//设备
            resultMap.put("wentishangbao",alarmInfoMapper.getCountWeek(AlarmPointTypeEnum.WENTISHANGBAO.getCode()));//问题上报
            resultMap.put("xunjianwenhu",alarmInfoMapper.getCountWeek(AlarmPointTypeEnum.XUNJIANWENHU.getCode()));//巡检维护
            resultMap.put("wait",alarmInfoMapper.getAlarmCountWeek(AlarmInfoState.WAIT.getCode()));//待处置
            resultMap.put("well",alarmInfoMapper.getAlarmCountWeek(AlarmInfoState.WELL.getCode()));//处置中
            resultMap.put("finish",alarmInfoMapper.getAlarmCountWeek(AlarmInfoState.FINISH.getCode()) + alarmInfoMapper.getAlarmCountWeek(AlarmInfoState.MISINFORMATION.getCode()));//已完成
            resultMap.put("list",alarmInfoMapper.getAlarmInfoWeek());
        }else if(2 == type){//本月
            resultMap.put("device",alarmInfoMapper.getCountMonth(AlarmPointTypeEnum.DEVICE.getCode()));
            resultMap.put("wentishangbao",alarmInfoMapper.getCountMonth(AlarmPointTypeEnum.WENTISHANGBAO.getCode()));
            resultMap.put("xunjianwenhu",alarmInfoMapper.getCountMonth(AlarmPointTypeEnum.XUNJIANWENHU.getCode()));
            resultMap.put("wait",alarmInfoMapper.getAlarmCountMonth(AlarmInfoState.WAIT.getCode()));
            resultMap.put("well",alarmInfoMapper.getAlarmCountMonth(AlarmInfoState.WELL.getCode()));
            resultMap.put("finish",alarmInfoMapper.getAlarmCountMonth(AlarmInfoState.FINISH.getCode()) + alarmInfoMapper.getAlarmCountMonth(AlarmInfoState.MISINFORMATION.getCode()));
            resultMap.put("list",alarmInfoMapper.getAlarmInfoMonth());
        }else if(3 == type){//本年
            resultMap.put("device",alarmInfoMapper.getCountYear(AlarmPointTypeEnum.DEVICE.getCode()));
            resultMap.put("wentishangbao",alarmInfoMapper.getCountYear(AlarmPointTypeEnum.WENTISHANGBAO.getCode()));
            resultMap.put("xunjianwenhu",alarmInfoMapper.getCountYear(AlarmPointTypeEnum.XUNJIANWENHU.getCode()));
            resultMap.put("wait",alarmInfoMapper.getAlarmCountYear(AlarmInfoState.WAIT.getCode()));
            resultMap.put("well",alarmInfoMapper.getAlarmCountYear(AlarmInfoState.WELL.getCode()));
            resultMap.put("finish",alarmInfoMapper.getAlarmCountYear(AlarmInfoState.FINISH.getCode()) + alarmInfoMapper.getAlarmCountYear(AlarmInfoState.MISINFORMATION.getCode()));
            resultMap.put("list",alarmInfoMapper.getAlarmInfoYear());
        }else if(4 == type){//所有数据
            resultMap.put("device",alarmInfoMapper.getCountAll(AlarmPointTypeEnum.DEVICE.getCode()));
            resultMap.put("wentishangbao",alarmInfoMapper.getCountAll(AlarmPointTypeEnum.WENTISHANGBAO.getCode()));
            resultMap.put("xunjianwenhu",alarmInfoMapper.getCountAll(AlarmPointTypeEnum.XUNJIANWENHU.getCode()));
            resultMap.put("wait",alarmInfoMapper.getAlarmCount(AlarmInfoState.WAIT.getCode()));
            resultMap.put("well",alarmInfoMapper.getAlarmCount(AlarmInfoState.WELL.getCode()));
            resultMap.put("finish",alarmInfoMapper.getAlarmCount(AlarmInfoState.FINISH.getCode()) + alarmInfoMapper.getAlarmCount(AlarmInfoState.MISINFORMATION.getCode()));
            resultMap.put("list",alarmInfoMapper.getAlarmInfoAll());
        }
        return resultMap;
    }

    public Map<String,Object> getAlarmInfo7Day() {
        Map<String, Object> resultMap = new LinkedHashMap<>();
        resultMap.put("wait",alarmInfoMapper.getAlarmCount(AlarmInfoState.WAIT.getCode()));
        resultMap.put("well",alarmInfoMapper.getAlarmCount(AlarmInfoState.WELL.getCode()));
        resultMap.put("finish",alarmInfoMapper.getAlarmCount(AlarmInfoState.FINISH.getCode()));
        resultMap.put("list",alarmInfoMapper.getAlarmInfo7Day());
        return resultMap;
    }
}
