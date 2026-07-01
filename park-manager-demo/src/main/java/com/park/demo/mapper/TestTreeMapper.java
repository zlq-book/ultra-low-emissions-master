package com.park.demo.mapper;

import com.park.common.annotation.DataColumn;
import com.park.common.annotation.DataPermission;
import com.park.common.core.mybatisplus.core.BaseMapperPlus;
import com.park.demo.domain.TestTree;

/**
 * 测试树表Mapper接口
 *
 * @author Xhao
 * @date 2021-07-26
 */
@DataPermission({
    @DataColumn(key = "deptName", value = "dept_id"),
    @DataColumn(key = "userName", value = "user_id")
})
public interface TestTreeMapper extends BaseMapperPlus<TestTree> {

}
