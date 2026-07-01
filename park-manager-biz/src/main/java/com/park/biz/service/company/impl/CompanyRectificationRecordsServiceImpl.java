package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyRectificationRecordsBo;
import com.park.biz.domain.entity.company.CompanyRectificationRecords;
import com.park.biz.domain.vo.company.CompanyRectificationRecordsVo;
import com.park.biz.mapper.CompanyRectificationRecordsMapper;
import com.park.biz.service.company.ICompanyRectificationRecordsService;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.exception.ServiceException;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 企业整改记录Service接口
 *
 * @author cdl
 * @date 2024-05-20
 */
@Service
@RequiredArgsConstructor
public class CompanyRectificationRecordsServiceImpl
    extends ServicePlusImpl<CompanyRectificationRecordsMapper, CompanyRectificationRecords, CompanyRectificationRecordsVo>
    implements ICompanyRectificationRecordsService {

    private final CompanyRectificationRecordsMapper companyRectificationRecordsMapper;

    @Override
    public CompanyRectificationRecordsVo queryById(Long id) {
        return getVoById(id);
    }

    @Override
    public List<CompanyRectificationRecordsVo> queryByIndexId(Long id,int index) {
        if(1==index){
            return companyRectificationRecordsMapper.queryByProblemId(id);
        }else{
            return companyRectificationRecordsMapper.queryBySpecialId(id);
        }

    }

    @Override
    public CompanyRectificationRecordsVo info(Long id) {
        return null;
    }

//    @Override
//    public TableDataInfo<CompanyRectificationRecordsVo> queryPageList(CompanyRectificationRecordsBo bo, PageQuery pageQuery) {
//        LambdaQueryWrapper<CompanyRectificationRecords> lqw = buildQueryWrapper(bo);
//        Page<CompanyRectificationRecordsVo> result = pageVo(pageQuery.build(), lqw);
//        return TableDataInfo.build(result);
//    }

    @Override
    public List<CompanyRectificationRecordsVo> queryList(CompanyRectificationRecordsBo bo) {
        LambdaQueryWrapper<CompanyRectificationRecords> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    @Override
    public List<CompanyRectificationRecordsVo> all() {
        LambdaQueryWrapper<CompanyRectificationRecords> lqw = Wrappers.lambdaQuery();
        return listVo(lqw);
    }

    @Override
    public Boolean insertByBo(CompanyRectificationRecordsBo bo) {

        CompanyRectificationRecords add = BeanUtil.toBean(bo, CompanyRectificationRecords.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CompanyRectificationRecordsBo bo) {
        CompanyRectificationRecords update = BeanUtil.toBean(bo, CompanyRectificationRecords.class);
        validEntityBeforeSave(update);

        return updateById(update);
    }


    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
        }
        for (Long id : ids){

        }

        return removeByIds(ids);
    }

    private LambdaQueryWrapper<CompanyRectificationRecords> buildQueryWrapper(CompanyRectificationRecordsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyRectificationRecords> lqw = Wrappers.lambdaQuery();
        lqw.in(bo.getIdList() != null, CompanyRectificationRecords::getId, bo.getIdList());
//        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), CompanyRectificationRecords::getCompanyName, bo.getCompanyName());
        lqw.orderByDesc(CompanyRectificationRecords::getId);
        return lqw;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(CompanyRectificationRecords entity) {

        if (entity.getId() == null) {
        } else {
            //编辑
//            CompanyRectificationRecords bean = CompanyRectificationRecordsMapper.selectById(entity.getId());
//            if (bean == null) {
//////                throw new ServiceException("企业评级不存在");
//////            }
        }
    }

}
