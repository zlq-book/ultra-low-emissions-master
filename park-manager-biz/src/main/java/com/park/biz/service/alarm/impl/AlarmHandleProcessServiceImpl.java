package com.park.biz.service.alarm.impl;

import cn.hutool.core.bean.BeanUtil;
import com.park.activiti.domain.FlAlarmUserHandle;
import com.park.activiti.domain.util.SecurityUtil;
import com.park.biz.domain.bo.alarm.AlarmHandleProcessBo;
import com.park.biz.domain.bo.alarm.AlarmInfoBo;
import com.park.biz.domain.entity.alarm.AlarmHandleProcess;
import com.park.biz.domain.entity.alarm.AlarmInfo;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.domain.entity.drain.DrainDevice;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.entity.drain.DrainSensor;
import com.park.biz.domain.vo.alarm.AlarmHandleProcessVo;
import com.park.biz.domain.vo.alarm.AlarmInfoVo;
import com.park.biz.mapper.*;
import com.park.biz.service.alarm.IAlarmHandleProcessService;
import com.park.common.config.MessagesConfig;
import com.park.common.core.domain.entity.SysDept;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.domain.model.LoginUser;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.DeviceTypeEnum;
import com.park.common.enums.eventCenter.AlarmInfoState;
import com.park.common.enums.eventCenter.FlAlarmInfoOrReportInfoState;
import com.park.common.enums.eventCenter.HandleProcessState;
import com.park.common.utils.DateUtils;
import com.park.common.utils.SecurityUtils;
import com.park.common.utils.SendMessagesHuaWeiUtils;
import com.park.system.mapper.SysDeptMapper;
import com.park.system.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 告警信息用户处置过程Service业务层处理
 *
 * @author bigtrack
 * @date 2023-12-13
 */
@Service
public class AlarmHandleProcessServiceImpl extends ServicePlusImpl<AlarmHandleProcessMapper, AlarmHandleProcess, AlarmHandleProcessVo> implements IAlarmHandleProcessService {
    @Autowired
    private AlarmInfoMapper alarmInfoMapper;
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private SysDeptMapper sysDeptMapper;
    @Autowired
    private SendMessagesHuaWeiUtils sendMessagesHuaWeiUtils;
    @Autowired
    private MessagesConfig messagesConfig;
    @Autowired
    private DrainDeviceMapper drainDeviceMapper;
    @Autowired
    private DrainDeviceRelationMapper drainDeviceRelationMapper;
    @Autowired
    private CompanyMapper companyManager;
    @Autowired
    private AlarmHandleProcessMapper alarmHandleProcessMapper;


    @Override
    public AlarmHandleProcessVo queryById(Long id){
        return getVoById(id);
    }

    @Override
    public TableDataInfo<AlarmHandleProcessVo> queryPageList(AlarmHandleProcessBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AlarmHandleProcess> lqw = buildQueryWrapper(bo);
        Page<AlarmHandleProcessVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<AlarmHandleProcessVo> queryList(AlarmHandleProcessBo bo) {
        LambdaQueryWrapper<AlarmHandleProcess> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<AlarmHandleProcess> buildQueryWrapper(AlarmHandleProcessBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AlarmHandleProcess> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, AlarmHandleProcess::getUserId, bo.getUserId());
        lqw.eq(bo.getAlarmId() != null, AlarmHandleProcess::getAlarmId, bo.getAlarmId());
        lqw.eq(bo.getDeptId() != null, AlarmHandleProcess::getDeptId, bo.getDeptId());
        lqw.eq(bo.getHandleState() != null, AlarmHandleProcess::getHandleState, bo.getHandleState());
        lqw.eq(StringUtils.isNotBlank(bo.getHandleResult()), AlarmHandleProcess::getHandleResult, bo.getHandleResult());
        lqw.eq(StringUtils.isNotBlank(bo.getHandlePic()), AlarmHandleProcess::getHandlePic, bo.getHandlePic());
        lqw.eq(bo.getHandled() != null, AlarmHandleProcess::getHandled, bo.getHandled());
        lqw.eq(bo.getParentId() != null, AlarmHandleProcess::getParentId, bo.getParentId());
        lqw.eq(bo.getSonId() != null, AlarmHandleProcess::getSonId, bo.getSonId());
        lqw.eq(bo.getHandleTime() != null, AlarmHandleProcess::getHandleTime, bo.getHandleTime());
        return lqw;
    }

    @Override
    public Boolean insertByBo(AlarmHandleProcessBo bo) {
        AlarmHandleProcess add = BeanUtil.toBean(bo, AlarmHandleProcess.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(AlarmHandleProcessBo bo) {
        AlarmHandleProcess update = BeanUtil.toBean(bo, AlarmHandleProcess.class);
//        AlarmInfo alarmInfo = BeanUtil.toBean(bo, AlarmHandleProcess.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(AlarmHandleProcess entity){
        // 做一些数据校验,如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }

    @Override
    @Transactional
    public Boolean shareLeaders(String leaderIds,String alarmId) {
        String[] ids = leaderIds.split(",");
        Collection<AlarmHandleProcess> list = new ArrayList<>();

        AlarmInfo alarmInfo = new AlarmInfo();
        alarmInfo.setState(AlarmInfoState.WELL.getCode());
        alarmInfoMapper.update(alarmInfo,Wrappers.<AlarmInfo>query().lambda()
            .eq(AlarmInfo::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmInfo::getId,alarmId));
        AlarmHandleProcess handleUser = baseMapper.selectOne(Wrappers.<AlarmHandleProcess>query().lambda()
            .eq(AlarmHandleProcess::getProcessOrder,0)
            .eq(AlarmHandleProcess::getAlarmId, Long.valueOf(alarmId)));
        handleUser.setHandleState(HandleProcessState.SHARE.getCode());
        handleUser.setHandled(1L);
        handleUser.setHandleTime(DateUtils.getNowDate());
        updateById(handleUser);
        for (String id:ids) {
            AlarmHandleProcess add = new AlarmHandleProcess();
            add.setAlarmId(Long.valueOf(alarmId));
            add.setParentId(handleUser.getId());
            add.setHandleState(HandleProcessState.WAIT.getCode());
            add.setUserId(Long.valueOf(id));
            add.setAlarmName(handleUser.getAlarmName());
            add.setAlarmContent(handleUser.getAlarmContent());
            add.setAlarmId(handleUser.getAlarmId());
            add.setAlarmName(handleUser.getAlarmName());
            add.setProcessOrder(handleUser.getProcessOrder()+1);
            add.setPointType(handleUser.getPointType());
            SysUser user = sysUserMapper.selectUserById(Long.valueOf(id));
            SysDept dept = sysDeptMapper.selectOne(Wrappers.<SysDept>query().lambda()
                .eq(SysDept::getDeptId, user.getDeptId()));
            add.setUserName(user.getNickName());
            add.setDeptId(dept.getDeptId());
            add.setDeptName(dept.getDeptName());
            list.add(add);
        }
        Boolean flag =  saveBatch(list);
        List<String> idList = new ArrayList<>();
        List<String> phoneList = new ArrayList<>();
        AlarmInfo alarmInfoNotice = alarmInfoMapper.selectById(alarmId);
        LoginUser loginUser = SecurityUtils.getLoginUser();
        for (String id : ids) {
            if(!loginUser.getUserId().toString().equals(id)){
                idList.add(id);
            }
        }
        String templateParas = "";
        String deviceType = null;

        idList.forEach(id ->{
            SysUser sysUser = sysUserMapper.selectUserById(Long.valueOf(id));
            if(sysUser != null){
                phoneList.add(sysUser.getPhonenumber());
            }
        });
//        idList.add("17826738805");
        String receiver = StringUtils.join(phoneList, ",");
        DrainDevice device = drainDeviceMapper.selectOne(Wrappers.<DrainDevice>query().lambda()
            .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(DrainDevice::getId, alarmInfoNotice.getDeviceId()));
        if(device != null && Objects.nonNull(device)){
            if(DeviceTypeEnum.PIPE.getCode().equals(device.getDeviceType())){
                deviceType = DeviceTypeEnum.PIPE.getDesc();
            }else if(DeviceTypeEnum.DTUIP.getCode().equals(device.getDeviceType())){
                deviceType = DeviceTypeEnum.DTUIP.getDesc();
            }else if(DeviceTypeEnum.RIVER_DRAIN.getCode().equals(device.getDeviceType())){
                deviceType = DeviceTypeEnum.RIVER_DRAIN.getDesc();
            }else if(DeviceTypeEnum.RAIN_OUTLET.getCode().equals(device.getDeviceType())){
                deviceType = DeviceTypeEnum.RAIN_OUTLET.getDesc();
            }
        }
        if(alarmInfoNotice.getPointType().equals(1)){
            templateParas = "[" +"\""+ deviceType +"\""+ ","+"\"" + alarmInfoNotice.getDeviceName() + "\""+","+"\"" + alarmInfoNotice.getSensorName() +"\""+","+"\"" + alarmInfoNotice.getAlarmData() +"]";
            sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getAlarmInformUser(), templateParas, "");
        }else if(alarmInfoNotice.getPointType().equals(2)){
            templateParas = "[" +"\""+ alarmInfoNotice.getDevicePlace() +"\""+ ","+"\"" + alarmInfoNotice.getAlarmName() + "\""+"]";
            sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getProblemInformUser(), templateParas, "");
        }
        Long count = alarmHandleProcessMapper.selectCount(Wrappers.<AlarmHandleProcess>query().lambda()
            .eq(AlarmHandleProcess::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmHandleProcess::getAlarmId, alarmId)
            .eq(AlarmHandleProcess::getProcessOrder, 1));
        if(count > 0){
            //企业通知预警
            if(alarmInfoNotice.getPointType().equals(1)){
                enterpriseAlarmNotification(device,alarmInfoNotice.getSensorName(),alarmInfoNotice.getAlarmData());
            }
        }
        return flag;
    }


    /**
     * 企业告警通知
     * @param
     * @return
     */
    private Boolean enterpriseAlarmNotification(DrainDevice device,
                                                String factorName,
                                                String factorData){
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
            //phoneList.add("17826738805");
            String receiver = StringUtils.join(phoneList, ",");
            templateParas = "[" +"\""+ companyName +"\""+ ","+"\"" + deviceType + "\""+","+"\"" + device.getDeviceName() +"\""+","+"\"" + factorName + "\""+","+"\"" + factorData + "\""+"]";
            boolean b = sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getEnterpriseAlarmInformUser(), templateParas, "");
        }
        return flag;
    }

    @Override
    public int shareHandleUser(AlarmHandleProcess alarmHandleProcess) {
        AlarmHandleProcess parentProcess =
            baseMapper.selectById(alarmHandleProcess.getParentId());
        parentProcess.setHandleState(HandleProcessState.SHARE.getCode());
        alarmHandleProcess.setUserName(sysUserMapper.selectUserById(alarmHandleProcess.getUserId()).getNickName());
        alarmHandleProcess.setHandleState(HandleProcessState.WAIT.getCode());
        alarmHandleProcess.setDeptName(parentProcess.getDeptName());
        alarmHandleProcess.setDeptId(parentProcess.getDeptId());
        alarmHandleProcess.setAlarmName(parentProcess.getAlarmName());
        alarmHandleProcess.setAlarmContent(parentProcess.getAlarmContent());
        alarmHandleProcess.setAlarmId(parentProcess.getAlarmId());
        alarmHandleProcess.setAlarmName(parentProcess.getAlarmName());
        alarmHandleProcess.setProcessOrder(parentProcess.getProcessOrder()+1);
        alarmHandleProcess.setPointType(parentProcess.getPointType());
        boolean b = save(alarmHandleProcess);
        parentProcess.setSonId(alarmHandleProcess.getId());
        parentProcess.setId(alarmHandleProcess.getParentId());
        parentProcess.setSonId(alarmHandleProcess.getId());
        parentProcess.setHandled(1L);
        parentProcess.setHandleTime(DateUtils.getNowDate());
        baseMapper.updateById(parentProcess);

        List<String> phoneList = new ArrayList<>();
        AlarmInfo alarmInfoNotice = alarmInfoMapper.selectById(alarmHandleProcess.getAlarmId());
        LoginUser loginUser = SecurityUtils.getLoginUser();
        String templateParas = "";
        String deviceType = null;
        SysUser sysUser = sysUserMapper.selectUserById(alarmHandleProcess.getUserId());
        phoneList.add(sysUser.getPhonenumber());
        //idList.add("17826738805");
        String receiver = StringUtils.join(phoneList, ",");
        DrainDevice device = drainDeviceMapper.selectOne(Wrappers.<DrainDevice>query().lambda()
            .eq(DrainDevice::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(DrainDevice::getId, alarmInfoNotice.getDeviceId()));
        if(DeviceTypeEnum.PIPE.getCode().equals(device.getDeviceType())){
            deviceType = DeviceTypeEnum.PIPE.getDesc();
        }else if(DeviceTypeEnum.DTUIP.getCode().equals(device.getDeviceType())){
            deviceType = DeviceTypeEnum.DTUIP.getDesc();
        }else if(DeviceTypeEnum.RIVER_DRAIN.getCode().equals(device.getDeviceType())){
            deviceType = DeviceTypeEnum.RIVER_DRAIN.getDesc();
        }else if(DeviceTypeEnum.RAIN_OUTLET.getCode().equals(device.getDeviceType())){
            deviceType = DeviceTypeEnum.RAIN_OUTLET.getDesc();
        }
        if(alarmInfoNotice.getPointType().equals(1)){
            templateParas = "[" +"\""+ deviceType +"\""+ ","+"\"" + alarmInfoNotice.getDeviceName() + "\""+","+"\"" + alarmInfoNotice.getSensorName() +"\""+"]";
            sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getAlarmInformUser(), templateParas, "");
        }else if(alarmInfoNotice.getPointType().equals(2)){
            templateParas = "[" +"\""+ alarmInfoNotice.getDevicePlace() +"\""+ ","+"\"" + alarmInfoNotice.getAlarmName() + "\""+"]";
            sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getProblemInformUser(), templateParas, "");
        }
        if(b) {return 1;}
        else {return 0;}
    }

    @Override
    public TableDataInfo<AlarmHandleProcessVo> myNotList(AlarmHandleProcessBo bo, PageQuery pageQuery, Long userId) {
        LambdaQueryWrapper<AlarmHandleProcess> lqw = buildQueryWrapper(bo);
        lqw.eq(AlarmHandleProcess::getUserId,userId);
        lqw.eq(bo.getPointType() != null,AlarmHandleProcess::getPointType,bo.getPointType());
        lqw.eq(AlarmHandleProcess::getHandled,0L);
        lqw.in(AlarmHandleProcess::getHandleState,Arrays.asList(1L));
        lqw.orderByDesc(AlarmHandleProcess::getUpdateTime);
        lqw.groupBy(AlarmHandleProcess::getAlarmId);
        Page<AlarmHandleProcessVo> result = pageVo(pageQuery.build(), lqw);
        List<AlarmHandleProcessVo> alarmHandleProcessVos = result.getRecords();
        alarmHandleProcessVos.forEach(a->{
            AlarmInfo alarmInfo = alarmInfoMapper.selectById(a.getAlarmId());
            a.setDeviceType(alarmInfo.getDeviceType());
            a.setDevicePlace(alarmInfo.getDevicePlace());
            a.setDeviceName(alarmInfo.getDeviceName());
            a.setSensorName(alarmInfo.getSensorName());
            a.setAlarmData(alarmInfo.getAlarmData());
            a.setAlarmPhoto(alarmInfo.getAlarmPhoto());
        });
        result.setRecords(alarmHandleProcessVos);
        return TableDataInfo.build(result);
    }

    @Override
    public TableDataInfo<AlarmHandleProcessVo> myAlredyList(AlarmHandleProcessBo bo, PageQuery pageQuery, Long userId) {
        LambdaQueryWrapper<AlarmHandleProcess> lqw = buildQueryWrapper(bo);
        lqw.eq(AlarmHandleProcess::getUserId,userId);
        lqw.eq(AlarmHandleProcess::getHandled,1);
        lqw.in(AlarmHandleProcess::getHandleState,Arrays.asList(2L,3L,4L,6L));
        lqw.orderByDesc(AlarmHandleProcess::getUpdateTime);
        lqw.eq(bo.getPointType() != null,AlarmHandleProcess::getPointType,bo.getPointType());
//        lqw.in(AlarmHandleProcess::getHandleState, Arrays.asList(HandleProcessState.SHARE.getCode(),HandleProcessState.SUBMIT.getCode(),HandleProcessState.RETREAT.getCode(),HandleProcessState.END.getCode()));
//        lqw.last("and handled = 1 and handle_state in (2,3,4,6)");
        lqw.groupBy(AlarmHandleProcess::getAlarmId);
        Page<AlarmHandleProcessVo> result = pageVo(pageQuery.build(), lqw);
        List<AlarmHandleProcessVo> alarmHandleProcessVos = result.getRecords();
        alarmHandleProcessVos.forEach(a->{
            AlarmInfo alarmInfo = alarmInfoMapper.selectById(a.getAlarmId());
            a.setDeviceType(alarmInfo.getDeviceType());
            a.setDevicePlace(alarmInfo.getDevicePlace());
            a.setDeviceName(alarmInfo.getDeviceName());
            a.setSensorName(alarmInfo.getSensorName());
            a.setAlarmData(alarmInfo.getAlarmData());
        });
        result.setRecords(alarmHandleProcessVos);
        return TableDataInfo.build(result);
    }

    @Override
    public void ignore(Long alarmInfoId) {
        AlarmInfo alarmInfo = new AlarmInfo();
        alarmInfo.setId(alarmInfoId);
        alarmInfo.setState(AlarmInfoState.MISINFORMATION.getCode());
        alarmInfoMapper.updateById(alarmInfo);
        AlarmHandleProcess process = new AlarmHandleProcess();
        process.setAlarmId(alarmInfoId);
        process.setHandled(1L);
        process.setHandleState(HandleProcessState.SUBMIT.getCode());
        baseMapper.update(process,
            Wrappers.<AlarmHandleProcess>query().lambda()
                .eq(AlarmHandleProcess::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(AlarmHandleProcess::getAlarmId, alarmInfoId));
        baseMapper.ignore(alarmInfoId);
    }

    @Override
    public TableDataInfo<AlarmHandleProcessVo> alarmList(AlarmHandleProcessBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AlarmHandleProcess> lqw = buildQueryWrapper(bo);
        Page<AlarmHandleProcessVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public int handle(String handleResult,String handlePic,String processId) {
        AlarmHandleProcess process = new AlarmHandleProcess();
        process.setHandleResult(handleResult);
        process.setHandled(1L);
        process.setHandlePic(handlePic);
        process.setHandleState(HandleProcessState.SUBMIT.getCode());
        process.setId(Long.valueOf(processId));
        if(haolemei(process.getAlarmId())){

        };
        return baseMapper.updateById(process);
    }

    private boolean haolemei(Long alarmId) {
        Long num = baseMapper.selectCount(Wrappers.<AlarmHandleProcess>query().lambda().eq(AlarmHandleProcess::getAlarmId,alarmId).eq(AlarmHandleProcess::getHandled,0));
        if(num>0){
            return true;
        }
        return false;
    }


    /**
     * 退回处置流程
     */
    @Override
    public int retreat(Long processId) {
        //退回处置流程给审核人发个短信
        AlarmHandleProcess info = baseMapper.selectById(processId);
        info.setHandled(1L);
        info.setHandleState(2L);
//        LambdaQueryWrapper<AlarmHandleProcess> qr = Wrappers.<AlarmHandleProcess>query().lambda()
//            .eq(AlarmHandleProcess::getAlarmId, info.getAlarmId())
//            .eq(AlarmHandleProcess::getDelFlag, DelFlagEnum.OK.getCode()).last("and handle_state = 1");
//        Long processNum = baseMapper.selectCount(qr);
        //没人管了，流程状态变更
//        if(processNum==0){
//            LambdaQueryWrapper<AlarmHandleProcess> qr1 = Wrappers.<AlarmHandleProcess>query().lambda()
//                .eq(AlarmHandleProcess::getAlarmId, info.getAlarmId())
//                .eq(AlarmHandleProcess::getDelFlag, DelFlagEnum.OK.getCode()).last("and handle_state = 4");
////            Long processNum = baseMapper.selectCount(qr1);
//            AlarmInfo alarmInfo = new AlarmInfo();
//            alarmInfo.setId(info.getAlarmId());
//            alarmInfo.setState(AlarmInfoState.WAIT.getCode());
//            alarmInfoMapper.updateById(alarmInfo);
//        }
//        AlarmHandleProcess alarmInfo = baseMapper.selectOne(Wrappers.<AlarmHandleProcess>query().lambda().eq(AlarmHandleProcess::getProcessOrder,1L).eq(AlarmHandleProcess::getAlarmId,info.getAlarmId()));
//        SysUser user = sysUserMapper.selectById(alarmInfo);
        //发短信
//        user.getPhonenumber();

        //拿到上一级处理节点
        if(info != null && info.getParentId() != null){
            //上一节点信息
            AlarmHandleProcess parentProcess = baseMapper.selectById(info.getParentId());
            List<String> phoneList = new ArrayList<>();
            //拿到上一节点的手机号
            SysUser user = sysUserMapper.selectUserById(parentProcess.getUserId());
            AlarmInfo alarmInfoNotice = alarmInfoMapper.selectById(info.getAlarmId());
            LoginUser loginUser = SecurityUtils.getLoginUser();
            SysUser backUser = sysUserMapper.selectUserById(loginUser.getUserId());
            String templateParas = "";
            phoneList.add(user.getPhonenumber());
//        idList.add("17826738805");
            String receiver = StringUtils.join(phoneList, ",");
            if(alarmInfoNotice.getPointType().equals(1)){
                templateParas = "[" +"\""+ "设备告警" +"\""+ ","+"\"" + backUser.getNickName() + "\""+"]";
                //sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getTaskBackInformUser(), templateParas, "");
            }else if(alarmInfoNotice.getPointType().equals(2)){
                templateParas = "[" +"\""+ "问题上报" +"\""+ ","+"\"" + backUser.getNickName() + "\""+"]";
                //sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getTaskBackInformUser(), templateParas, "");
            }
        }
        return baseMapper.updateById(info);
    }
}
