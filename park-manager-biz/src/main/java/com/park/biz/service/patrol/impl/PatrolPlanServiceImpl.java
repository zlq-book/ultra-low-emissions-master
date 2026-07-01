package com.park.biz.service.patrol.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.patrol.PatrolPlanAddBo;
import com.park.biz.domain.bo.patrol.PatrolPlanBo;
import com.park.biz.domain.bo.patrol.PatrolPointBo;
import com.park.biz.domain.entity.patrol.*;
import com.park.biz.domain.vo.patrol.PatrolPlanVo;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.*;
import com.park.biz.service.patrol.IPatrolPlanService;
import com.park.common.config.MessagesConfig;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.dto.DateDTO;
import com.park.common.core.domain.entity.SysDept;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.domain.model.LoginUser;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.SysRoleEnum;
import com.park.common.enums.patrol.*;
import com.park.common.exception.ServiceException;
import com.park.common.utils.*;
import com.park.framework.web.service.PermissionService;
import com.park.system.domain.bo.SysMessagesBo;
import com.park.system.mapper.SysDeptMapper;
import com.park.system.mapper.SysUserMapper;
import com.park.system.service.ISysMessagesService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 巡检计划管理Service业务层处理
 *
 * @author yz
 * @date 2022-01-15
 */
@Service
@RequiredArgsConstructor
public class PatrolPlanServiceImpl extends ServicePlusImpl<PatrolPlanMapper, PatrolPlan, PatrolPlanVo>
    implements IPatrolPlanService {

    private final UserManager userManager;

    private final PatrolPlanPointMapper patrolPlanPointMapper;
    private final PatrolTaskMapper patrolTaskMapper;
    private final PatrolTaskPointMapper patrolTaskPointMapper;
    private final PatrolCompanyMapper patrolCompanyMapper;
    private final SysDeptMapper sysDeptMapper;
    private final SysUserMapper sysUserMapper;
    private final ISysMessagesService sysMessagesService;
    @Autowired
    private SendMessagesHuaWeiUtils sendMessagesHuaWeiUtils;
    @Autowired
    private MessagesConfig messagesConfig;
    private final PermissionService permissionService;

    @Override
    public PatrolPlanVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<PatrolPlanVo> queryPageList(PatrolPlanBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PatrolPlan> lqw = buildQueryWrapper(bo);
        Page<PatrolPlanVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(r -> {
            SysUser sysUser = sysUserMapper.selectUserByUserName(r.getCreateBy());
            if (sysUser == null) {
                return;
            }
            r.setCreateUserName(sysUser.getNickName());
            if (sysUser.getDeptId() == null) {
                return;
            }
            SysDept sysDept = sysDeptMapper.selectById(sysUser.getDeptId());
            if (sysDept == null) {
                return;
            }
            r.setCreateUserDept(sysDept.getDeptName());
        });
        return TableDataInfo.build(result);
    }

    @Override
    public TableDataInfo<PatrolPlanVo> mobileQueryPageList(PatrolPlanBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PatrolPlan> lqw = buildMobileQueryWrapper(bo);
        Page<PatrolPlanVo> result = pageVo(pageQuery.build(), lqw);
        result.getRecords().forEach(r -> {
            SysUser sysUser = sysUserMapper.selectUserByUserName(r.getCreateBy());
            if (sysUser == null) {
                return;
            }
            r.setCreateUserName(sysUser.getNickName());
            if (sysUser.getDeptId() == null) {
                return;
            }
            SysDept sysDept = sysDeptMapper.selectById(sysUser.getDeptId());
            if (sysDept == null) {
                return;
            }
            r.setCreateUserDept(sysDept.getDeptName());
        });
        return TableDataInfo.build(result);
    }

    @Override
    public List<PatrolPlanVo> queryList(PatrolPlanBo bo) {
        LambdaQueryWrapper<PatrolPlan> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }


    private LambdaQueryWrapper<PatrolPlan> buildMobileQueryWrapper(PatrolPlanBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PatrolPlan> lqw = Wrappers.lambdaQuery();
        //巡检公司筛选
        Long loginUserPatrolCompanyId = userManager.getLoginUserPatrolCompanyId();
        if(StringUtils.isNotEmpty(loginUserPatrolCompanyId)){
            lqw.eq(loginUserPatrolCompanyId != null, PatrolPlan::getCompanyId, loginUserPatrolCompanyId);
        }else {
            lqw.eq( PatrolPlan::getCompanyId, -1l);
        }
        //获取当前用户信息
        LoginUser loginUser = SecurityUtils.getLoginUser();
        if(permissionService.hasRole(SysRoleEnum.PATROL_MANAGER.getCode())
            || permissionService.hasRole(SysRoleEnum.COMPANY_MANAGER.getCode())){
            lqw.eq(loginUser.getUserId() != null, PatrolPlan::getPrincipalId, loginUser.getUserId());
        }else if (permissionService.hasRole(SysRoleEnum.PATROL_STAFF.getCode())
            || permissionService.hasRole(SysRoleEnum.COMPANY_STAFF.getCode())){
            lqw.like(loginUser.getUserId() != null, PatrolPlan::getExecutorIds, loginUser.getUserId());
        }
        lqw.in(bo.getIdList() != null, PatrolPlan::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(PatrolPlan::getPlanNo, bo.getSearchValue())
                .or().like(PatrolPlan::getPlanName, bo.getSearchValue())
                .or().like(PatrolPlan::getPrincipalName, bo.getSearchValue())
                .or().like(PatrolPlan::getExecutorNames, bo.getSearchValue())
            );
        }
        lqw.like(StringUtils.isNotBlank(bo.getPlanName()), PatrolPlan::getPlanName, bo.getPlanName());
        lqw.eq(StringUtils.isNotBlank(bo.getPlanNo()), PatrolPlan::getPlanNo, bo.getPlanNo());
        lqw.eq(bo.getPatrolType() != null, PatrolPlan::getPatrolType, bo.getPatrolType());
        lqw.eq(bo.getPatrolRate() != null, PatrolPlan::getPatrolRate, bo.getPatrolRate());
        lqw.eq(bo.getStartDate() != null, PatrolPlan::getStartDate, bo.getStartDate());
        lqw.eq(bo.getEndDate() != null, PatrolPlan::getEndDate, bo.getEndDate());
        lqw.eq(bo.getCompanyId() != null, PatrolPlan::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), PatrolPlan::getCompanyName, bo.getCompanyName());
        lqw.eq(bo.getPrincipalId() != null, PatrolPlan::getPrincipalId, bo.getPrincipalId());
        lqw.like(StringUtils.isNotBlank(bo.getPrincipalName()), PatrolPlan::getPrincipalName, bo.getPrincipalName());
        lqw.eq(StringUtils.isNotBlank(bo.getExecutorIds()), PatrolPlan::getExecutorIds, bo.getExecutorIds());
        lqw.eq(StringUtils.isNotBlank(bo.getExecutorNames()), PatrolPlan::getExecutorNames, bo.getExecutorNames());
        lqw.ge(bo.getSearchStartTime() != null, PatrolPlan::getStartDate, bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime() != null, PatrolPlan::getEndDate, bo.getSearchEndTime());
        lqw.orderByDesc(PatrolPlan::getId);
        return lqw;
    }

    private LambdaQueryWrapper<PatrolPlan> buildQueryWrapper(PatrolPlanBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PatrolPlan> lqw = Wrappers.lambdaQuery();
        //巡检公司筛选
        Long loginUserPatrolCompanyId = userManager.getLoginUserPatrolCompanyId();
        lqw.eq(loginUserPatrolCompanyId != null, PatrolPlan::getCompanyId, loginUserPatrolCompanyId);
        lqw.in(bo.getIdList() != null, PatrolPlan::getId, bo.getIdList());
        if (StringUtils.isNotBlank(bo.getSearchValue())) {
            lqw.and(wrapper -> wrapper.like(PatrolPlan::getPlanNo, bo.getSearchValue())
                .or().like(PatrolPlan::getPlanName, bo.getSearchValue())
                .or().like(PatrolPlan::getPrincipalName, bo.getSearchValue())
                .or().like(PatrolPlan::getExecutorNames, bo.getSearchValue())
            );
        }
        lqw.like(StringUtils.isNotBlank(bo.getPlanName()), PatrolPlan::getPlanName, bo.getPlanName());
        lqw.eq(StringUtils.isNotBlank(bo.getPlanNo()), PatrolPlan::getPlanNo, bo.getPlanNo());
        lqw.eq(bo.getPatrolType() != null, PatrolPlan::getPatrolType, bo.getPatrolType());
        lqw.eq(bo.getPatrolRate() != null, PatrolPlan::getPatrolRate, bo.getPatrolRate());
        lqw.eq(bo.getStartDate() != null, PatrolPlan::getStartDate, bo.getStartDate());
        lqw.eq(bo.getEndDate() != null, PatrolPlan::getEndDate, bo.getEndDate());
        lqw.eq(bo.getCompanyId() != null, PatrolPlan::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), PatrolPlan::getCompanyName, bo.getCompanyName());
        lqw.eq(bo.getPrincipalId() != null, PatrolPlan::getPrincipalId, bo.getPrincipalId());
        lqw.like(StringUtils.isNotBlank(bo.getPrincipalName()), PatrolPlan::getPrincipalName, bo.getPrincipalName());
        lqw.eq(StringUtils.isNotBlank(bo.getExecutorIds()), PatrolPlan::getExecutorIds, bo.getExecutorIds());
        lqw.eq(StringUtils.isNotBlank(bo.getExecutorNames()), PatrolPlan::getExecutorNames, bo.getExecutorNames());
        lqw.ge(bo.getSearchStartTime() != null, PatrolPlan::getStartDate, bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime() != null, PatrolPlan::getEndDate, bo.getSearchEndTime());
        lqw.orderByDesc(PatrolPlan::getId);
        return lqw;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(PatrolPlanAddBo bo) {
        //获取巡检公司
        PatrolCompany patrolCompany = patrolCompanyMapper.selectById(bo.getCompanyId());
        if (patrolCompany == null) {
            throw new ServiceException("无此巡检公司");
        }
        bo.setCompanyName(patrolCompany.getCompanyName());

        //校验参数
        if (PatrolRateEnum.WEEK.getCode().equals(bo.getPatrolRate())) {
            //判断是否周日至周六
            if (DateUtil.dayOfWeek(bo.getStartDate()) != 1 ||
                DateUtil.dayOfWeek(bo.getEndDate()) != 7) {
                throw new ServiceException("只能选择自然周");
            }
        } else if (PatrolRateEnum.MONTH.getCode().equals(bo.getPatrolRate())) {
            //判断是否月初至月末
            if (!DateUtils.isBeginOfMonth(bo.getStartDate()) ||
                !DateUtils.isEndOfMonth(bo.getEndDate())) {
                throw new ServiceException("只能选择自然月");
            }
        }

        //新增计划
        PatrolPlan addPatrolPlan = BeanUtil.toBean(bo, PatrolPlan.class);
        addPatrolPlan.setPlanNo(BizNoUtil.getPatrolPlanNo(baseMapper.selectLastNo()));
        save(addPatrolPlan);

        //新增任务
        List<PatrolTask> patrolTaskList = new ArrayList<>();
        String patrolRate = null;
        if (PatrolRateEnum.DAY.getCode().equals(addPatrolPlan.getPatrolRate())) {
            patrolRate = PatrolRateEnum.DAY.getDesc();
            List<String> dayList = DateUtils.getDayList(addPatrolPlan.getStartDate(), addPatrolPlan.getEndDate());
            for (int i = 1; i <= dayList.size(); i++) {
                String day = dayList.get(i - 1);
                PatrolTask patrolTask = addPatrolTask(addPatrolPlan, DateUtils.parseDate(day),
                    DateUtils.parseDate(day), i);
                patrolTaskList.add(patrolTask);
            }
        } else if (PatrolRateEnum.WEEK.getCode().equals(addPatrolPlan.getPatrolRate())) {
            patrolRate = PatrolRateEnum.WEEK.getDesc();
            List<DateDTO> weekList = DateUtils.getWeekList(addPatrolPlan.getStartDate(), addPatrolPlan.getEndDate());
            for (int i = 1; i <= weekList.size(); i++) {
                DateDTO week = weekList.get(i - 1);
                PatrolTask patrolTask = addPatrolTask(addPatrolPlan, DateUtils.parseDate(week.getStartDate()),
                    DateUtils.parseDate(week.getEndDate()), i);
                patrolTaskList.add(patrolTask);
            }
        } else if (PatrolRateEnum.MONTH.getCode().equals(addPatrolPlan.getPatrolRate())) {
            patrolRate = PatrolRateEnum.MONTH.getDesc();
            List<String> monthList = DateUtils.getMonthList(addPatrolPlan.getStartDate(), addPatrolPlan.getEndDate());
            for (int i = 1; i <= monthList.size(); i++) {
                String month = monthList.get(i - 1);
                Date startDate = DateUtil.beginOfMonth(DateUtils.parseDate(month)).toJdkDate();
                Date endDate = DateUtil.endOfMonth(DateUtils.parseDate(month)).toJdkDate();
                PatrolTask patrolTask = addPatrolTask(addPatrolPlan, startDate, endDate, i);
                patrolTaskList.add(patrolTask);
            }
        } else if (PatrolRateEnum.COUNT.getCode().equals(addPatrolPlan.getPatrolRate())) {
            patrolRate = PatrolRateEnum.COUNT.getDesc();
            Date startDate = addPatrolPlan.getStartDate();
            Date endDate = addPatrolPlan.getEndDate();
            PatrolTask patrolTask = addPatrolTask(addPatrolPlan, startDate, endDate, 1);
            patrolTaskList.add(patrolTask);
        }

        //新增计划点位
        bo.getPointList().forEach(patrolPointBo -> {
            PatrolPlanPoint addPatrolPlanPoint = new PatrolPlanPoint();
            addPatrolPlanPoint.setCompanyId(addPatrolPlan.getCompanyId());
            addPatrolPlanPoint.setCompanyName(addPatrolPlan.getCompanyName());
            addPatrolPlanPoint.setPlanId(addPatrolPlan.getId());
            addPatrolPlanPoint.setPlanName(addPatrolPlan.getPlanName());
            addPatrolPlanPoint.setPlanNo(addPatrolPlan.getPlanNo());
            addPatrolPlanPoint.setPointId(patrolPointBo.getPointId());
            addPatrolPlanPoint.setPointType(patrolPointBo.getPointType());
            addPatrolPlanPoint.setPointNo(patrolPointBo.getPointNo());
            addPatrolPlanPoint.setPointName(patrolPointBo.getPointName());
            addPatrolPlanPoint.setPointLocation(patrolPointBo.getPointLocation());
            addPatrolPlanPoint.setPointLongitude(patrolPointBo.getPointLongitude());
            addPatrolPlanPoint.setPointLatitude(patrolPointBo.getPointLatitude());
            addPatrolPlanPoint.setPointLongitudeEnd(patrolPointBo.getPointLongitudeEnd());
            addPatrolPlanPoint.setPointLatitudeEnd(patrolPointBo.getPointLatitudeEnd());
            patrolPlanPointMapper.insert(addPatrolPlanPoint);

            //新增任务点位
            patrolTaskList.forEach(patrolTask -> {
                addPatrolTaskPoint(patrolTask, patrolPointBo);
            });
        });
        //发送短信
        List<String> list = sysUserMapper.selectList(Wrappers.<SysUser>query().lambda()
                .eq(SysUser::getDelFlag, DelFlagEnum.OK.getCode())
                .in(SysUser::getUserId, bo.getExecutorIds().split(","))
                .select(SysUser::getPhonenumber))
            .stream().map(SysUser::getPhonenumber).collect(Collectors.toList());

        String patrolType = null;
        if(PatrolTypeEnum.EP_FACILITY.getCode().equals(addPatrolPlan.getPatrolType())){
            patrolType = PatrolTypeEnum.EP_FACILITY.getDesc();
        }else if(PatrolTypeEnum.DRAIN_FACILITY.getCode().equals(addPatrolPlan.getPatrolType())){
            patrolType = PatrolTypeEnum.DRAIN_FACILITY.getDesc();
        }else if(PatrolTypeEnum.MONITOR_DEVICE.getCode().equals(addPatrolPlan.getPatrolType())){
            patrolType = PatrolTypeEnum.MONITOR_DEVICE.getDesc();
        }
        String templateParas = "";
        String receiver = StringUtils.join(list, ",");
        templateParas = "[" +"\""+ patrolType +"\""+ ","+"\"" + patrolRate + "\""+","+"\"" + DateUtils.dateTime(addPatrolPlan.getStartDate()) +"\""+ ","+"\"" + DateUtils.dateTime(addPatrolPlan.getEndDate()) + "\""+"]";
        boolean b = sendMessagesHuaWeiUtils.sendMessage(receiver, messagesConfig.getPatrolPlanInformUser(), templateParas, "");
        if(!b){
            return;
        }
        for(String num : list){
            SysMessagesBo messagesBo = new SysMessagesBo();
            messagesBo.setBusinessKey(null);
            messagesBo.setBusinessType(1L);
            messagesBo.setTel(num);
            messagesBo.setContent("【埭溪镇人民政府】您有" + patrolType + patrolRate + "计划，计划时间"+DateUtils.dateTime(addPatrolPlan.getStartDate())+"-"+DateUtils.dateTime(addPatrolPlan.getEndDate())+",请按期完成巡检任务");
            sysMessagesService.insertByBo(messagesBo);
        }
    }

    /**
     * 新增巡检任务
     *
     * @return
     */
    private PatrolTask addPatrolTask(PatrolPlan patrolPlan, Date startDate, Date endDate, Integer sort) {
        PatrolTask addPatrolTask = new PatrolTask();
        addPatrolTask.setPlanId(patrolPlan.getId());
        addPatrolTask.setPlanName(patrolPlan.getPlanName());
        addPatrolTask.setPlanNo(patrolPlan.getPlanNo());
        addPatrolTask.setTaskName(patrolPlan.getPlanName() + (sort != null ? sort : ""));
        addPatrolTask.setTaskNo(BizNoUtil.getPatrolTaskNo());
        addPatrolTask.setStartDate(DateUtil.beginOfSecond(startDate));
        addPatrolTask.setEndDate(DateUtils.getEndTimeOfDay(endDate, true));
        addPatrolTask.setTaskType(patrolPlan.getPlanType());
        addPatrolTask.setCompanyId(patrolPlan.getCompanyId());
        addPatrolTask.setCompanyName(patrolPlan.getCompanyName());
        addPatrolTask.setPrincipalId(patrolPlan.getPrincipalId());
        addPatrolTask.setPrincipalName(patrolPlan.getPrincipalName());
        addPatrolTask.setExecutorIds(patrolPlan.getExecutorIds());
        addPatrolTask.setExecutorNames(patrolPlan.getExecutorNames());
        addPatrolTask.setTaskCondition(PatrolTaskConditionEnum.NORMAL.getCode());
        addPatrolTask.setTaskStatus(PatrolTaskStatusEnum.NORMAL.getCode());
        addPatrolTask.setPatrolStatus(PatrolStatusEnum.NOT_PATROL.getCode());
        addPatrolTask.setVerifyStatus(PatrolVerifyStatusEnum.NORMAL.getCode());
        patrolTaskMapper.insert(addPatrolTask);
        return addPatrolTask;
    }

    /**
     * 新增巡检任务点位
     *
     * @return
     */
    private PatrolTaskPoint addPatrolTaskPoint(PatrolTask patrolTask, PatrolPointBo patrolPointBo) {
        PatrolTaskPoint addModel = new PatrolTaskPoint();
        addModel.setPlanId(patrolTask.getPlanId());
        addModel.setPlanName(patrolTask.getPlanName());
        addModel.setPlanNo(patrolTask.getPlanNo());
        addModel.setTaskId(patrolTask.getId());
        addModel.setTaskName(patrolTask.getTaskName());
        addModel.setTaskNo(patrolTask.getTaskNo());
        addModel.setPointId(patrolPointBo.getPointId());
        addModel.setPointType(patrolPointBo.getPointType());
        addModel.setPointNo(patrolPointBo.getPointNo());
        addModel.setPointName(patrolPointBo.getPointName());
        addModel.setPointLocation(patrolPointBo.getPointLocation());
        addModel.setPointLongitude(patrolPointBo.getPointLongitude());
        addModel.setPointLatitude(patrolPointBo.getPointLatitude());
        addModel.setPointLongitudeEnd(patrolPointBo.getPointLongitudeEnd());
        addModel.setPointLatitudeEnd(patrolPointBo.getPointLatitudeEnd());
        addModel.setStartDate(patrolTask.getStartDate());
        addModel.setEndDate(patrolTask.getEndDate());
        addModel.setTaskType(patrolTask.getTaskType());
        addModel.setCompanyId(patrolTask.getCompanyId());
        addModel.setCompanyName(patrolTask.getCompanyName());
        addModel.setPrincipalId(patrolTask.getPrincipalId());
        addModel.setPrincipalName(patrolTask.getPrincipalName());
        addModel.setExecutorIds(patrolTask.getExecutorIds());
        addModel.setExecutorNames(patrolTask.getExecutorNames());
        addModel.setPatrolTaskPointStatus(PatrolTaskPointStatusEnum.NOT_PATROL.getCode());
        patrolTaskPointMapper.insert(addModel);
        return addModel;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void pause(Long id) {
        PatrolPlan patrolPlan = baseMapper.selectById(id);
        if (patrolPlan == null) {
            return;
        }

        //变更巡检计划
        PatrolPlan editPatrolPlan = new PatrolPlan();
        editPatrolPlan.setId(id);
        editPatrolPlan.setPlanStatus(PatrolPlanStatusEnum.PAUSE.getCode());
        baseMapper.updateById(editPatrolPlan);

        //变更巡检任务
        List<PatrolTask> taskList = patrolTaskMapper.selectList(
            Wrappers.<PatrolTask>query().lambda()
                .eq(PatrolTask::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(PatrolTask::getPlanId, patrolPlan.getId())
        );
        taskList.forEach(patrolTask -> {
            PatrolTask editPatrolTask = new PatrolTask();
            editPatrolTask.setId(patrolTask.getId());
            editPatrolTask.setTaskStatus(PatrolTaskStatusEnum.PAUSE.getCode());
            if (PatrolStatusEnum.NOT_PATROL.getCode().equals(patrolTask.getPatrolStatus())
                || PatrolStatusEnum.IN_PATROL.getCode().equals(patrolTask.getPatrolStatus())) {
                editPatrolTask.setPatrolStatus(PatrolStatusEnum.PAUSE.getCode());
            }
            patrolTaskMapper.updateById(editPatrolTask);

            //更新巡检任务点位状态
            PatrolTaskPoint editPatrolTaskPoint = new PatrolTaskPoint();
            editPatrolTaskPoint.setPatrolTaskPointStatus(PatrolTaskPointStatusEnum.PAUSE.getCode());
            patrolTaskPointMapper.update(editPatrolTaskPoint,
                Wrappers.<PatrolTaskPoint>query().lambda()
                    .eq(PatrolTaskPoint::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(PatrolTaskPoint::getTaskId, patrolTask.getId())
                    .in(PatrolTaskPoint::getPatrolTaskPointStatus,
                        Arrays.asList(PatrolTaskPointStatusEnum.NOT_PATROL.getCode(),
                            PatrolTaskPointStatusEnum.IN_PATROL.getCode()))
            );
        });
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void recover(Long id) {
        PatrolPlan patrolPlan = baseMapper.selectById(id);
        if (patrolPlan == null) {
            return;
        }

        //变更巡检计划
        PatrolPlan editPatrolPlan = new PatrolPlan();
        editPatrolPlan.setId(id);
        editPatrolPlan.setPlanStatus(PatrolPlanStatusEnum.NORMAL.getCode());
        baseMapper.updateById(editPatrolPlan);

        //变更巡检任务
        List<PatrolTask> taskList = patrolTaskMapper.selectList(
            Wrappers.<PatrolTask>query().lambda()
                .eq(PatrolTask::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(PatrolTask::getPlanId, patrolPlan.getId())
        );
        Date nowDay = DateUtil.parseDate(DateUtil.today());
        taskList.forEach(patrolTask -> {
            boolean isExpired = false;
            if (nowDay.after(patrolTask.getEndDate())) {
                isExpired = true;
            }

            PatrolTask editPatrolTask = new PatrolTask();
            editPatrolTask.setId(patrolTask.getId());
            editPatrolTask.setTaskStatus(PatrolTaskStatusEnum.NORMAL.getCode());
            if (PatrolStatusEnum.PAUSE.getCode().equals(patrolTask.getPatrolStatus())) {
                if (isExpired) {
                    editPatrolTask.setPatrolStatus(PatrolStatusEnum.EXPIRED.getCode());
                } else {
                    editPatrolTask.setPatrolStatus(PatrolStatusEnum.NOT_PATROL.getCode());
                }
            }
            patrolTaskMapper.updateById(editPatrolTask);

            //更新巡检任务点位状态
            PatrolTaskPoint editPatrolTaskPoint = new PatrolTaskPoint();
            editPatrolTaskPoint.setPatrolTaskPointStatus(isExpired ?
                PatrolTaskPointStatusEnum.EXPIRED.getCode() :
                PatrolTaskPointStatusEnum.NOT_PATROL.getCode());
            patrolTaskPointMapper.update(editPatrolTaskPoint,
                Wrappers.<PatrolTaskPoint>query().lambda()
                    .eq(PatrolTaskPoint::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(PatrolTaskPoint::getTaskId, patrolTask.getId())
                    .eq(PatrolTaskPoint::getPatrolTaskPointStatus,
                        PatrolTaskPointStatusEnum.PAUSE.getCode())
            );
        });
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
        }
        ids.forEach(id -> {
            // 判断是否存在巡检中的任务
            List<PatrolTask> patrolTaskList = patrolTaskMapper.selectList(
                Wrappers.<PatrolTask>query().lambda()
                    .eq(PatrolTask::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(PatrolTask::getPlanId, id)
                    .eq(PatrolTask::getPatrolStatus, PatrolStatusEnum.IN_PATROL.getCode())
            );
            if (CollectionUtil.isNotEmpty(patrolTaskList)) {
                throw new ServiceException("存在巡检中的任务");
            }

            patrolPlanPointMapper.delete(
                Wrappers.<PatrolPlanPoint>query().lambda()
                    .eq(PatrolPlanPoint::getPlanId, id)
            );
            // 删除巡检任务
            patrolTaskMapper.delete(
                Wrappers.<PatrolTask>query().lambda()
                    .eq(PatrolTask::getPlanId, id)
            );
            patrolTaskPointMapper.delete(
                Wrappers.<PatrolTaskPoint>query().lambda()
                    .eq(PatrolTaskPoint::getPlanId, id)
            );
        });
        return removeByIds(ids);
    }
}
