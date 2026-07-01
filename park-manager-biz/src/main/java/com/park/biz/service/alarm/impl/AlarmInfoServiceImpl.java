package com.park.biz.service.alarm.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import com.park.activiti.domain.FlAlarmUserHandle;
import com.park.activiti.domain.MyCompany;
import com.park.biz.domain.bo.alarm.AlarmInfoBo;
import com.park.biz.domain.entity.alarm.AlarmHandleProcess;
import com.park.biz.domain.entity.alarm.AlarmInfo;
import com.park.biz.domain.entity.drain.DrainSensor;
import com.park.biz.domain.vo.alarm.*;
import com.park.biz.domain.vo.alarm.Process;
import com.park.biz.domain.vo.drain.DrainSensorVo;
import com.park.biz.mapper.AlarmHandleProcessMapper;
import com.park.biz.mapper.AlarmInfoMapper;
import com.park.biz.service.alarm.IAlarmInfoService;
import com.park.common.config.MessagesConfig;
import com.park.common.core.domain.entity.SysRole;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;
import com.park.common.enums.AlarmPointTypeEnum;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.eventCenter.AlarmInfoState;
import com.park.common.enums.eventCenter.HandleProcessState;
import com.park.common.utils.BeanCopyUtils;
import com.park.common.utils.SendMessagesHuaWeiUtils;
import com.park.system.domain.SysUserRole;
import com.park.system.mapper.SysRoleMapper;
import com.park.system.mapper.SysUserMapper;
import com.park.system.mapper.SysUserRoleMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.common.utils.StringUtils;

import java.security.Security;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 告警信息Service业务层处理
 *
 * @author bigtrack
 * @date 2023-12-11
 */
@Service
public class AlarmInfoServiceImpl extends ServicePlusImpl<AlarmInfoMapper, AlarmInfo, AlarmInfoVo> implements IAlarmInfoService {
    @Autowired
    private AlarmHandleProcessMapper alarmHandleProcessMapper;
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private SysRoleMapper sysRoleMapper;
    @Autowired
    private SendMessagesHuaWeiUtils sendMessagesHuaWeiUtils;
    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;
    @Autowired
    private MessagesConfig messagesConfig;

    @Override
    public AlarmInfoVo queryById(Long id){
        return getVoById(id);
    }

    @Override
    public TableDataInfo<AlarmInfoVo> queryPageList(AlarmInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AlarmInfo> lqw = buildQueryWrapper(bo);
        Page<AlarmInfoVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(alarmInfoVo -> {
            SysUser sysUser = sysUserMapper.selectUserByUserName(alarmInfoVo.getCreateBy());
            if(sysUser != null && StringUtils.isNotEmpty(sysUser.getNickName())){
                alarmInfoVo.setCreateBy(sysUser.getNickName());
            }
        });
        return TableDataInfo.build(result);
    }

    @Override
    public List<AlarmInfoVo> queryList(AlarmInfoBo bo) {
        LambdaQueryWrapper<AlarmInfo> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<AlarmInfo> buildQueryWrapper(AlarmInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AlarmInfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getDeviceType() != null, AlarmInfo::getDeviceType, bo.getDeviceType());
        lqw.eq(bo.getDeviceId() != null, AlarmInfo::getDeviceId, bo.getDeviceId());
        lqw.like(StringUtils.isNotBlank(bo.getDeviceName()), AlarmInfo::getDeviceName, bo.getDeviceName());
        lqw.eq(StringUtils.isNotBlank(bo.getSerialNumber()), AlarmInfo::getSerialNumber, bo.getSerialNumber());
        lqw.eq(StringUtils.isNotBlank(bo.getDevicePlace()), AlarmInfo::getDevicePlace, bo.getDevicePlace());
        lqw.eq(StringUtils.isNotBlank(bo.getSerialNumber()), AlarmInfo::getSerialNumber, bo.getSerialNumber());
        lqw.eq(StringUtils.isNotBlank(bo.getDevicePlace()), AlarmInfo::getDevicePlace, bo.getDevicePlace());
        lqw.like(StringUtils.isNotBlank(bo.getSensorName()), AlarmInfo::getSensorName, bo.getSensorName());
        lqw.orderByDesc(AlarmInfo::getReportTime);
        lqw.eq(StringUtils.isNotBlank(bo.getAlarmData()), AlarmInfo::getAlarmData, bo.getAlarmData());
        lqw.eq(StringUtils.isNotBlank(bo.getUnit()), AlarmInfo::getUnit, bo.getUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getAlarmContent()), AlarmInfo::getAlarmContent, bo.getAlarmContent());
        lqw.eq(bo.getAlarmSize() != null, AlarmInfo::getAlarmSize, bo.getAlarmSize());
        lqw.eq(bo.getAffirmTime() != null, AlarmInfo::getAffirmTime, bo.getAffirmTime());
        lqw.eq(bo.getLastReportTime() != null, AlarmInfo::getLastReportTime, bo.getLastReportTime());
        lqw.eq(bo.getFilingTime() != null, AlarmInfo::getFilingTime, bo.getFilingTime());
        lqw.eq(bo.getState() != null, AlarmInfo::getState, bo.getState());
        lqw.eq(bo.getPointType() != null, AlarmInfo::getPointType, bo.getPointType());
        lqw.eq(bo.getReportTime() != null, AlarmInfo::getReportTime, bo.getReportTime());
        lqw.eq(bo.getDeviceLongitude() != null, AlarmInfo::getDeviceLongitude, bo.getDeviceLongitude());
        lqw.eq(bo.getDeviceLatitude() != null, AlarmInfo::getDeviceLatitude, bo.getDeviceLatitude());
        lqw.ge(StringUtils.isNotEmpty(bo.getSearchStartTime()),AlarmInfo::getReportTime,bo.getSearchStartTime())
            .le(StringUtils.isNotEmpty(bo.getSearchEndTime()),AlarmInfo::getReportTime,bo.getSearchEndTime());
        lqw.like(StringUtils.isNotBlank(bo.getSearchValue()),AlarmInfo::getAlarmName,bo.getSearchValue());
        return lqw;
    }

    @Override
    public Boolean insertByBo(AlarmInfoBo bo) {
        bo.setReportTime(DateUtil.date(System.currentTimeMillis()));
        AlarmInfo add = BeanUtil.toBean(bo, AlarmInfo.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean busInsertByBo(AlarmInfoBo bo) {
        bo.setReportTime(DateUtil.date(System.currentTimeMillis()));
        AlarmInfo add = BeanUtil.toBean(bo, AlarmInfo.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        boolean flag2 = false;
        if (flag) {
            bo.setId(add.getId());
            //info转process
            AlarmHandleProcess process = new AlarmHandleProcess();
            process.setAlarmId(add.getId());
            process.setAlarmName(add.getAlarmName());
            process.setAlarmContent(add.getAlarmContent());
            process.setPointType(Long.valueOf(add.getPointType()));
            process.setHandleState(1L);//待处置状态
            process.setProcessOrder(0L);//设置根节点
            process.setHandled(0L);
            process.setCreateTime(bo.getReportTime());
            process.setCreateBy(bo.getCreateBy());
            int insert = alarmHandleProcessMapper.insert(process);
            if (insert > 0){
                flag2 = true;
            }
        }
        if(flag && flag2){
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
            String templateParas = "";
            //phoneList.add("17826738805");
            String receiver = StringUtils.join(phoneList, ",");
            if(bo.getPointType().equals(1)){
                templateParas = "[" +"\""+ "设备告警" +"\""+"]";
                sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getProblemInformUser(), templateParas, "");
            }else if(bo.getPointType().equals(2)){
//                templateParas = "[" +"\""+ "问题上报" +"\""+ ","+"\"" + bo.getAlarmName() + "\""+"]";
                templateParas = "[" +"\""+ "问题上报" +"\""+"]";
//                sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getProblemInformUser(), templateParas, "");
                sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getBusinessReviewformUser(), templateParas, "");
            }
        }
        return flag && flag2;
    }

    @Override
    public Boolean updateByBo(AlarmInfoBo bo) {
        AlarmInfo update = BeanUtil.toBean(bo, AlarmInfo.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(AlarmInfo entity){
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
    public Boolean revoke(AlarmInfoBo bo) {
        bo.setState(AlarmInfoState.WAIT.getCode());
        alarmHandleProcessMapper.revoke(bo.getId());
        return updateByBo(bo);
    }

    @Override
    public AlarmInfoVo queryAlarm(Long id) {
        AlarmInfoVo vo = queryById(id);
//        List<AlarmHandleProcess> handleProcessList = alarmHandleProcessMapper.processListForAlarm(id);
        List<AlarmHandleProcess> handleProcessList = alarmHandleProcessMapper.selectList(Wrappers.<AlarmHandleProcess>query().lambda()
            .eq(AlarmHandleProcess::getAlarmId, id)
            .eq(AlarmHandleProcess::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmHandleProcess::getHandled, 1L)
//            .eq(AlarmHandleProcess::getHandleState, HandleProcessState.SUBMIT.getCode()).groupBy(AlarmHandleProcess::getDeptName)
            .in(AlarmHandleProcess::getHandleState, Arrays.asList(HandleProcessState.SUBMIT.getCode(),HandleProcessState.END.getCode()))
            .groupBy(AlarmHandleProcess::getDeptName)
            .orderByAsc(AlarmHandleProcess::getProcessOrder)
            .orderByAsc(AlarmHandleProcess::getCreateTime));
        vo.setHandleProcessList(handleProcessList);
        vo.setProcessList(processes(id));
        return vo;
    }

    @Override
    public String handleUserGetInfo(String alarmId, String userId) {
        return null;
    }

    @Override
    public Boolean end(String alarmId) {
        AlarmInfo info = new AlarmInfo();
        info.setId(Long.valueOf(alarmId));
        info.setState(AlarmInfoState.FINISH.getCode());
        alarmHandleProcessMapper.end(Long.valueOf(alarmId));
        return baseMapper.updateById(info)>0?true : false;
    }

    @Override
    public List<AlarmTypeNumVo> getAlarmNums() {
        List<AlarmInfoVo> alarmNums = baseMapper.getAlarmNums();
        //初始化
        List<AlarmTypeNumVo> alarmTypeNumVoList = buildAlarmTypeNumList();
        if (!alarmNums.isEmpty()){
            alarmNums.forEach(a->{
                switch (a.getPointType()){
                    case 1:
                        AlarmTypeNumVo alarmTypeNumVo1 = alarmTypeNumVoList.get(0);
                        alarmTypeNumVo1.setSum(a.getSum());
                        alarmTypeNumVoList.set(0,alarmTypeNumVo1);
                        break;
                    case 2:
                        AlarmTypeNumVo alarmTypeNumVo2 = alarmTypeNumVoList.get(1);
                        alarmTypeNumVo2.setSum(a.getSum());
                        alarmTypeNumVoList.set(1,alarmTypeNumVo2);
                        break;
                    case 3:
                        AlarmTypeNumVo alarmTypeNumVo3 = alarmTypeNumVoList.get(2);
                        alarmTypeNumVo3.setSum(a.getSum());
                        alarmTypeNumVoList.set(2,alarmTypeNumVo3);
                        break;
                    case 4:
                        AlarmTypeNumVo alarmTypeNumVo4 = alarmTypeNumVoList.get(3);
                        alarmTypeNumVo4.setSum(a.getSum());
                        alarmTypeNumVoList.set(3,alarmTypeNumVo4);
                        break;
                }
            });
        }
        return alarmTypeNumVoList;
    }

    private List<AlarmTypeNumVo> buildAlarmTypeNumList(){
        List<AlarmTypeNumVo> alarmTypeNumList = new ArrayList<>(4);
        AlarmTypeNumVo alarmTypeNumVo1 = new AlarmTypeNumVo();
        alarmTypeNumVo1.setPointType("device");
        alarmTypeNumVo1.setSum(0);
        AlarmTypeNumVo alarmTypeNumVo2 = new AlarmTypeNumVo();
        alarmTypeNumVo2.setPointType("problem");
        alarmTypeNumVo2.setSum(0);
        AlarmTypeNumVo alarmTypeNumVo3 = new AlarmTypeNumVo();
        alarmTypeNumVo3.setPointType("patrol");
        alarmTypeNumVo3.setSum(0);
        AlarmTypeNumVo alarmTypeNumVo4 = new AlarmTypeNumVo();
        alarmTypeNumVo4.setPointType("system");
        alarmTypeNumVo4.setSum(0);
        alarmTypeNumList.add(0,alarmTypeNumVo1);
        alarmTypeNumList.add(1,alarmTypeNumVo2);
        alarmTypeNumList.add(2,alarmTypeNumVo3);
        alarmTypeNumList.add(3,alarmTypeNumVo4);
        return alarmTypeNumList;
    }

    private List<Process> processes(Long id) {
        Process oneProcess = new Process();
        List<Process> list = new ArrayList<>();
        List<AlarmHandleProcess> handleProcessList = alarmHandleProcessMapper.selectList(Wrappers.<AlarmHandleProcess>query().lambda()
            .eq(AlarmHandleProcess::getAlarmId, id)
            .eq(AlarmHandleProcess::getDelFlag, DelFlagEnum.OK.getCode())
            .orderByAsc(AlarmHandleProcess::getCreateTime));

        List<AlarmHandleProcess> deptOwners = alarmHandleProcessMapper.selectList(Wrappers.<AlarmHandleProcess>query().lambda()
            .eq(AlarmHandleProcess::getAlarmId, id)
            .eq(AlarmHandleProcess::getDelFlag, DelFlagEnum.OK.getCode())
            .eq(AlarmHandleProcess::getProcessOrder, 1)
            .notIn(AlarmHandleProcess::getHandleState, Arrays.asList(HandleProcessState.REVOKE.getCode()))
            .orderByAsc(AlarmHandleProcess::getUpdateTime));
        List<AlarmHandleProcess> handleUsers = alarmHandleProcessMapper.selectList(Wrappers.<AlarmHandleProcess>query().lambda()
            .eq(AlarmHandleProcess::getAlarmId, id)
            .notIn(AlarmHandleProcess::getHandleState, Arrays.asList(HandleProcessState.REVOKE.getCode()))
            .eq(AlarmHandleProcess::getDelFlag, DelFlagEnum.OK.getCode())
            .notIn(AlarmHandleProcess::getProcessOrder, Arrays.asList(0,1))
            .orderByAsc(AlarmHandleProcess::getUpdateTime));
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if(handleProcessList.size()>0){
            if(handleProcessList.get(0).getPointType() == 2){
                oneProcess.setTitle(AlarmPointTypeEnum.WENTISHANGBAO.getDesc());
            }else {
                oneProcess.setTitle(AlarmPointTypeEnum.DEVICE.getDesc()+"报警");
            }
            oneProcess.setDatetime(dateFormat.format(handleProcessList.get(0).getCreateTime()));
            oneProcess.setDescribe((handleProcessList.get(0).getAlarmContent()));
            list.add(oneProcess);
            if(deptOwners.size()>0){
                if(handleProcessList.get(0).getProcessType() == 2){
                    Process secondProcess = new Process();
                    StringBuilder sb = new StringBuilder();
                    for (AlarmHandleProcess process:deptOwners) {
                        secondProcess.setDatetime(dateFormat.format(process.getCreateTime()));
                        sb.append("指派部门：").append(process.getDeptName()).append("\\n指派人员：").append(sysRoleMapper.selectById(sysRoleMapper.selectRoleListByUserId(process.getUserId()).get(0)).getRoleName()+"("+process.getUserName()+")"+"\\n");
                    }
                    secondProcess.setDescribe(sb.toString());
                    secondProcess.setTitle("指派部门负责人");
                    list.add(secondProcess);
                    for (AlarmHandleProcess process:deptOwners) {
                        Process handleProcess = new Process();
                        handleProcess.setTitle(sysRoleMapper.selectById(sysRoleMapper.selectRoleListByUserId(process.getUserId()).get(0)).getRoleName()+HandleProcessState.getByCode(process.getHandleState()).getDesc());
//                    handleProcess.setTitle(process.getDeptName()+process.getUserName()+HandleProcessState.getByCode(process.getHandleState()).getDesc());
                        handleProcess.setDatetime(dateFormat.format(process.getUpdateTime()));
                        if(process.getSonId()!=null){
                            AlarmHandleProcess handleUser = alarmHandleProcessMapper.selectById(process.getSonId());
                            handleProcess.setDescribe(sysRoleMapper.selectById(sysRoleMapper.selectRoleListByUserId(process.getUserId()).get(0)).getRoleName()+"("+process.getUserName()+")"+HandleProcessState.getByCode(process.getHandleState()).getDesc()+"："+handleUser.getUserName());
                        }else{
                            handleProcess.setDescribe(sysRoleMapper.selectById(sysRoleMapper.selectRoleListByUserId(process.getUserId()).get(0)).getRoleName()+"("+process.getUserName()+")"+HandleProcessState.getByCode(process.getHandleState()).getDesc());
                        }
                        list.add(handleProcess);
                    }
//                oneProcess.setDescribe(handleProcessList.get(0).getUserName()+HandleProcessState.getByCode(handleProcessList.get(0).getHandleState()).getDesc());

                }else {
                    Process secondProcess = new Process();
                    StringBuilder sb = new StringBuilder();
                    for (AlarmHandleProcess process:deptOwners) {
                        secondProcess.setDatetime(dateFormat.format(process.getCreateTime()));
                        sb.append("指派人员：").append(sysRoleMapper.selectById(sysRoleMapper.selectRoleListByUserId(process.getUserId()).get(0)).getRoleName()+"("+process.getUserName()+")"+"\\n");
                    }
                    secondProcess.setDescribe(sb.toString());
                    secondProcess.setTitle("系统自动分派");
                    list.add(secondProcess);
                    for (AlarmHandleProcess process:deptOwners) {
                        Process handleProcess = new Process();
                        handleProcess.setTitle(sysRoleMapper.selectById(sysRoleMapper.selectRoleListByUserId(process.getUserId()).get(0)).getRoleName()+HandleProcessState.getByCode(process.getHandleState()).getDesc());
//                    handleProcess.setTitle(process.getDeptName()+process.getUserName()+HandleProcessState.getByCode(process.getHandleState()).getDesc());
                        handleProcess.setDatetime(dateFormat.format(process.getUpdateTime()));
                        if(process.getSonId()!=null){
                            AlarmHandleProcess handleUser = alarmHandleProcessMapper.selectById(process.getSonId());
                            handleProcess.setDescribe(sysRoleMapper.selectById(sysRoleMapper.selectRoleListByUserId(process.getUserId()).get(0)).getRoleName()+"("+process.getUserName()+")"+HandleProcessState.getByCode(process.getHandleState()).getDesc()+"："+handleUser.getUserName()
                                +"\\n"+"处置结果："+(Objects.isNull(process.getHandleResult())?"暂无":process.getHandleResult()));
                        }else{
                            handleProcess.setDescribe(sysRoleMapper.selectById(sysRoleMapper.selectRoleListByUserId(process.getUserId()).get(0)).getRoleName()+"("+process.getUserName()+")"+HandleProcessState.getByCode(process.getHandleState()).getDesc()
                                +"\\n"+"处置结果："+(Objects.isNull(process.getHandleResult())?"暂无":process.getHandleResult()));
                        }
                        list.add(handleProcess);
                    }
                }
            }

            if(handleUsers.size()>0){
                for (AlarmHandleProcess process:handleUsers) {
                    Process handleProcess = new Process();
//                    handleProcess.setTitle(sysRoleMapper.selectById(sysRoleMapper.selectRoleListByUserId(process.getUserId()).get(0)).getRoleName()+HandleProcessState.getByCode(process.getHandleState()).getDesc());

//                    handleProcess.setTitle(process.getDeptName()+process.getUserName()+HandleProcessState.getByCode(process.getHandleState()).getDesc());
                    handleProcess.setDatetime(dateFormat.format(process.getUpdateTime()));
                    handleProcess.setTitle(process.getAlarmName());
//                    handleProcess.setDescribe(sysRoleMapper.selectById(sysRoleMapper.selectRoleListByUserId(process.getUserId()).get(0)).getRoleName()+"("+process.getUserName()+")"+HandleProcessState.getByCode(process.getHandleState()).getDesc()+"\\n"+(StringUtils.isNotEmpty(process.getHandleResult())?process.getHandleResult():""));
                    handleProcess.setPictureUrl(process.getHandlePic());
                    handleProcess.setDescribe(process.getAlarmContent());
                    list.add(handleProcess);
                }

            }
            AlarmInfo alarm = baseMapper.selectById(id);
            if(alarm.getState()==2L){

                Process handleProcess = new Process();
                handleProcess.setTitle("业务审核人员已处置");

//                    handleProcess.setTitle(process.getDeptName()+process.getUserName()+HandleProcessState.getByCode(process.getHandleState()).getDesc());
                handleProcess.setDatetime(dateFormat.format(alarm.getUpdateTime()));
                handleProcess.setDescribe("误报，业务审核人员已忽略");
//                handleProcess.setPictureUrl(process.getHandlePic());
                list.add(handleProcess);
            }
            if(alarm.getState()==4L){

                Process handleProcess = new Process();
                handleProcess.setTitle("业务审核人员已处置");

//                    handleProcess.setTitle(process.getDeptName()+process.getUserName()+HandleProcessState.getByCode(process.getHandleState()).getDesc());
                handleProcess.setDatetime(dateFormat.format(alarm.getUpdateTime()));
                handleProcess.setDescribe("审核通过，业务审核人员已完结");
//                handleProcess.setPictureUrl(process.getHandlePic());
                list.add(handleProcess);
            }
        }
        return list.stream().sorted(Comparator.comparing(Process::getDatetime)).collect(Collectors.toList());
    }

}
