package com.park.activiti.service.impl;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import com.park.activiti.domain.FlAlarmInfo;
import com.park.activiti.domain.FlReportUserHandle;
import com.park.activiti.uitil.HandleStateUtil;
import io.swagger.models.auth.In;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.activiti.domain.FlAlarmUserHandle;
import com.park.activiti.domain.bo.FlAlarmUserHandleBo;
import com.park.activiti.domain.vo.FlAlarmUserHandleVo;
import com.park.activiti.mapper.FlAlarmInfoMapper;
import com.park.activiti.mapper.FlAlarmUserHandleMapper;
import com.park.activiti.service.IFlAlarmUserHandleService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.FlAlarmDeviceTypeEnum;
import com.park.common.enums.eventCenter.HandleState;
import com.park.common.utils.SecurityUtils;
import com.park.common.utils.StringUtils;
import com.park.system.mapper.SysUserMapper;

import cn.hutool.core.bean.BeanUtil;

/**
 * 告警信息用户处理数据Service业务层处理
 *
 * @author wenweijing
 * @date 2022-01-18
 */
@Service
public class FlAlarmUserHandleServiceImpl extends ServicePlusImpl<FlAlarmUserHandleMapper, FlAlarmUserHandle, FlAlarmUserHandleVo> implements IFlAlarmUserHandleService {


    @Autowired
    private FlAlarmInfoMapper  flAlarmInfoMapper;

    @Override
    public FlAlarmUserHandleVo queryById(Long id){
        return getVoById(id);
    }

    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    public TableDataInfo<FlAlarmUserHandleVo> queryPageList(FlAlarmUserHandleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<FlAlarmUserHandle> lqw = buildQueryWrapper(bo);
        buildQueryData(bo,lqw);
        Page<FlAlarmUserHandleVo> result = pageVo(pageQuery.build(), lqw);
        supplementaryData(result.getRecords(),true);

        return TableDataInfo.build(result);
    }

    @Override
    public List<FlAlarmUserHandleVo> queryList(FlAlarmUserHandleBo bo) {
        LambdaQueryWrapper<FlAlarmUserHandle> lqw = buildQueryWrapper(bo);
        if(bo.getIdList()!=null && bo.getIdList().size()>0){
            lqw.in(FlAlarmUserHandle::getId, bo.getIdList());
        }
        buildQueryData(bo,lqw);
        List<FlAlarmUserHandleVo> flAlarmUserHandleVos = listVo(lqw);
        for (FlAlarmUserHandleVo alarmUserHandleVo:flAlarmUserHandleVos) {
        }
        supplementaryData(flAlarmUserHandleVos,false);

        return flAlarmUserHandleVos;
    }


    /**
     * 构建查询数据
     * @param bo
     * @param lqw
     */
    public void buildQueryData(FlAlarmUserHandleBo bo,LambdaQueryWrapper<FlAlarmUserHandle> lqw){
        lqw.eq(FlAlarmUserHandle::getUserId, SecurityUtils.getUserId())
            .eq(FlAlarmUserHandle::getDelFlag, DelFlagEnum.OK.getCode());
        String searchValue = bo.getSearchValue();
        //搜索设备名称，设备位置，处置人员，处置结果
        if(StringUtils.isNotBlank(searchValue)){
            String finalSearchValue = searchValue;

            List<Long> userIds = null;
            List<SysUser> sysUsers = sysUserMapper.selectList(Wrappers.<SysUser>query().lambda().like(SysUser::getNickName, finalSearchValue));
            if(!sysUsers.isEmpty()){
                userIds=sysUsers.stream().map(SysUser::getUserId).collect(Collectors.toList());
            }

            List<Long> finalUserIds = userIds;
            lqw.and(queryWrapper->
                queryWrapper.like(FlAlarmUserHandle::getDeviceName, finalSearchValue).
                    or().like(FlAlarmUserHandle::getDevicePlace, finalSearchValue).
                    or().like(FlAlarmUserHandle::getSerialNumber, finalSearchValue).
                    or().in(finalUserIds !=null && !finalUserIds.isEmpty(),FlAlarmUserHandle::getHandleId, finalUserIds).
                    or().like(FlAlarmUserHandle::getHandleResult,finalSearchValue)
            );

        }

        lqw.in(bo.getHandleStates()!=null && bo.getHandleStates().size()>0,FlAlarmUserHandle::getHandleState,bo.getHandleStates() );
        lqw.ge(bo.getSearchStartTime()!=null,FlAlarmUserHandle::getReportTime,bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime()!=null,FlAlarmUserHandle::getReportTime,bo.getSearchEndTime());
        lqw.orderByDesc(FlAlarmUserHandle::getCreateTime);
    }

    /**
     * 补充列表数据
     * @param list
     */
    public void supplementaryData(List<FlAlarmUserHandleVo> list,boolean isSelectAlarmSize){
        for (FlAlarmUserHandleVo record : list) {
            record.setHandleStateStr(HandleStateUtil.converState(record.getHandleState()));
            if(record.getHandleId()!=null){
                SysUser sysUser = sysUserMapper.selectById(record.getHandleId());
                record.setHandleName(sysUser==null?"用户已被删除":sysUser.getNickName());
            }

            FlAlarmInfo flAlarmInfo = flAlarmInfoMapper.selectById(record.getAlarmId());
            if(isSelectAlarmSize){
                record.setAlarmSize(flAlarmInfo.getAlarmSize());
            }
            record.setDeviceTypeStr(flAlarmInfo.getPointMark());
            String alarmData = record.getAlarmData();
            record.setDeviceTypeStr(FlAlarmDeviceTypeEnum.getByCode(flAlarmInfo.getDeviceType().intValue()).getDesc());
            record.setAlarmFactor(flAlarmInfo.getPointMark());

            if(StringUtils.isNotBlank(alarmData)){
                BigDecimal bigDecimal = new BigDecimal(alarmData);
                record.setAlarmData(bigDecimal.setScale(2, BigDecimal.ROUND_DOWN).toString());
            }else{
                record.setAlarmData("--");
            }

            if(StringUtils.isNotBlank(flAlarmInfo.getUnit()) && !flAlarmInfo.getUnit().equals("ph")){
                if(!record.getAlarmData().equals("--")){
                    record.setAlarmData(record.getAlarmData()+flAlarmInfo.getUnit());
                }
            }

            record.setAlarmName(flAlarmInfo.getAlarmName());
            record.setEndReportTime(flAlarmInfo.getLastReportTime());
            record.setPointLongitude(flAlarmInfo.getPointLongitude());
            record.setPointLatitude(flAlarmInfo.getPointLatitude());
            record.setPointLongitudeEnd(flAlarmInfo.getPointLongitudeEnd());
            record.setPointLatitudeEnd(flAlarmInfo.getPointLatitudeEnd());
            record.setDeviceId(flAlarmInfo.getDeviceId());

        }
    }

    private LambdaQueryWrapper<FlAlarmUserHandle> buildQueryWrapper(FlAlarmUserHandleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<FlAlarmUserHandle> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, FlAlarmUserHandle::getUserId, bo.getUserId());
        lqw.eq(bo.getAlarmId() != null, FlAlarmUserHandle::getAlarmId, bo.getAlarmId());
        lqw.like(StringUtils.isNotBlank(bo.getDeviceName()), FlAlarmUserHandle::getDeviceName, bo.getDeviceName());
        lqw.eq(StringUtils.isNotBlank(bo.getSerialNumber()), FlAlarmUserHandle::getSerialNumber, bo.getSerialNumber());
        lqw.eq(bo.getDeviceType() != null, FlAlarmUserHandle::getDeviceType, bo.getDeviceType());
        lqw.eq(StringUtils.isNotBlank(bo.getDevicePlace()), FlAlarmUserHandle::getDevicePlace, bo.getDevicePlace());
        lqw.eq(StringUtils.isNotBlank(bo.getAlarmData()), FlAlarmUserHandle::getAlarmData, bo.getAlarmData());
        lqw.eq(bo.getReportTime() != null, FlAlarmUserHandle::getReportTime, bo.getReportTime());
        lqw.eq(bo.getHandleState() != null, FlAlarmUserHandle::getHandleState, bo.getHandleState());
        lqw.eq(StringUtils.isNotBlank(bo.getHandleResult()), FlAlarmUserHandle::getHandleResult, bo.getHandleResult());
        lqw.eq(StringUtils.isNotBlank(bo.getHandlePic()), FlAlarmUserHandle::getHandlePic, bo.getHandlePic());
        lqw.eq(bo.getHandleTime() != null, FlAlarmUserHandle::getHandleTime, bo.getHandleTime());
        lqw.eq(bo.getHandleId() != null, FlAlarmUserHandle::getHandleId, bo.getHandleId());
        lqw.eq(StringUtils.isNotBlank(bo.getFlowId()), FlAlarmUserHandle::getFlowId, bo.getFlowId());
        lqw.eq(bo.getHandled() != null, FlAlarmUserHandle::getHandled, bo.getHandled());
        lqw.eq(StringUtils.isNotBlank(bo.getFlowInstanceId()), FlAlarmUserHandle::getFlowInstanceId, bo.getFlowInstanceId());
        lqw.eq(bo.getSubDeptId() != null, FlAlarmUserHandle::getSubDeptId, bo.getSubDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTaskId()), FlAlarmUserHandle::getTaskId, bo.getTaskId());
        lqw.eq(StringUtils.isNotBlank(bo.getUserTaskId()), FlAlarmUserHandle::getUserTaskId, bo.getUserTaskId());
        lqw.eq(bo.getIsProcessTask() != null, FlAlarmUserHandle::getIsProcessTask, bo.getIsProcessTask());
        lqw.eq(bo.getDeadline() != null, FlAlarmUserHandle::getDeadline, bo.getDeadline());
        return lqw;
    }

    @Override
    public Boolean insertByBo(FlAlarmUserHandleBo bo) {
        FlAlarmUserHandle add = BeanUtil.toBean(bo, FlAlarmUserHandle.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(FlAlarmUserHandleBo bo) {
        FlAlarmUserHandle update = BeanUtil.toBean(bo, FlAlarmUserHandle.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(FlAlarmUserHandle entity){
        // 做一些数据校验,如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }
}
