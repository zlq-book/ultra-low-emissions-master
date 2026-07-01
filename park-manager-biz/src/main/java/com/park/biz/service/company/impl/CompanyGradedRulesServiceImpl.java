package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyGradedRulesBo;
import com.park.biz.domain.entity.company.CompanyGradedRules;
import com.park.biz.domain.vo.company.CompanyGradedRulesSummaryVo;
import com.park.biz.domain.vo.company.CompanyGradedRulesVo;
import com.park.biz.domain.vo.company.CompanyGradedVo;
import com.park.biz.manager.CompanyGradedManager;
import com.park.biz.mapper.CompanyGradedRulesMapper;
import com.park.biz.service.company.ICompanyGradedRulesService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.exception.ServiceException;
import com.park.common.utils.BeanCopyUtils;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 企业分级Service业务层处理
 *
 * @author cdl
 * @date 2024-05-24
 */
@Service
@RequiredArgsConstructor
public class CompanyGradedRulesServiceImpl extends ServicePlusImpl<CompanyGradedRulesMapper, CompanyGradedRules, CompanyGradedRulesVo> implements ICompanyGradedRulesService {

    private final CompanyGradedRulesMapper CompanyGradedRulesMapper;
    private final CompanyGradedManager companyGradedManager;

    @Override
    public CompanyGradedRulesVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public CompanyGradedRulesVo info(Long id) {
        return null;
    }

//    @Override
//////    public TableDataInfo<CompanyGradedRulesSummaryVo> queryPageList(CompanyGradedRulesBo bo, PageQuery pageQuery) {
//////        LambdaQueryWrapper<CompanyGradedRules> lqw = buildQueryWrapper(bo);
//////        Page<CompanyGradedRulesSummaryVo> result = pageVo(pageQuery.build(), lqw);
//////        return TableDataInfo.build(result);
//////    }

    @Override
    public List<CompanyGradedRulesSummaryVo> queryList(CompanyGradedRulesBo bo) {
        LambdaQueryWrapper<CompanyGradedRules> lqw = buildQueryWrapper(bo);
        List<CompanyGradedRulesVo> voList = listVo(lqw);
        List<CompanyGradedRulesSummaryVo> returnList = new ArrayList<CompanyGradedRulesSummaryVo>();
        CompanyGradedRulesSummaryVo companyGradedRulesVo = new CompanyGradedRulesSummaryVo();
        List<CompanyGradedRulesBo> aTypeList = new ArrayList<CompanyGradedRulesBo>();
        List<CompanyGradedRulesBo> bTypeList = new ArrayList<CompanyGradedRulesBo>();
        List<CompanyGradedRulesBo> cTypeList = new ArrayList<CompanyGradedRulesBo>();
        List<CompanyGradedRulesBo> dTypeList = new ArrayList<CompanyGradedRulesBo>();
        for(CompanyGradedRulesVo vo:voList){
            if(vo.getRuleType().equals("A")){
                aTypeList.add(BeanCopyUtils.copy(vo,CompanyGradedRulesBo.class));
            }else if(vo.getRuleType().equals("B")){
                if(vo.getRuleScore()==0){
                    dTypeList.add(BeanCopyUtils.copy(vo,CompanyGradedRulesBo.class));
                }else{
                    bTypeList.add(BeanCopyUtils.copy(vo,CompanyGradedRulesBo.class));
                }
            }else{
                cTypeList.add(BeanCopyUtils.copy(vo,CompanyGradedRulesBo.class));
            }
        }
        aTypeList.get(0).setShowStr("≥"+aTypeList.get(0).getRuleScore()+"分");
//        aTypeList.get(aTypeList.size()-1).setShowStr("<"+aTypeList.get(aTypeList.size()-1).getRuleScore()+"分");
        for(int i=1;i<=aTypeList.size()-1;i++){
            aTypeList.get(i).setShowStr(aTypeList.get(i).getRuleScore()+"≤分数<"+aTypeList.get(i-1).getRuleScore());
        }


        bTypeList.get(0).setShowStr(bTypeList.get(0).getMinReformPercent()+"%");
        for(int i=1;i<=bTypeList.size()-1;i++){
            bTypeList.get(i).setShowStr(bTypeList.get(i).getMinReformPercent()+"%≤进度<"+bTypeList.get(i-1).getMinReformPercent()+"%");
        }
        dTypeList.get(0).setShowStr(dTypeList.get(0).getMinReformPercent()+"%≤进度<"+bTypeList.get(bTypeList.size()-1).getMinReformPercent()+"%");
        companyGradedRulesVo.setATypeList(aTypeList);
        companyGradedRulesVo.setBTypeList(bTypeList);
        companyGradedRulesVo.setCTypeList(cTypeList);
        companyGradedRulesVo.setDTypeList(dTypeList);
        returnList.add(companyGradedRulesVo);
        return returnList;
    }

    @Override
    public List<CompanyGradedRulesSummaryVo> all() {
        LambdaQueryWrapper<CompanyGradedRules> lqw = Wrappers.lambdaQuery();
        List<CompanyGradedRulesVo> voList = listVo(lqw);
        List<CompanyGradedRulesSummaryVo> returnList = new ArrayList<CompanyGradedRulesSummaryVo>();
        CompanyGradedRulesSummaryVo companyGradedRulesVo = new CompanyGradedRulesSummaryVo();
        List<CompanyGradedRulesBo> aTypeList = new ArrayList<CompanyGradedRulesBo>();
        List<CompanyGradedRulesBo> bTypeList = new ArrayList<CompanyGradedRulesBo>();
        List<CompanyGradedRulesBo> cTypeList = new ArrayList<CompanyGradedRulesBo>();
        List<CompanyGradedRulesBo> dTypeList = new ArrayList<CompanyGradedRulesBo>();
        for(CompanyGradedRulesVo vo:voList){
            if(vo.getRuleType().equals("A")){
                aTypeList.add(BeanCopyUtils.copy(vo,CompanyGradedRulesBo.class));
            }else if(vo.getRuleType().equals("B")){
                if(vo.getRuleScore()==0){
                    dTypeList.add(BeanCopyUtils.copy(vo,CompanyGradedRulesBo.class));
                }else{
                    bTypeList.add(BeanCopyUtils.copy(vo,CompanyGradedRulesBo.class));
                }
            }else{
                cTypeList.add(BeanCopyUtils.copy(vo,CompanyGradedRulesBo.class));
            }
        }
        companyGradedRulesVo.setATypeList(aTypeList);
        companyGradedRulesVo.setBTypeList(bTypeList);
        companyGradedRulesVo.setCTypeList(cTypeList);
        companyGradedRulesVo.setDTypeList(dTypeList);
        returnList.add(companyGradedRulesVo);
        return returnList;
    }

    @Override
    public Boolean insertByBo(List<CompanyGradedRulesBo> boList) {
        boolean flag = false;
        int bScore = 0;
        int cScore = 0;
        if(boList.size()>0){
            List minReformPercentList = new ArrayList();
            for(CompanyGradedRulesBo bo : boList){
                CompanyGradedRules add = BeanUtil.toBean(bo, CompanyGradedRules.class);
                validEntityBeforeSave(add);
                if(minReformPercentList.contains(add.getMinReformPercent())){
                    throw new ServiceException("同一个进度不能设置多次");
                }else{
                    if(bo.getRuleType().equals("B")){
                        minReformPercentList.add(add.getMinReformPercent());
                    }
                }
                if(bo.getRuleType().equals("B")&&bScore<=bo.getRuleScore()){
                    bScore = bo.getRuleScore();
                }
                if(bo.getRuleType().equals("C")){
                    cScore = bo.getRuleScore();
                }
            }
        }else{
            throw new ServiceException("空数据");
        }
        if(bScore+cScore!=100)
            throw new ServiceException("专项整治和问题发现总分不是100分");

        for(CompanyGradedRulesBo bo : boList){
            CompanyGradedRules add = new CompanyGradedRules();
            if(removeById(bo.getId())){
                add = BeanUtil.toBean(bo, CompanyGradedRules.class);
                add.setId(null);
//            validEntityBeforeSave(add);
                flag = save(add);
            }else{
                throw new ServiceException("请重新打开修改页面进行修改");
            }

            if (flag) {
                bo.setId(add.getId());
            }
        }
        companyGradedManager.countProblemScore();
        return flag;
}

    @Override
    public Boolean updateByBo(List<CompanyGradedRulesSummaryVo> list) {

        List<CompanyGradedRulesBo> boList = new ArrayList<>();
        for(CompanyGradedRulesSummaryVo vo : list){
            boList.addAll(vo.getATypeList());
            boList.addAll(vo.getBTypeList());
            boList.addAll(vo.getCTypeList());
            boList.addAll(vo.getDTypeList());
        }

//        CompanyGradedRules update = BeanUtil.toBean(bo, CompanyGradedRules.class);
//        validEntityBeforeSave(update);

        return insertByBo(boList);
    }


    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        return removeByIds(ids);
    }

    private LambdaQueryWrapper<CompanyGradedRules> buildQueryWrapper(CompanyGradedRulesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyGradedRules> lqw = Wrappers.lambdaQuery();
        lqw.eq(CompanyGradedRules::getDelFlag,0);
//        lqw.in(bo.getIdList() != null, CompanyGradedRules::getId, bo.getIdList());
//        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyGradedRules::getCompanyName, bo.getCompanyName());
        lqw.orderByDesc(CompanyGradedRules::getRuleScore);
        return lqw;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyGradedRules entity) {

        if(null==entity.getMinReformPercent()){
            throw new ServiceException("进度不能为空");
        }
        if(null==entity.getRuleScore()){
            throw new ServiceException("进度"+ entity.getMinReformPercent()+"%的规则初始分不能为空");
        }
        if(null==entity.getAddScore()){
            throw new ServiceException("整改进度加分值(每个问题)不能为空");
        }
        if(entity.getRuleScore()==0&&null==entity.getMaxScore()){
            throw new ServiceException("整改进度加分值(至多)不能为空");
        }
        if(entity.getMinReformPercent()>100){
            throw new ServiceException("进度不能大于100%");
        }
        if(entity.getRuleScore()>100){
            throw new ServiceException("规则初始分不能大于100");
        }
        if(entity.getAddScore()>100){
            throw new ServiceException("加分值或扣分值能大于100");
        }
        if((null!=entity.getMaxScore())&&(entity.getMaxScore()>100)){
            throw new ServiceException("整改进度加分值(至多)不能大于100");
        }
//        if(null==entity.getAddScore()){
//            throw new ServiceException("整改进度加分值(每个问题)不能为空");
//        }
//        if(null==entity.getMaxScore()){
//            throw new ServiceException("整改进度加分值(至多)不能为空");
//        }
//        if(!isFieldType(entity.getMinReformPercent(),Integer.class)){
//            throw new ServiceException("最小开始区间不是整数数字");
//        }
//        if(!isFieldType(entity.getAddScore(),Integer.class)){
//            throw new ServiceException("按数量加分不是整数数字");
//        }
//        if(!isFieldType(entity.getMaxScore(),Integer.class)){
//            throw new ServiceException("最大得分不是整数数字");
//        }
//        if(!isFieldType(entity.getRuleScore(),Integer.class)){
//            throw new ServiceException("规则初始分值不是整数数字");
//        }
//        if(!isFieldType(entity.getRuleType(),String.class)){
//            throw new ServiceException("规则类型不是字符");
//        }

    }

    public static boolean isFieldType(Object object, Class<?> fieldType) {

        Field[] fields = object.getClass().getDeclaredFields();
        for (Field field : fields) {
            if (field.getType().equals(fieldType)) {
                return true;
            }
        }
        return false;
    }
}
