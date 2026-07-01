package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyGradedBo;
import com.park.biz.domain.entity.company.*;
import com.park.biz.domain.vo.alarm.AlarmInfoVo;
import com.park.biz.domain.vo.alarm.AlarmTypeNumVo;
import com.park.biz.domain.vo.company.*;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.*;
import com.park.biz.service.company.ICompanyService;
import com.park.biz.third.epc.config.EpcConfig;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.park.biz.service.company.ICompanyGradedService;

import java.util.*;

/**
 * 企业分级Service业务层处理
 *
 * @author cdl
 * @date 2024-05-24
 */
@Service
@RequiredArgsConstructor
public class CompanyGradedServiceImpl extends ServicePlusImpl<CompanyGradedMapper, CompanyGraded, CompanyGradedVo> implements ICompanyGradedService {

    private final CompanyGradedMapper companyGradedMapper;
    private final ICompanyService iCompanyService;

    @Override
    public CompanyGradedVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public CompanyGradedVo info(Long id) {
        return null;
    }

    @Override
    public CompanyGraded queryByCompanyId(Long id) {
        return companyGradedMapper.queryByCompanyId(id);
    }

    @Override
    public TableDataInfo<CompanyGradedVo> queryPageList(CompanyGradedBo bo, PageQuery pageQuery) {
            LambdaQueryWrapper<CompanyGraded> lqw = buildQueryWrapper(bo);
        Page<CompanyGradedVo> result = pageVo(pageQuery.build(), lqw);
        for(int i=0;i<result.getRecords().size();i++){
            CompanyGradedVo vo = result.getRecords().get(i);
            vo.setProblemStr(vo.getProblemTotalNum()+"("+vo.getProblemRectifiedNum()+"/"+vo.getProblemUnrectifiedNum()+")");
            if(vo.getSpecialRectifiedNum()==0&&vo.getSpecialTotalNum()==0){
                vo.setSpecialStr("100%("+vo.getSpecialRectifiedNum()+"/"+vo.getSpecialUnrectifiedNum()+")");
            }else{
                vo.setSpecialStr(String.format("%.2f",((double)vo.getSpecialRectifiedNum()/ (double)vo.getSpecialTotalNum())*100)+"%("+vo.getSpecialRectifiedNum()+"/"+vo.getSpecialUnrectifiedNum()+")");
            }
            result.getRecords().set(i,vo);
        }
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyGradedVo> queryList(CompanyGradedBo bo) {
        LambdaQueryWrapper<CompanyGraded> lqw = buildQueryWrapper(bo);
        List<CompanyGradedVo> voList = listVo(lqw);
        for(CompanyGradedVo vo:voList){
            vo.setProblemStr(vo.getProblemTotalNum()+"("+vo.getProblemRectifiedNum()+"/"+vo.getProblemUnrectifiedNum()+")");
            if(vo.getSpecialRectifiedNum()==0&&vo.getSpecialTotalNum()==0){
                vo.setSpecialStr("100%("+vo.getSpecialRectifiedNum()+"/"+vo.getSpecialUnrectifiedNum()+")");
            }else{
                vo.setSpecialStr(String.format("%.2f",((double)vo.getSpecialRectifiedNum()/ (double)vo.getSpecialTotalNum())*100)+"%("+vo.getSpecialRectifiedNum()+"/"+vo.getSpecialUnrectifiedNum()+")");
            }
        }
        return voList;
    }

    @Override
    public List<CompanyGradedVo> all() {
        LambdaQueryWrapper<CompanyGraded> lqw = Wrappers.lambdaQuery();
        List<CompanyGradedVo> voList = listVo(lqw);
        for(CompanyGradedVo vo:voList){
            vo.setProblemStr(vo.getProblemTotalNum()+"("+vo.getProblemRectifiedNum()+"/"+vo.getProblemUnrectifiedNum()+")");
            vo.setSpecialStr(vo.getSpecialTotalNum()+"("+vo.getSpecialRectifiedNum()+"/"+vo.getSpecialUnrectifiedNum()+")");
        }
        return voList;
    }

    @Override
    public Boolean insertByBo(CompanyGradedBo bo) {

        CompanyGraded add = BeanUtil.toBean(bo, CompanyGraded.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CompanyGradedBo bo) {
        CompanyGraded update = BeanUtil.toBean(bo, CompanyGraded.class);
        validEntityBeforeSave(update);

        return updateById(update);
    }


    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
//        boolean flag = true;
////        for (Long id : ids){
////            //编辑
////            CompanyGraded bean = companyGradedMapper.selectById(id);
////            if (bean == null) {
////                throw new ServiceException("企业评级不存在,删除失败");
////            }else{
////                bean.setDelFlag(1l);
////                flag =  updateById(bean);
////                if(flag=false){
////                    break;
////                }
////            }
////        }

        return removeByIds(ids);
    }

    private LambdaQueryWrapper<CompanyGraded> buildQueryWrapper(CompanyGradedBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyGraded> lqw = Wrappers.lambdaQuery();
        lqw.in(bo.getIdList() != null, CompanyGraded::getId, bo.getIdList());
        lqw.eq(bo.getRatingLevel() != null,CompanyGraded::getRatingLevel,bo.getRatingLevel());
        lqw.eq(CompanyGraded::getIsHistroy,0);
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyGraded::getCompanyName, bo.getCompanyName());
        lqw.orderByAsc(CompanyGraded::getId);
        return lqw;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyGraded entity) {

        if (entity.getId() == null) {
        } else {
            //编辑
            CompanyGraded bean = companyGradedMapper.selectById(entity.getId());
            if (bean == null) {
                throw new ServiceException("企业评级不存在");
            }
        }
    }

    @Override
    public List<CompanyGradedLevelNumVo> getCompanyGradedNums() {
        List<CompanyAllVo> allList = iCompanyService.all();
        List<CompanyGradedLevelNumVo> alarmNums = companyGradedMapper.getCompanyGradedNums();
        if(alarmNums.size()>0){
            for(CompanyGradedLevelNumVo vo : alarmNums){
                vo.setCompanyNum(allList.size());
            }
        }
        return alarmNums;
    }

}
