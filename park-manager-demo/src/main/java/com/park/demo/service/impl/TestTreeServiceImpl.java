package com.park.demo.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.utils.StringUtils;
import com.park.demo.domain.TestTree;
import com.park.demo.domain.bo.TestTreeBo;
import com.park.demo.domain.vo.TestTreeVo;
import com.park.demo.mapper.TestTreeMapper;
import com.park.demo.service.ITestTreeService;

import cn.hutool.core.bean.BeanUtil;

/**
 * 测试树表Service业务层处理
 *
 * @author Xhao
 * @date 2021-07-26
 */
// @DS("slave") // 切换从库查询
@Service
public class TestTreeServiceImpl extends ServicePlusImpl<TestTreeMapper, TestTree, TestTreeVo> implements ITestTreeService {

	@Override
	public TestTreeVo queryById(Long id) {
		return getVoById(id);
	}

//	@DS("slave") // 切换从库查询
	@Override
	public List<TestTreeVo> queryList(TestTreeBo bo) {
        LambdaQueryWrapper<TestTree> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
	}

	private LambdaQueryWrapper<TestTree> buildQueryWrapper(TestTreeBo bo) {
		Map<String, Object> params = bo.getParams();
		LambdaQueryWrapper<TestTree> lqw = Wrappers.lambdaQuery();
		lqw.like(StringUtils.isNotBlank(bo.getTreeName()), TestTree::getTreeName, bo.getTreeName());
		lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
			TestTree::getCreateTime, params.get("beginCreateTime"), params.get("endCreateTime"));
		return lqw;
	}

	@Override
	public Boolean insertByBo(TestTreeBo bo) {
		TestTree add = BeanUtil.toBean(bo, TestTree.class);
		validEntityBeforeSave(add);
		boolean flag = save(add);
		if (flag) {
			bo.setId(add.getId());
		}
		return flag;
	}

	@Override
	public Boolean updateByBo(TestTreeBo bo) {
		TestTree update = BeanUtil.toBean(bo, TestTree.class);
		validEntityBeforeSave(update);
		return updateById(update);
	}

	/**
	 * 保存前的数据校验
	 *
	 * @param entity 实体类数据
	 */
	private void validEntityBeforeSave(TestTree entity) {
		// 做一些数据校验,如唯一约束
	}

	@Override
	public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
		if (isValid) {
			// 做一些业务上的校验,判断是否需要校验
		}
		return removeByIds(ids);
	}
}
