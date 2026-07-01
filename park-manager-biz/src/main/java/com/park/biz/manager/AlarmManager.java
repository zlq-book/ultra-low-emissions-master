package com.park.biz.manager;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.symmetric.SymmetricAlgorithm;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.biz.domain.bo.drain.SensorDataListBo;
import com.park.biz.domain.dto.SensorAndValveReportDataContentDto;
import com.park.biz.domain.dto.SensorReportDataDto;
import com.park.biz.domain.entity.alarm.AlarmHandleProcess;
import com.park.biz.domain.entity.alarm.AlarmInfo;
import com.park.biz.domain.entity.alarm.AlarmPlan;
import com.park.biz.domain.entity.alarm.AlarmPlanDetail;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.entity.drain.DrainSensor;
import com.park.biz.domain.vo.drain.SensorDataVo;
import com.park.biz.mapper.*;
import com.park.biz.service.alarm.impl.AlarmInfoServiceImpl;
import com.park.biz.third.video.HIKVISIONManager;
import com.park.biz.third.video.req.MokMultipartFile;
import com.park.biz.third.video.resp.HIKVISIONAlarmResp;
import com.park.common.config.MessagesConfig;
import com.park.common.core.domain.entity.SysDept;
import com.park.common.core.domain.entity.SysRole;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.enums.AlarmPointTypeEnum;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.DeviceStatusEnum;
import com.park.common.enums.device.DeviceTypeEnum;
import com.park.common.enums.device.SensorUnitEnum;
import com.park.common.enums.eventCenter.AlarmInfoState;
import com.park.common.enums.eventCenter.HandleProcessState;
import com.park.common.utils.DateUtils;
import com.park.common.utils.SendMessagesHuaWeiUtils;
import com.park.common.utils.StringUtils;
import com.park.system.domain.SysOss;
import com.park.system.domain.SysUserRole;
import com.park.system.mapper.SysRoleMapper;
import com.park.system.mapper.SysUserMapper;
import com.park.system.mapper.SysUserRoleMapper;
import com.park.system.service.impl.SysDeptServiceImpl;
import com.park.system.service.impl.SysOssServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import static net.sf.jsqlparser.util.validation.metadata.NamedObject.user;

/**
 * 埭溪预警判断
 *
 * @author bigtrack
 * @date 2023-12-11
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AlarmManager {

    private final DrainDeviceMapper drainDeviceMapper;
    private final DrainSensorMapper drainSensorMapper;
    private final AlarmPlanMapper alarmPlanMapper;
    private final AlarmPlanDetailMapper alarmPlanDetailMapper;
    private final AlarmHandleProcessMapper alarmHandleProcessMapper;
    private final AlarmInfoMapper alarmInfoMapper;
    private final AlarmInfoServiceImpl alarmInfoService;
    private final SysUserMapper sysUserMapper;
    private final InfluxDbManager influxDbManager;
    private final SysRoleMapper sysRoleMapper;
    private final SysUserRoleMapper sysUserRoleMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;
    private final CompanyMapper companyManager;
    private final SysDeptServiceImpl sysDeptService;
    private final SysOssServiceImpl sysOssService;
    //海康视频设备
    private final HIKVISIONManager hikvisionManager;
    @Autowired
    private SendMessagesHuaWeiUtils sendMessagesHuaWeiUtils;
    @Autowired
    private MessagesConfig messagesConfig;


    /**
     * 埭溪设备报警
     */
    @Async
    public void deviceAlarm(DrainDevice device, SensorReportDataDto dto) {
        try {
            //设备离线判断，若设备处于离线状态，则不做报警处理
            if(device.getDeviceStatus().equals(1)){
                return;
            }
            //触发预警规则标记
            AtomicBoolean alarmState = new AtomicBoolean(true);
            //设备因子
            StringBuffer factorName = new StringBuffer();
            //设备值
            StringBuffer factorData = new StringBuffer();
            //报警问题
            StringBuffer alarmIssues = new StringBuffer();
            AtomicReference<Long> planId = new AtomicReference<>(0L);
            for (SensorAndValveReportDataContentDto content : dto.getContentList()) {
//                AlarmPlan plan = alarmPlanMapper.selectOne(Wrappers.<AlarmPlan>query().lambda()
//                    .eq(AlarmPlan::getDelFlag, DelFlagEnum.OK.getCode())
//                    .eq(AlarmPlan::getDeviceId, device.getId()));
                //争对预警计划的多个预警，遍历预警计划与情景
                List<AlarmPlan> planList = alarmPlanMapper.selectList(Wrappers.<AlarmPlan>query().lambda()
                    .eq(AlarmPlan::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(AlarmPlan::getDeviceId, device.getId()));
                if(!planList.isEmpty()){
                    planList.forEach(plan ->{
                        List<AlarmPlanDetail> list = alarmPlanDetailMapper.selectList(
                            Wrappers.<AlarmPlanDetail>query().lambda()
                                .eq(AlarmPlanDetail::getDelFlag, DelFlagEnum.OK.getCode())
                                .eq(AlarmPlanDetail::getPlanId, plan.getId())
                        );
                        //分情景处理
                        Map<String, List<AlarmPlanDetail>> alarmPlanDetailList = list.stream()
                            .collect(Collectors.groupingBy(AlarmPlanDetail::getUuid));// 第一次分组
                        alarmPlanDetailList.forEach((key, value) -> {
                            factorName.delete(0, factorName.length());
                            factorData.delete(0, factorData.length());
                            alarmIssues.delete(0,alarmIssues.length());
                            planId.set(0L);
                            alarmState.set(true);
                            boolean haveTimeFlag = value.stream().anyMatch(item -> item.getSensorCode().equals("time"));
                            if(haveTimeFlag){
                                //说明该情景涉及到了连续时间的判断
                                Optional<AlarmPlanDetail> time = value.stream().filter(item -> item.getSensorCode().equals("time")).findFirst();
                                List<AlarmPlanDetail> details = value.stream()
                                    .filter(item -> !item.getSensorCode().equals("time")) // 根据条件过滤
                                    .collect(Collectors.toList());
                                if (StringUtils.isNotEmpty(time.get()) &&
                                    time.get().getSensorWarningMinValue() != null){
                                    DateTime nowTime = DateUtil.parse(DateUtil.now());
                                    Date offsetTime = DateUtil.offset(nowTime, DateField.MINUTE, -time.get().getSensorWarningMinValue().intValue());
                                    SensorDataListBo sensorDataListBo = new SensorDataListBo();
                                    sensorDataListBo.setDeviceId(device.getId());
                                    sensorDataListBo.setSearchStartTime(offsetTime);
                                    sensorDataListBo.setSearchEndTime(nowTime);
                                    List<SensorDataVo> sensorDataVos = influxDbManager.sensorDataList(sensorDataListBo);
                                    if (!sensorDataVos.isEmpty()){
                                        for (int i = 0; i < sensorDataVos.size(); i++) {
                                            int finalI = i;
                                            details.forEach(detail -> {
                                                if (detail.getIfTime().equals(1)){
                                                    Field field = null;
                                                    try {
                                                        SensorDataVo entity = sensorDataVos.get(finalI);
                                                        field = entity.getClass().getDeclaredField(detail.getSensorCode());
                                                        field.setAccessible(true); // 设置为可访问
                                                        Object sensorValue = field.get(entity);// 获取属性值
                                                        if(StringUtils.isNotEmpty(sensorValue)){
                                                            dto.getContentList().forEach(v ->{
                                                                // 单个因子报警规则判断
                                                                if(dataIsAlarmByRule(Double.parseDouble(sensorValue.toString()), detail)){
                                                                    if(v.getSensorCode().equals(detail.getSensorCode())) {
                                                                        if (!factorName.toString().contains(detail.getSensorName())) {
                                                                            //符合报警值，记录报警因子
                                                                            factorName.append(v.getSensorName()).append(',');
                                                                            factorData.append(v.getSensorValue()).append(detail.getSensorUnit()).append(',');
                                                                            if (!alarmIssues.toString().contains(detail.getMessage())) {
                                                                                alarmIssues.append(detail.getMessage()).append(',');
                                                                            }
                                                                            planId.set(detail.getPlanId());
                                                                        }
                                                                    }
                                                                }else {
                                                                    alarmState.set(false);
                                                                }
                                                            });
                                                        }
                                                    } catch (NoSuchFieldException e) {
                                                        e.printStackTrace();
                                                    } catch (IllegalAccessException e) {
                                                        e.printStackTrace();
                                                    }
                                                }else { //有时间类型，但是没有关联时间
                                                    Field field = null;
                                                    try {
                                                        SensorDataVo entity = sensorDataVos.get(sensorDataVos.size() - 1); //拿到最后一条数据做对比
                                                        field = entity.getClass().getDeclaredField(detail.getSensorCode());
                                                        field.setAccessible(true); // 设置为可访问
                                                        Object sensorValue = field.get(entity);// 获取属性值
                                                        if(StringUtils.isNotEmpty(sensorValue)){
                                                            dto.getContentList().forEach(v ->{
                                                                // 单个因子报警规则判断
                                                                if(dataIsAlarmByRule(Double.parseDouble(sensorValue.toString()), detail)){
                                                                    if(v.getSensorCode().equals(detail.getSensorCode())) {
                                                                        if (!factorName.toString().contains(detail.getSensorName())) {
                                                                            //符合报警值，记录报警因子
                                                                            factorName.append(v.getSensorName()).append(',');
                                                                            factorData.append(v.getSensorValue()).append(detail.getSensorUnit()).append(',');
                                                                            if (!alarmIssues.toString().contains(detail.getMessage())) {
                                                                                alarmIssues.append(detail.getMessage()).append(',');
                                                                            }
                                                                            planId.set(detail.getPlanId());
                                                                        }
                                                                    }
                                                                }else {
                                                                    alarmState.set(false);
                                                                }
                                                            });
                                                        }
                                                    } catch (NoSuchFieldException e) {
                                                        e.printStackTrace();
                                                    } catch (IllegalAccessException e) {
                                                        e.printStackTrace();
                                                    }
                                                }
                                            });
                                        }
                                    }
                                }
                                if (alarmState.get() && planId.get() != 0){
                                    //触发预警
                                    updateDrainDevice(device,dto,alarmState);
                                    Boolean sendMessageFlag = addOrUpdateAlarmInfo(device, dto, factorName, factorData, alarmIssues,planId.get());
                                    if (sendMessageFlag){
                                        //发送短信
//                                alarmInformNotification(device,factorName,factorData);
                                    }
                                }else {
                                    //未触发预警
                                    //更新数据
                                    updateDrainDevice(device,dto,alarmState);
                                    //该设备下所有流程处置节点更新为已处置
                                    processNodeCompletion(device, dto, factorName, factorData, alarmIssues,planId.get());
                                }
                            }else {
                                if (!value.isEmpty()){
                                    //说明该请求没有关联连续时间，可直接拿值进行判断处理
                                    value.forEach(detail->{
                                        //根据不同设备传感器的报警设置规则，判断是否符合设备报警规则
                                        //降雨量设备从外部获取
                                        if (SensorUnitEnum.PARK_RAINFALL.getCode().equals(detail.getSensorCode())){
                                            DrainSensor drainSensor = drainSensorMapper.selectById(detail.getSensorId());
                                            if (StringUtils.isNotEmpty(drainSensor) && drainSensor.getSensorLatestValue() != null){
                                                dto.getContentList().forEach(v ->{
                                                    // 单个因子报警规则判断
                                                    if(dataIsAlarmByRule(v.getSensorValue(), detail)){
                                                        if(v.getSensorCode().equals(detail.getSensorCode())) {
                                                            if (!factorName.toString().contains(detail.getSensorName())) {
                                                                //符合报警值，记录报警因子
                                                                factorName.append(v.getSensorName()).append(',');
                                                                factorData.append(v.getSensorValue()).append(detail.getSensorUnit()).append(',');
                                                                if (!alarmIssues.toString().contains(detail.getMessage())) {
                                                                    alarmIssues.append(detail.getMessage()).append(',');
                                                                }
                                                                planId.set(detail.getPlanId());
                                                            }
                                                        }
                                                    }else {
                                                        alarmState.set(false);
                                                    }
                                                });
                                            }
                                        }else {
                                            dto.getContentList().forEach(v ->{
                                                if(v.getSensorCode().equals(detail.getSensorCode())){
                                                    // 单个因子报警规则判断
                                                    if(dataIsAlarmByRule(v.getSensorValue(), detail)){
                                                        if(v.getSensorCode().equals(detail.getSensorCode())) {
                                                            if (!factorName.toString().contains(detail.getSensorName())) {
                                                                //符合报警值，记录报警因子
                                                                factorName.append(v.getSensorName()).append(',');
                                                                factorData.append(v.getSensorValue()).append(detail.getSensorUnit()).append(',');
                                                                if (!alarmIssues.toString().contains(detail.getMessage())) {
                                                                    alarmIssues.append(detail.getMessage()).append(',');
                                                                }
                                                                planId.set(detail.getPlanId());
                                                            }
                                                        }
                                                    }else {
                                                        alarmState.set(false);
                                                    }
                                                }
                                            });
                                        }
                                    });
                                    if(alarmState.get() && planId.get() != 0){
                                        //触发预警
                                        updateDrainDevice(device,dto,alarmState);
                                        Boolean sendMessageFlag = addOrUpdateAlarmInfo(device, dto, factorName, factorData, alarmIssues,planId.get());
                                        if (sendMessageFlag){
                                            //发送短信
//                                alarmInformNotification(device,factorName,factorData);
                                        }
                                    }else {
                                        //未触发预警
                                        //更新数据
                                        updateDrainDevice(device,dto,alarmState);
                                        //该设备下所有流程处置节点更新为已处置
                                        processNodeCompletion(device, dto, factorName, factorData, alarmIssues,planId.get());
                                    }
                                }
                            }
                        });
                    });
                }
            }
        } catch (Exception e) {
            log.error("设备报警处理，异常 -> ", e);
        }
    }

    /**
     * 系统闭环处置流程节点
     */
    private void processNodeCompletion(DrainDevice device,
                                       SensorReportDataDto dto,
                                       StringBuffer factorName,
                                       StringBuffer factorData,
                                       StringBuffer alarmIssues,
                                       Long planId){
        AlarmInfo alarmInfo = alarmInfoMapper.selectOne(
            Wrappers.<AlarmInfo>query().lambda()
                .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(AlarmInfo::getDeviceId, device.getId())
                .in(AlarmInfo::getState, Arrays.asList(
                    AlarmInfoState.WAIT.getCode(),
                    AlarmInfoState.WELL.getCode()
                ))
                .orderByDesc(AlarmInfo::getLastReportTime)
                .last("limit 1"));
        List<AlarmHandleProcess> handleUsers = alarmHandleProcessMapper.selectList(
            Wrappers.<AlarmHandleProcess>query().lambda()
                .eq(AlarmHandleProcess::getDelFlag,0)
                .eq(AlarmHandleProcess::getAlarmId, alarmInfo.getId())
                .ne(AlarmHandleProcess::getHandleState,HandleProcessState.END.getCode()));
        AlarmPlan plan = alarmPlanMapper.selectOne(
            Wrappers.<AlarmPlan>query().lambda()
                .eq(AlarmPlan::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(AlarmPlan::getId, planId)
                .last("limit 1")
        );
        if (!handleUsers.isEmpty()){
//            handleUsers.forEach(handle ->{
//                handle.setHandleState(HandleProcessState.END.getCode());
//                alarmHandleProcessMapper.updateById(handle);
//            });

            //相关部门的角色id
            List<Long> roleIdList = sysRoleMapper.selectList(Wrappers.<SysRole>query().lambda()
                    .eq(SysRole::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(SysRole::getRoleType, 6)
                    .eq(SysRole::getStatus, "0")
                    .select(SysRole::getRoleId))
                .stream().map(SysRole::getRoleId).distinct().collect(Collectors.toList());
            //获取角色id
            List<Long> userIdList = sysUserRoleMapper.selectList(Wrappers.<SysUserRole>query().lambda()
                    .in(SysUserRole::getRoleId, roleIdList))
                .stream().map(SysUserRole::getUserId).distinct().collect(Collectors.toList());
            //项目管理人员的手机号
            SysUser user = sysUserMapper.selectList(Wrappers.<SysUser>query().lambda()
                .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode())
                .in(SysUser::getUserId, userIdList)).get(0);
            if (handleUsers.size() < 3) {
                //创建系统闭环节点
                AlarmHandleProcess processEnd = new AlarmHandleProcess();
                processEnd.setUserId(user.getUserId());
                processEnd.setUserName("预警自动研判");
                processEnd.setAlarmName("设备预警事件自处置");
                processEnd.setDeptName("系统研判");
                processEnd.setHandleResult("设备预警因子恢复正常，结束处置流程，等待负责人审核");
                processEnd.setAlarmId(alarmInfo.getId());
                processEnd.setHandleState(HandleProcessState.WAIT.getCode());
                processEnd.setProcessOrder(handleUsers.get(handleUsers.size()-1).getProcessOrder()+1L);
                processEnd.setPointType(AlarmPointTypeEnum.DEVICE.getCode());
                AlarmInfo info = alarmInfoMapper.selectById(alarmInfo.getId());
                if (info != null && info.getSensorName()!=null){
                    List<String> sensor = Arrays.stream(info.getSensorName().split(","))
                        .map(String::trim)          // 去除字符串中的空格
                        .filter(StringUtils::isNotEmpty)  // 过滤掉空字符串
                        .collect(Collectors.toList());
                    if (!sensor.isEmpty()){
                        sensor.forEach(se->{
                            DrainSensor drainSensor = drainSensorMapper.selectOne(Wrappers.<DrainSensor>query().lambda()
                                .eq(info.getDeviceId() != null, DrainSensor::getDeviceId, info.getDeviceId())
                                .eq(info.getSensorName() != null, DrainSensor::getSensorName, se));
                            if (drainSensor != null){
                                factorName.append(drainSensor.getSensorName());
                                factorData.append(drainSensor.getSensorLatestValue());
                            }
                        });
                    }
                }
                processEnd.setAlarmContent("预警因子恢复正常，因子："+factorName.toString()+",数值"+factorData.toString());
                processEnd.setProcessType(AlarmPointTypeEnum.DEVICE.getCode());
                alarmHandleProcessMapper.insert(processEnd);
            }

            //更改预警状态
//            alarmInfo.setState(AlarmInfoState.FINISH.getCode());
//            alarmInfoMapper.updateById(alarmInfo);

            if (handleUsers.size() < 4) {
                //新增项目负责人审核节点
                AlarmHandleProcess processEnd2 = new AlarmHandleProcess();
                processEnd2.setUserId(user.getUserId());
                processEnd2.setUserName(user.getUserName());
                processEnd2.setAlarmName(plan.getPlanName());
                processEnd2.setAlarmId(alarmInfo.getId());
                processEnd2.setHandleState(HandleProcessState.WAIT.getCode());
                processEnd2.setAlarmContent(alarmIssues.toString());
                processEnd2.setProcessOrder(handleUsers.get(handleUsers.size()-1).getProcessOrder()+2L);
                processEnd2.setPointType(AlarmPointTypeEnum.DEVICE.getCode());
                alarmHandleProcessMapper.insert(processEnd2);
            }
        }
    }




    /**
     * 更新设备信息
     */
    private void updateDrainDevice(DrainDevice device,
                                   SensorReportDataDto dto,
                                   AtomicBoolean alarmState){
        //更新设备信息
        DrainDevice editDrainDevice = new DrainDevice();
        editDrainDevice.setId(device.getId());
        editDrainDevice.setDeviceStatus(alarmState.get() ?
            DeviceStatusEnum.NORMAL.getCode() : DeviceStatusEnum.ALARM.getCode());
        editDrainDevice.setDataReportTime(dto.getReportTime());
        editDrainDevice.setUpdateTime(DateUtils.getNowDate());
        drainDeviceMapper.updateById(editDrainDevice);
    }

    /**
     * 设备报警信息新增/修改
     */
    private Boolean addOrUpdateAlarmInfo(DrainDevice device,
                                      SensorReportDataDto dto,
                                      StringBuffer factorName,
                                      StringBuffer factorData,
                                      StringBuffer alarmIssues,
                                      Long planId) {
        Boolean sendMessageFlag = false;
        AlarmInfo alarmInfo = alarmInfoMapper.selectOne(
            Wrappers.<AlarmInfo>query().lambda()
                .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(AlarmInfo::getDeviceId, device.getId())
                .in(AlarmInfo::getState, Arrays.asList(
                    AlarmInfoState.WAIT.getCode(),
                    AlarmInfoState.WELL.getCode()
                ))
                .orderByDesc(AlarmInfo::getLastReportTime)
                .last("limit 1")
        );
        AlarmPlan plan = alarmPlanMapper.selectOne(
            Wrappers.<AlarmPlan>query().lambda()
                .eq(AlarmPlan::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(AlarmPlan::getId, planId)
                .last("limit 1")
        );
        if (alarmInfo != null) {
            //更新设备报警信息
            AlarmInfo editAlarmInfo = new AlarmInfo();
            editAlarmInfo.setId(alarmInfo.getId());
            editAlarmInfo.setLastReportTime(dto.getReportTime());
            editAlarmInfo.setAlarmSize(alarmInfo.getAlarmSize() + 1);
            alarmInfoMapper.updateById(editAlarmInfo);
        } else {
            //新增设备报警
            AlarmInfo addAlarmInfo = new AlarmInfo();
            addAlarmInfo.setAlarmName(plan.getPlanName());
            addAlarmInfo.setDeviceName(device.getDeviceName());
            addAlarmInfo.setDeviceId(device.getId());
            alarmIssues.deleteCharAt(alarmIssues.length() - 1);
            addAlarmInfo.setAlarmContent(alarmIssues.toString());
            addAlarmInfo.setDeviceType(device.getDeviceType());
            addAlarmInfo.setPointType(1);
            addAlarmInfo.setSerialNumber(device.getDeviceSerial());
            addAlarmInfo.setDeviceType(device.getDeviceType());
            addAlarmInfo.setDevicePlace(device.getLocationName());
            factorName.deleteCharAt(factorName.length() - 1);
            factorData.deleteCharAt(factorData.length() - 1);
            addAlarmInfo.setSensorName(factorName.toString());
            //去除PH单位
            addAlarmInfo.setAlarmData(factorData.toString().replace("ph",""));
            addAlarmInfo.setUnit(null);
            addAlarmInfo.setAlarmSize(1L);
            addAlarmInfo.setReportTime(dto.getReportTime());
            addAlarmInfo.setLastReportTime(dto.getReportTime());
            addAlarmInfo.setState(AlarmInfoState.WAIT.getCode());
            addAlarmInfo.setDeviceLongitude((device.getLon()));
            addAlarmInfo.setDeviceLatitude((device.getLon()));
//            alarmInfoMapper.insert(addAlarmInfo);
            alarmInfoService.save(addAlarmInfo);
//            //新增处置过程
//            AlarmHandleProcess process = new AlarmHandleProcess();
//            //相关部门的角色id
//            List<Long> roleIdList = sysRoleMapper.selectList(Wrappers.<SysRole>query().lambda()
//                    .eq(SysRole::getDelFlag, DelFlagEnum.OK.getCode())
//                    .eq(SysRole::getRoleType, 6)
//                    .eq(SysRole::getStatus, "0")
//                    .select(SysRole::getRoleId))
//                .stream().map(SysRole::getRoleId).distinct().collect(Collectors.toList());
//            //获取角色id
//            List<Long> userIdList = sysUserRoleMapper.selectList(Wrappers.<SysUserRole>query().lambda()
//                    .in(SysUserRole::getRoleId, roleIdList))
//                .stream().map(SysUserRole::getUserId).distinct().collect(Collectors.toList());
//            //项目管理人员的手机号
//            SysUser user = sysUserMapper.selectList(Wrappers.<SysUser>query().lambda()
//                .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode())
//                .in(SysUser::getUserId, userIdList)).get(0);
////            SysUser user = sysUserMapper.selectOne(Wrappers.<SysUser>query().lambda()
////                .last(" user_id = (select config_value from sys_config where config_key = 'handle_user_id')"));
//            process.setUserId(user.getUserId());
//            process.setUserName(user.getUserName());
//            process.setAlarmName(plan.getPlanName());
//            process.setAlarmId(addAlarmInfo.getId());
//            process.setHandleState(HandleProcessState.WAIT.getCode());
////            alarmIssues.deleteCharAt(alarmIssues.length() - 1);
//            process.setAlarmContent(alarmIssues.toString());
//            process.setProcessOrder(0L);
//            process.setPointType(AlarmPointTypeEnum.DEVICE.getCode());
//            alarmHandleProcessMapper.insert(process);
            Boolean autoEvent = autoEventDispatch(device, addAlarmInfo, plan, alarmIssues);
            log.info("系统预警自动派发成功状态->",autoEvent);
            sendMessageFlag = true;
//            //发送短信通知
            //alarmInformNotification(device,factorName,factorData);
//            enterpriseAlarmNotification(device,factorName,factorData);
        }
        return sendMessageFlag;
    }
    /**
     * 设备预警事件自动派发
     * @param
     * @return
     */
    private Boolean autoEventDispatch(DrainDevice device,
                                      AlarmInfo alarmInfo,
                                      AlarmPlan plan,
                                      StringBuffer alarmIssues){
        // 拿到该设备下的相关负责id（以","分隔）
        String deviceDirector = drainDeviceMapper.selectOne(Wrappers.<DrainDevice>query().lambda()
            .eq(DrainDevice::getId, device.getId())
            .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())).getDeviceDirector();
        // 使用stream将以","分隔的字符串转为List<Long>
        List<Long> deviceDirectorIds = Arrays.stream(deviceDirector.split(","))
            .map(String::trim)          // 去除字符串中的空格
            .filter(StringUtils::isNotEmpty)  // 过滤掉空字符串
            .map(Long::parseLong)       // 将字符串转换为Long类型
            .collect(Collectors.toList());
        //创建初始节点
        AlarmHandleProcess process0 = new AlarmHandleProcess();
        process0.setUserName("系统自动分派");
        process0.setAlarmName("设备预警事件自动派发");
        process0.setAlarmId(alarmInfo.getId());
        //设置部门
        process0.setDeptName("系统分派");
        process0.setHandleState(HandleProcessState.WAIT.getCode());
        process0.setAlarmContent(alarmIssues.toString());
        process0.setProcessOrder(0L);
        process0.setHandleResult("已分派给相关负责人");
        process0.setPointType(AlarmPointTypeEnum.DEVICE.getCode());
        process0.setProcessType(AlarmPointTypeEnum.DEVICE.getCode());
        alarmHandleProcessMapper.insert(process0);
        if (!deviceDirectorIds.isEmpty()){
            deviceDirectorIds.forEach(director ->{
                AlarmHandleProcess process = new AlarmHandleProcess();
                //项目管理人员的手机号
                SysUser directorUser = sysUserMapper.selectOne(Wrappers.<SysUser>query().lambda()
                    .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(SysUser::getUserId, director)
                    .eq(SysUser::getStatus, "0"));
                process.setUserId(directorUser.getUserId());
                process.setUserName(directorUser.getNickName());
                process.setAlarmName(plan.getPlanName());
                //设置部门
                process.setDeptId(directorUser.getDeptId());
                if (directorUser.getDeptId() != null){
                    SysDept sysDept = sysDeptService.selectDeptById(directorUser.getDeptId());
                    if (sysDept != null){
                        process.setDeptName(sysDept.getDeptName());
                    }
                }
                process.setAlarmId(alarmInfo.getId());
                process.setHandleState(HandleProcessState.WAIT.getCode());
                process.setAlarmContent(alarmIssues.toString());
                process.setProcessOrder(process0.getProcessOrder()+1L);
                process.setPointType(AlarmPointTypeEnum.DEVICE.getCode());
                process.setProcessType(AlarmPointTypeEnum.DEVICE.getCode());
                alarmHandleProcessMapper.insert(process);
            });
        }
        return true;
    }

    private Boolean autoEventDispatchVideo(AlarmInfo alarmInfo){
        // 拿到该设备下的相关负责id（以","分隔）
        String deviceDirector = drainDeviceMapper.selectOne(Wrappers.<DrainDevice>query().lambda()
            .eq(DrainDevice::getId, alarmInfo.getDeviceId())
            .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())).getDeviceDirector();
        // 使用stream将以","分隔的字符串转为List<Long>
        List<Long> deviceDirectorIds = Arrays.stream(deviceDirector.split(","))
            .map(String::trim)          // 去除字符串中的空格
            .filter(StringUtils::isNotEmpty)  // 过滤掉空字符串
            .map(Long::parseLong)       // 将字符串转换为Long类型
            .collect(Collectors.toList());
        //创建初始节点
        AlarmHandleProcess process0 = new AlarmHandleProcess();
        process0.setUserName("系统自动分派");
        process0.setAlarmName("设备预警事件自动派发");
        process0.setAlarmId(alarmInfo.getId());
        //设置部门
        process0.setDeptName("系统分派");
        process0.setHandleState(HandleProcessState.WAIT.getCode());
        process0.setAlarmContent(alarmInfo.getAlarmContent());
        process0.setProcessOrder(0L);
        process0.setHandleResult("已分派给相关负责人");
        process0.setPointType(AlarmPointTypeEnum.DEVICE.getCode());
        process0.setProcessType(AlarmPointTypeEnum.DEVICE.getCode());
        alarmHandleProcessMapper.insert(process0);
        if (!deviceDirectorIds.isEmpty()){
            deviceDirectorIds.forEach(director ->{
                AlarmHandleProcess process = new AlarmHandleProcess();
                //项目管理人员的手机号
                SysUser directorUser = sysUserMapper.selectOne(Wrappers.<SysUser>query().lambda()
                    .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(SysUser::getUserId, director)
                    .eq(SysUser::getStatus, "0"));
                process.setUserId(directorUser.getUserId());
                process.setUserName(directorUser.getNickName());
                process.setAlarmName(alarmInfo.getAlarmName());
                //设置部门
                process.setDeptId(directorUser.getDeptId());
                if (directorUser.getDeptId() != null){
                    SysDept sysDept = sysDeptService.selectDeptById(directorUser.getDeptId());
                    if (sysDept != null){
                        process.setDeptName(sysDept.getDeptName());
                    }
                }
                process.setAlarmId(alarmInfo.getId());
                process.setHandleState(HandleProcessState.WAIT.getCode());
                process.setAlarmContent(alarmInfo.getAlarmContent());
                process.setProcessOrder(process0.getProcessOrder()+1L);
                process.setPointType(AlarmPointTypeEnum.DEVICE.getCode());
                process.setProcessType(AlarmPointTypeEnum.DEVICE.getCode());
                alarmHandleProcessMapper.insert(process);
            });
        }
        return true;
    }

    /**
     * 生成预警短信通知-业务审核短信通知（事件生成时的审核）
     * @param
     * @return
     */
    private Boolean alarmInformNotification(DrainDevice device,
                                            StringBuffer factorName,
                                            StringBuffer factorData){
        //相关部门的角色id
        List<Long> roleIdList = sysRoleMapper.selectList(Wrappers.<SysRole>query().lambda()
                .eq(SysRole::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(SysRole::getRoleType, 6)
                .eq(SysRole::getStatus, "0")
                .select(SysRole::getRoleId))
            .stream().map(SysRole::getRoleId).distinct().collect(Collectors.toList());
        //获取角色id
        List<Long> userIdList = sysUserRoleMapper.selectList(Wrappers.<SysUserRole>query().lambda()
                .in(SysUserRole::getRoleId, roleIdList))
            .stream().map(SysUserRole::getUserId).distinct().collect(Collectors.toList());
        //项目管理人员的手机号
        List<String> phoneList = sysUserMapper.selectList(Wrappers.<SysUser>query().lambda()
                .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode())
                .in(SysUser::getUserId, userIdList)
                .select(SysUser::getPhonenumber))
            .stream().map(SysUser::getPhonenumber).collect(Collectors.toList());
//        SysUser user = sysUserMapper.selectOne(Wrappers.<SysUser>query().lambda()
//            .last(" user_id = (select config_value from sys_config where config_key = 'handle_user_id')"));
        String deviceType = null;
        if(DeviceTypeEnum.PIPE.getCode().equals(device.getDeviceType())){
            deviceType = DeviceTypeEnum.PIPE.getDesc();
        }else if(DeviceTypeEnum.DTUIP.getCode().equals(device.getDeviceType())){
            deviceType = DeviceTypeEnum.DTUIP.getDesc();
        }else if(DeviceTypeEnum.RIVER_DRAIN.getCode().equals(device.getDeviceType())){
            deviceType = DeviceTypeEnum.RIVER_DRAIN.getDesc();
        }else if(DeviceTypeEnum.RAIN_OUTLET.getCode().equals(device.getDeviceType())){
            deviceType = DeviceTypeEnum.RAIN_OUTLET.getDesc();
        }
        String templateParas = "";
//        phoneList.add("17788566410");
//        phoneList.add("17826738805");
        String receiver = StringUtils.join(phoneList, ",");
        //+ ","+"\"" + " " + "\""
        templateParas = "[" +"\""+ "设备告警" +"\""+"]";
//        templateParas = "[" +"\""+ deviceType +"\""+ ","+"\"" + device.getDeviceName() + "\""+","+"\"" + factorName +"\""+"]";
//        boolean b = sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getAlarmInformUser(), templateParas, "");
        boolean b = sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getBusinessReviewformUser(), templateParas, "");
        return b;
    }


    /**
     * 企业告警通知
     * @param
     * @return
     */
    private Boolean enterpriseAlarmNotification(DrainDevice device,
                                            StringBuffer factorName,
                                            StringBuffer factorData){
        Boolean flag = false;
        List<String> phoneList = new ArrayList<>();
        String companyName = " ";
        String deviceType = null;
        DrainDeviceRelation relation = drainDeviceRelationMapper.selectOne(Wrappers.<DrainDeviceRelation>query().lambda()
            .eq(DrainDeviceRelation::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(DrainDeviceRelation::getDeviceId, device.getId())
            .eq(DrainDeviceRelation::getRelationType,1)
            .eq(DrainDeviceRelation::getDeviceType,device.getDeviceType()));
        if(relation != null && !Objects.isNull(relation)){
            Company company = companyManager.selectOne(Wrappers.<Company>query().lambda()
                .eq(Company::getId, relation.getTargetId())
                .eq(Company::getDelFlag, DelFlagEnum.OK.getCode()));
            if(company != null && Objects.nonNull(company)){
                phoneList.add(company.getCompanyPhone());
                companyName = company.getCompanyName();
                flag = true;
            }
        }
        if(DeviceTypeEnum.PIPE.getCode().equals(device.getDeviceType())){
            deviceType = DeviceTypeEnum.PIPE.getDesc();
        }else if(DeviceTypeEnum.DTUIP.getCode().equals(device.getDeviceType())){
            deviceType = DeviceTypeEnum.DTUIP.getDesc();
        }else if(DeviceTypeEnum.RIVER_DRAIN.getCode().equals(device.getDeviceType())){
            deviceType = DeviceTypeEnum.RIVER_DRAIN.getDesc();
        }else if(DeviceTypeEnum.RAIN_OUTLET.getCode().equals(device.getDeviceType())){
            deviceType = DeviceTypeEnum.RAIN_OUTLET.getDesc();
        }
        if(flag){
            String templateParas = "";
//            phoneList.add("17826738805");
            String receiver = StringUtils.join(phoneList, ",");
            templateParas = "[" +"\""+ companyName +"\""+ ","+"\"" + deviceType + "\""+","+"\"" + device.getDeviceName() +"\""+","+"\"" + factorName + "\""+","+"\"" + factorData + "\""+"]";
            boolean b = sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getEnterpriseAlarmInformUser(), templateParas, "");
        }
        return flag;
    }


    /**
     * 判断传感器数据是否预警
     */
    private boolean dataIsAlarmByRule(Double reportValue, AlarmPlanDetail detail) {
        try {
            //
            if (reportValue == null || reportValue == 0) {
                return false;
            }
            //获取对应传感器所对应的预警规则，判断预警规则类型后，进行预警判断
            switch (detail.getRuleType()){
                case 0:
                    //默认没有设置预警规则
                    return false;
                case 1:
                    //等于
                    if (reportValue == detail.getSensorWarningMinValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 2:
                    //大于（包含）
                    if (reportValue >= detail.getSensorWarningMinValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 3:
                    //大于（不包含）
                    if (reportValue > detail.getSensorWarningMinValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 4:
                    //小于（包含）
                    if (reportValue <= detail.getSensorWarningMinValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 5:
                    //小于（不包含）
                    if (reportValue < detail.getSensorWarningMinValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 6:
                    //介于之间（包含）
                    if (reportValue >= detail.getSensorWarningMinValue().doubleValue() &&
                    reportValue <= detail.getSensorWarningMaxValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 7:
                    //介于之间（不包含）
                    if (reportValue > detail.getSensorWarningMinValue().doubleValue() &&
                        reportValue < detail.getSensorWarningMaxValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 8:
                    //介于之外（包含）
                    if (reportValue <= detail.getSensorWarningMinValue().doubleValue() ||
                    reportValue >= detail.getSensorWarningMaxValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                case 9:
                    //介于之外（不包含）
                    if (reportValue < detail.getSensorWarningMinValue().doubleValue() ||
                        reportValue > detail.getSensorWarningMaxValue().doubleValue()){
                        return true;
                    }else {
                        return false;
                    }
                default:
                    log.info("传感器预警规则不规范");
            }
        } catch (Exception e) {
            log.error("判断设备传感器数据是否预警，异常 -> ", e);
        }
        return false;
    }

    public void syncAlarmHikVisionData(){
        List<HIKVISIONAlarmResp> resp = hikvisionManager.alarmListData();
        if (resp == null){
            return;
        }
        try {
            SimpleDateFormat dateFormat= new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            for(HIKVISIONAlarmResp r : resp){
                if(0 != r.getAlarmStatus()){
                    continue;
                }
                AlarmInfo alarmInfo = alarmInfoMapper.selectOne(
                    Wrappers.<AlarmInfo>query().lambda()
                        .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
                        .eq(AlarmInfo::getState, 1)
                        .eq(AlarmInfo::getSerialNumber, r.getDeviceId())
                        .last("limit 1")
                );
                if (alarmInfo != null) {
                    Date date = alarmInfo.getLastReportTime();
                    int result = alarmInfo.getLastReportTime().compareTo(dateFormat.parse(r.getAlarmTime()));
                    if (result < 0){
                        date = dateFormat.parse(r.getAlarmTime());
                    }
                    LambdaUpdateWrapper<AlarmInfo> updateWrapper = new LambdaUpdateWrapper<>();
                    updateWrapper
                        .eq(AlarmInfo::getSerialNumber, r.getDeviceId())
                        .set(AlarmInfo::getAlarmSize, alarmInfo.getAlarmSize() + 1)
                        .set(AlarmInfo::getLastReportTime, date);
                    alarmInfoMapper.update(null, updateWrapper);
                }else{
                    AlarmInfo alarmInfoBo = new AlarmInfo();
                    DrainDevice drainDevice = drainDeviceMapper.selectOne(
                        Wrappers.<DrainDevice>query().lambda()
                            .eq(DrainDevice::getDeviceSerial, r.getDeviceId())
                            .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
                    );
                    alarmInfoBo.setAlarmName("AI视频预警");
                    alarmInfoBo.setAlarmSize(1l);
                    alarmInfoBo.setReportTime(dateFormat.parse(r.getAlarmTime()));
                    alarmInfoBo.setLastReportTime(dateFormat.parse(r.getAlarmTime()));
                    alarmInfoBo.setState(1l);
                    alarmInfoBo.setPointType(AlarmPointTypeEnum.DEVICE.getCode().intValue());
                    alarmInfoBo.setAlarmContent(r.getAlarmTypeName());
                    alarmInfoBo.setDeviceId(drainDevice.getId());
                    alarmInfoBo.setDeviceName(drainDevice.getDeviceName());
                    alarmInfoBo.setDeviceType(DeviceTypeEnum.JiaPu_Video.getCode());
                    alarmInfoBo.setSerialNumber(r.getDeviceId());
                    String url = imageUrls(r);
                    alarmInfoBo.setAlarmPhoto(url);
                    boolean flag = alarmInfoService.save(alarmInfoBo);
                    if (flag) {
                        autoEventDispatchVideo(alarmInfoBo);
                    }
//                    alarmInfoService.busInsertByBo(alarmInfoBo);
                }
            }
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public String image(String imageUrl){
        String result = "";
        try {
//            String imageUrl = "http://121.37.131.167:6040/pic?dd00=3402lc1-do6b1a*31f7568d-0c55f68b5*211==sp**115==t4*4217073090l0*7022=1o4*815-=823e40pi18ao=0-a50090&AccessKeyId=Dk7VfaaWVnuZYQoK&Expires=33238377293&Signature=9KmrmiLa+Ew41LjKJvpI7ar2Ud4=&Algorithm=0";
            String replace = imageUrl.replace("192.168.0.220:6120", "121.37.131.167:6040");
            URL url = new URL(replace);
            InputStream inputStream = url.openStream();
            String name = "imageVideo" + new Date();
            MultipartFile image = convertToMultipartFile(inputStream, name, "text/plain");
            SysOss upload = sysOssService.upload(image);
            result = upload.getUrl();
            inputStream.close();
//            System.out.println("result返回结果示例: " + upload.getUrl());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    private MultipartFile convertToMultipartFile(InputStream inputStream, String originalFilename, String contentType) throws IOException {
        MokMultipartFile mockMultipartFile = new MokMultipartFile(originalFilename, originalFilename,contentType,inputStream);
        return mockMultipartFile;
    }

    private String imageUrls(HIKVISIONAlarmResp resp){
        String urls = "";
        if(resp.getImageUrlList().size() > 0){
            for(String u : resp.getImageUrlList()){
                String url = aesDecrypt("Dk7VfaaWVnuZYQoK",u);
                boolean base64 = isBase64(url);
                if(base64){
                    url = new String( Base64.getDecoder().decode(url));
                }
                url = image(url);
                urls = urls + "," + url;
            }
        }
        return urls.substring(1);
    }

    private boolean isBase64(String str) {
        try {
            Base64.getDecoder().decode(str);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    private String aesDecrypt(String key,String content){
        if(StringUtils.isBlank(key) || StringUtils.isBlank(content)){
            return "";
        }
        //生成密钥
        byte[] bytes = key.getBytes(StandardCharsets.UTF_8);
        byte[] keyByte = SecureUtil.generateKey(SymmetricAlgorithm.AES.getValue(), bytes).getEncoded();
        return SecureUtil.aes(keyByte).decryptStr(content);
    }
}
