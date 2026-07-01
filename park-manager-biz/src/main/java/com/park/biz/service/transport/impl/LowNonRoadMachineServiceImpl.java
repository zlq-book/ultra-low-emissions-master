package com.park.biz.service.transport.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.transport.LowNonRoadMachineBo;
import com.park.biz.domain.entity.transport.LowNonRoadMachine;
import com.park.biz.domain.vo.transport.LowNonRoadMachineVo;
import com.park.biz.mapper.LowNonRoadMachineMapper;
import com.park.biz.service.transport.ILowNonRoadMachineService;
import com.park.biz.service.transport.ILowTransportService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * @ClassName LowNonRoadMachineServiceImpl
 * @Description TODO
 * @Author fanxq
 * @Date 2026/3/19 10:00
 * @Version 1.0
 */

@Service
@RequiredArgsConstructor
public class LowNonRoadMachineServiceImpl extends ServicePlusImpl<LowNonRoadMachineMapper, LowNonRoadMachine, LowNonRoadMachineVo> implements ILowNonRoadMachineService {

    private final LowNonRoadMachineMapper lowNonRoadMachineMapper;

    /**
     * @插入记录
     * @author sly
     * @param bo
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(LowNonRoadMachineBo bo){
        LowNonRoadMachine add = BeanUtil.toBean(bo, LowNonRoadMachine.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if(flag){
            bo.setId(add.getId());
        }
        return flag;

    }




    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid){
        if (isValid) {
            // 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);

    }




    /**
     * 编辑记录
     * @param bo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByBo(LowNonRoadMachineBo bo) {
        LowNonRoadMachine update = BeanUtil.toBean(bo, LowNonRoadMachine.class);
        return updateById(update);
    }




    /**
     * 查询列表
     * @param bo
     */
    @Override
    public List<LowNonRoadMachineVo> queryListByDateRange(LowNonRoadMachineBo bo ,Date start, Date end) {
        LambdaQueryWrapper<LowNonRoadMachine> wrappers = Wrappers.lambdaQuery();
        if(start!=null && end!=null){
            wrappers.eq(LowNonRoadMachine::getDelFlag, DelFlagEnum.OK.getCode())
                .ge( LowNonRoadMachine::getMachineCreateDate, start)
                .lt( LowNonRoadMachine::getMachineCreateDate, end)
                .orderByDesc(LowNonRoadMachine::getId);
        }
        return listVo(wrappers);
    }


    /**
     * 数据分页
     * @param bo
     * @param pageQuery
     * @return分页数据
     */
    public TableDataInfo<LowNonRoadMachineVo> queryPageList(LowNonRoadMachineBo bo, PageQuery pageQuery, Date start, Date end){
        LambdaQueryWrapper<LowNonRoadMachine> wrappers = Wrappers.lambdaQuery();
        if(start!=null && end!=null){
            wrappers.eq(LowNonRoadMachine::getDelFlag, DelFlagEnum.OK.getCode())
                .ge( LowNonRoadMachine::getMachineCreateDate, start)
                .lt( LowNonRoadMachine::getMachineCreateDate, end)
                .orderByDesc(LowNonRoadMachine::getId);
        }
        Page<LowNonRoadMachineVo> result = pageVo(pageQuery.build(), wrappers);
        return TableDataInfo.build(result);
    }



    @Override
    public List<LowNonRoadMachineVo> queryList(LowNonRoadMachineBo bo) {
        LambdaQueryWrapper<LowNonRoadMachine> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }


    /**
     * 根据id查询记录
     * @param id
     */
    @Override
    public LowNonRoadMachineVo queryById(Long id){
        return getVoById(id);
    }




    private void validEntityBeforeSave(LowNonRoadMachine entity) {
        LowNonRoadMachine mod = baseMapper.selectOne(
            Wrappers.<LowNonRoadMachine>query().lambda()
                .eq(LowNonRoadMachine::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(LowNonRoadMachine::getEnRegisterCode,entity.getEnRegisterCode())
        );
        if (mod != null && !mod.getId().equals(entity.getId())) {
            throw new ServiceException("已经存在相同数据");
        }
    }



    private LambdaQueryWrapper<LowNonRoadMachine> buildQueryWrapper(LowNonRoadMachineBo bo){
        LambdaQueryWrapper<LowNonRoadMachine> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getEnRegisterCode()), LowNonRoadMachine::getEnRegisterCode, bo.getEnRegisterCode());
        lqw.orderByDesc(LowNonRoadMachine::getId);
        return lqw;
    }




}

