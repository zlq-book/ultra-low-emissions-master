package com.park.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.park.common.core.page.TableDataInfo;
import com.park.common.core.domain.PageQuery;
import com.park.system.SysMessages;
import com.park.system.domain.bo.SysMessagesBo;
import com.park.system.domain.vo.SysMessagesVo;
import com.park.system.mapper.SysMessagesMapper;
import com.park.system.service.ISysMessagesService;
import org.springframework.stereotype.Service;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.common.utils.StringUtils;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 短信发送记录Service业务层处理
 *
 * @author wenweijing
 * @date 2022-01-19
 */
@Service
public class SysMessagesServiceImpl extends ServicePlusImpl<SysMessagesMapper, SysMessages, SysMessagesVo> implements ISysMessagesService {

    @Override
    public SysMessagesVo queryById(Long id){
        return getVoById(id);
    }

    @Override
    public TableDataInfo<SysMessagesVo> queryPageList(SysMessagesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysMessages> lqw = buildQueryWrapper(bo);
        Page<SysMessagesVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<SysMessagesVo> queryList(SysMessagesBo bo) {
        LambdaQueryWrapper<SysMessages> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<SysMessages> buildQueryWrapper(SysMessagesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysMessages> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getBusinessKey()), SysMessages::getBusinessKey, bo.getBusinessKey());
        lqw.eq(bo.getBusinessType() != null, SysMessages::getBusinessType, bo.getBusinessType());
        lqw.eq(StringUtils.isNotBlank(bo.getTel()), SysMessages::getTel, bo.getTel());
        lqw.eq(StringUtils.isNotBlank(bo.getContent()), SysMessages::getContent, bo.getContent());
        return lqw;
    }

    @Override
    public Boolean insertByBo(SysMessagesBo bo) {
        SysMessages add = BeanUtil.toBean(bo, SysMessages.class);
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(SysMessagesBo bo) {
        SysMessages update = BeanUtil.toBean(bo, SysMessages.class);
        validEntityBeforeSave(update);
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(SysMessages entity){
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
