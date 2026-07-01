package com.park.system.listener;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.park.common.core.domain.entity.SysRole;
import com.park.common.core.domain.entity.SysUser;
import com.park.common.excel.ExcelListener;
import com.park.common.excel.ExcelResult;
import com.park.common.exception.ServiceException;
import com.park.common.utils.SecurityUtils;
import com.park.common.utils.StringUtils;
import com.park.common.utils.ValidatorUtils;
import com.park.common.utils.spring.SpringUtils;
import com.park.system.domain.vo.SysUserImportVo;
import com.park.system.service.ISysConfigService;
import com.park.system.service.ISysRoleService;
import com.park.system.service.ISysUserService;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

/**
 * 系统用户自定义导入
 *
 * @author Xhao
 */
@Slf4j
public class SysUserImportListener extends AnalysisEventListener<SysUserImportVo>
    implements ExcelListener<SysUserImportVo> {

    private final ISysUserService userService;
    private final ISysRoleService roleService;

    private final String password;

    private final Boolean isUpdateSupport;

    private final String operName;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    public SysUserImportListener(Boolean isUpdateSupport) {
        String initPassword = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.user.initPassword");
        this.userService = SpringUtils.getBean(ISysUserService.class);
        this.roleService = SpringUtils.getBean(ISysRoleService.class);
        this.password = SecurityUtils.encryptPassword(initPassword);
        this.isUpdateSupport = isUpdateSupport;
        this.operName = SecurityUtils.getUsername();
    }

    @Override
    public void invoke(SysUserImportVo userVo, AnalysisContext context) {
        try {
            if (StringUtils.isBlank(userVo.getUserName())) {
                throw new ServiceException("用户账号不能为空");
            }
            if (StringUtils.isBlank(userVo.getNickName())) {
                throw new ServiceException("用户名称不能为空");
            }
            if (StringUtils.isBlank(userVo.getPhonenumber())) {
                throw new ServiceException("手机号不能为空");
            }
            if (StringUtils.isBlank(userVo.getRoleKey())) {
                throw new ServiceException("角色权限字符不能为空");
            }
            SysUser user = this.userService.selectUserByUserName(userVo.getUserName());
            // 验证是否存在这个用户
            if (StringUtils.isNull(user)) {
                user = BeanUtil.toBean(userVo, SysUser.class);
//                user.setUserName(user.getPhonenumber());
                //获取角色数据
                String[] roleKeys = userVo.getRoleKey().split(",");
                List<Long> roleIds = new ArrayList<>();
                for (String s : roleKeys) {
                    SysRole sysRole = roleService.getOne(
                        Wrappers.<SysRole>query().lambda()
                            .eq(SysRole::getRoleKey, s)
                    );
                    if (sysRole == null) {
                        throw new ServiceException("角色" + userVo.getRoleKey() + "不存在");
                    }
                    roleIds.add(Long.valueOf(sysRole.getRoleId()));
                }


                user.setRoleIds(roleIds.toArray(new Long[roleIds.size()]));

                ValidatorUtils.validate(user);
                user.setPassword(password);
                user.setCreateBy(operName);
                userService.insertUser(user);
                successNum++;
                successMsg.append("<br/>").append(successNum).append("、账号 ").append(user.getUserName()).append(" 导入成功");
            } else {
                failureNum++;
                failureMsg.append("<br/>").append(failureNum).append("、账号 ").append(user.getUserName()).append(" 已存在");
            }
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、账号 " + userVo.getUserName() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }

    @Override
    public ExcelResult<SysUserImportVo> getExcelResult() {
        return new ExcelResult<SysUserImportVo>() {

            @Override
            public String getAnalysis() {
                if (failureNum > 0) {
                    failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
                    throw new ServiceException(failureMsg.toString());
                } else {
                    successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
                }
                return successMsg.toString();
            }

            @Override
            public List<SysUserImportVo> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }
}
