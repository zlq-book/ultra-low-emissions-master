package com.park.activiti.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.activiti.domain.FlReportInfo;
import com.park.activiti.domain.FlReportUserHandle;
import com.park.activiti.domain.bo.FlReportUserHandleBo;
import com.park.activiti.domain.vo.FlReportUserHandleVo;
import com.park.activiti.mapper.FlReportInfoMapper;
import com.park.activiti.mapper.FlReportUserHandleMapper;
import com.park.activiti.service.IFlReportUserHandleService;
import com.park.activiti.uitil.HandleStateUtil;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.eventCenter.ProblemType;
import com.park.common.utils.SecurityUtils;
import com.park.common.utils.StringUtils;
import com.park.system.mapper.SysUserMapper;

import cn.hutool.core.bean.BeanUtil;

/**
 * 问题上报用户处理数据Service业务层处理
 *
 * @author wneweijing
 * @date 2022-01-18
 */
@Service
public class FlReportUserHandleServiceImpl
    extends ServicePlusImpl<FlReportUserHandleMapper, FlReportUserHandle, FlReportUserHandleVo>
    implements IFlReportUserHandleService {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private FlReportInfoMapper flReportInfoMapper;

    @Autowired
    private FlowCommonService flowCommonService;

    @Override
    public FlReportUserHandleVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public TableDataInfo<FlReportUserHandleVo> queryPageList(FlReportUserHandleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<FlReportUserHandle> lqw = buildQueryWrapper(bo);
        buildQueryData(bo, lqw);
        Page<FlReportUserHandleVo> result = pageVo(pageQuery.build(), lqw);
        supplementaryData(result.getRecords());

        return TableDataInfo.build(result);
    }

    /**
     * 构建查询数据
     *
     * @param bo
     * @param lqw
     */
    public void buildQueryData(FlReportUserHandleBo bo, LambdaQueryWrapper<FlReportUserHandle> lqw) {
        lqw.eq(FlReportUserHandle::getUserId, SecurityUtils.getUserId())
            .eq(FlReportUserHandle::getDelFlag, DelFlagEnum.OK.getCode());

        String searchValue = bo.getSearchValue();
        //搜索设备名称，设备位置，处置人员，处置结果
        if (StringUtils.isNotBlank(searchValue)) {
            String finalSearchValue = searchValue;

            List<Long> userIds = null;
            List<SysUser> sysUsers = sysUserMapper.selectList(
                Wrappers.<SysUser>query().lambda().like(SysUser::getNickName, finalSearchValue));
            if (!sysUsers.isEmpty()) {
                userIds = sysUsers.stream().map(SysUser::getUserId).collect(Collectors.toList());
            }
            List<Long> finalUserIds = userIds;

            List<FlReportInfo> flReportInfos = flReportInfoMapper.selectList(Wrappers.<FlReportInfo>query().lambda()
                .like(FlReportInfo::getPointName, searchValue));

            List<Long> reportId = null;
            if (!flReportInfos.isEmpty()) {
                reportId = flReportInfos.stream().map(FlReportInfo::getId).collect(Collectors.toList());
            }
            List<Long> finalReportId = reportId;

            lqw.and(queryWrapper ->
                queryWrapper.like(FlReportUserHandle::getProblemPlace, finalSearchValue).
                    or().like(FlReportUserHandle::getProblemDescribe, finalSearchValue).
                    or().like(FlReportUserHandle::getProblemDescribe, finalSearchValue).
                    or().isNull(finalSearchValue.equals("系统"), FlReportUserHandle::getReportId).
                    or()
                    .in(finalUserIds != null && !finalUserIds.isEmpty(), FlReportUserHandle::getReportId, finalUserIds).
                    or()
                    .in(finalUserIds != null && !finalUserIds.isEmpty(), FlReportUserHandle::getHandleId, finalUserIds).
                    or().in(finalReportId != null && !finalReportId.isEmpty(), FlReportUserHandle::getReportInfoId,
                        finalReportId).
                    or().like(FlReportUserHandle::getHandleResult, finalSearchValue)
            );

        }

        lqw.in(bo.getHandleStates() != null && bo.getHandleStates().size() > 0, FlReportUserHandle::getHandleState,
            bo.getHandleStates());
        lqw.ge(bo.getSearchStartTime() != null, FlReportUserHandle::getReportTime, bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime() != null, FlReportUserHandle::getReportTime, bo.getSearchEndTime());
        lqw.orderByDesc(FlReportUserHandle::getCreateTime);
    }

    /**
     * 补充列表数据
     *
     * @param list
     */
    public void supplementaryData(List<FlReportUserHandleVo> list) {
        for (FlReportUserHandleVo record : list) {
            FlReportInfo flReportInfo = flReportInfoMapper.selectById(record.getReportInfoId());

            record.setProblemTypeStr(ProblemType.getByCode(record.getProblemType().intValue()).getDesc());
            if (record.getReportId() != null) {
                SysUser sysUser = sysUserMapper.selectById(record.getReportId());
                record.setReportName(sysUser == null ? "用户已被删除" : sysUser.getNickName());
            } else {
                String problemReportUserName = flowCommonService.getProblemReportUserName(
                    flReportInfo.getReportId(), flReportInfo.getTableId(),
                    flReportInfo.getTableType().intValue());
                record.setReportName(problemReportUserName);
            }
            record.setHandleStateStr(HandleStateUtil.converState(record.getHandleState()));
            if (record.getHandleId() != null) {
                SysUser sysUser = sysUserMapper.selectById(record.getHandleId());
                record.setHandleName(sysUser == null ? "用户已被删除" : sysUser.getNickName());
            }

            record.setProblemName(flReportInfo.getPointName());
            record.setPointLongitude(flReportInfo.getPointLongitude());
            record.setPointLatitude(flReportInfo.getPointLatitude());
            record.setPointLongitudeEnd(flReportInfo.getPointLongitudeEnd());
            record.setPointLatitudeEnd(flReportInfo.getPointLatitudeEnd());

        }
    }

    @Override
    public List<FlReportUserHandleVo> queryList(FlReportUserHandleBo bo) {
        LambdaQueryWrapper<FlReportUserHandle> lqw = buildQueryWrapper(bo);
        if (bo.getIdList() != null && bo.getIdList().size() > 0) {
            lqw.in(FlReportUserHandle::getId, bo.getIdList());
        }
        buildQueryData(bo, lqw);
        List<FlReportUserHandleVo> flReportUserHandleVos = listVo(lqw);
        supplementaryData(flReportUserHandleVos);
        for (FlReportUserHandleVo flReportUserHandleVo : flReportUserHandleVos) {
            flReportUserHandleVo.setProblemDescribe(
                flReportUserHandleVo.getProblemName() + ":" + flReportUserHandleVo.getProblemDescribe());
        }

        return flReportUserHandleVos;
    }

    private LambdaQueryWrapper<FlReportUserHandle> buildQueryWrapper(FlReportUserHandleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<FlReportUserHandle> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, FlReportUserHandle::getUserId, bo.getUserId());
        lqw.eq(bo.getReportInfoId() != null, FlReportUserHandle::getReportInfoId, bo.getReportInfoId());
        lqw.eq(StringUtils.isNotBlank(bo.getProblemPlace()), FlReportUserHandle::getProblemPlace, bo.getProblemPlace());
        lqw.eq(bo.getProblemType() != null, FlReportUserHandle::getProblemType, bo.getProblemType());
        lqw.eq(StringUtils.isNotBlank(bo.getProblemDescribe()), FlReportUserHandle::getProblemDescribe,
            bo.getProblemDescribe());
        lqw.eq(StringUtils.isNotBlank(bo.getImage()), FlReportUserHandle::getImage, bo.getImage());
        lqw.eq(bo.getReportId() != null, FlReportUserHandle::getReportId, bo.getReportId());
        lqw.eq(bo.getReportTime() != null, FlReportUserHandle::getReportTime, bo.getReportTime());
        lqw.eq(bo.getHandleState() != null, FlReportUserHandle::getHandleState, bo.getHandleState());
        lqw.eq(bo.getHandleId() != null, FlReportUserHandle::getHandleId, bo.getHandleId());
        lqw.eq(bo.getHandleTime() != null, FlReportUserHandle::getHandleTime, bo.getHandleTime());
        lqw.eq(StringUtils.isNotBlank(bo.getHandleResult()), FlReportUserHandle::getHandleResult, bo.getHandleResult());
        lqw.eq(StringUtils.isNotBlank(bo.getFlowId()), FlReportUserHandle::getFlowId, bo.getFlowId());
        lqw.eq(bo.getHandled() != null, FlReportUserHandle::getHandled, bo.getHandled());
        lqw.eq(StringUtils.isNotBlank(bo.getFlowInstanceId()), FlReportUserHandle::getFlowInstanceId,
            bo.getFlowInstanceId());
        lqw.eq(bo.getSubDeptId() != null, FlReportUserHandle::getSubDeptId, bo.getSubDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getTaskId()), FlReportUserHandle::getTaskId, bo.getTaskId());
        lqw.eq(bo.getIsProcessTask() != null, FlReportUserHandle::getIsProcessTask, bo.getIsProcessTask());
        lqw.eq(StringUtils.isNotBlank(bo.getUserTaskId()), FlReportUserHandle::getUserTaskId, bo.getUserTaskId());
        lqw.eq(bo.getDeadline() != null, FlReportUserHandle::getDeadline, bo.getDeadline());
        return lqw;
    }

    @Override
    public Boolean insertByBo(FlReportUserHandleBo bo) {
        FlReportUserHandle add = BeanUtil.toBean(bo, FlReportUserHandle.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(FlReportUserHandleBo bo) {
        FlReportUserHandle update = BeanUtil.toBean(bo, FlReportUserHandle.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(FlReportUserHandle entity) {
        // 做一些数据校验,如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }



    /**
     * 查询上报数据列表
     * @param bo
     * @param pageQuery
     * @return
     */
    public TableDataInfo<FlReportUserHandleVo> reportList(FlReportUserHandleBo bo, PageQuery pageQuery){
        LambdaQueryWrapper<FlReportUserHandle> lqw = buildQueryWrapper(bo);

        lqw.eq(FlReportUserHandle::getReportId, SecurityUtils.getUserId())
            .eq(FlReportUserHandle::getDelFlag, DelFlagEnum.OK.getCode());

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

            List<FlReportInfo> flReportInfos = flReportInfoMapper.selectList(Wrappers.<FlReportInfo>query().lambda()
                .like(FlReportInfo::getPointName, searchValue));

            List<Long> reportId=null;
            if(!flReportInfos.isEmpty()){
                reportId=flReportInfos.stream().map(FlReportInfo::getId).collect(Collectors.toList());
            }
            List<Long> finalReportId = reportId;


            lqw.and(queryWrapper->
                queryWrapper.like(FlReportUserHandle::getProblemPlace, finalSearchValue).
                    or().like(FlReportUserHandle::getProblemDescribe, finalSearchValue).
                    or().like(FlReportUserHandle::getProblemDescribe, finalSearchValue).
                    or().isNull(finalSearchValue.equals("系统"),FlReportUserHandle::getReportId).
                    or().in(finalUserIds !=null && !finalUserIds.isEmpty(),FlReportUserHandle::getHandleId, finalUserIds).
                    or().in(finalReportId !=null && !finalReportId.isEmpty(),FlReportUserHandle::getReportInfoId, finalReportId).
                    or().like(FlReportUserHandle::getHandleResult,finalSearchValue)
            );

        }

        lqw.in(bo.getHandleStates()!=null && bo.getHandleStates().size()>0,FlReportUserHandle::getHandleState,bo.getHandleStates() );
        lqw.ge(bo.getSearchStartTime()!=null, FlReportUserHandle::getReportTime,bo.getSearchStartTime());
        lqw.le(bo.getSearchEndTime()!=null,FlReportUserHandle::getReportTime,bo.getSearchEndTime());
        lqw.groupBy(FlReportUserHandle::getReportInfoId);
        lqw.orderByDesc(FlReportUserHandle::getCreateTime);

        Page<FlReportUserHandleVo> result = pageVo(pageQuery.build(), lqw);
        supplementaryData(result.getRecords());

        return TableDataInfo.build(result);
    }
}
