package com.park.biz.service.epc;

import cn.hutool.http.HttpUtil;
import com.park.biz.domain.dto.epc.EpcLoginResult;
import com.park.biz.domain.entity.company.Company;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.CompanyMapper;
import com.park.biz.third.epc.config.EpcConfig;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.entity.SysRole;
import com.park.common.enums.SysRoleTypeEnum;
import com.park.common.utils.JsonUtils;
import com.park.common.utils.SecurityUtils;
import com.park.common.utils.StringUtils;
import com.park.system.mapper.SysRoleMapper;
import com.park.system.service.ISysRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author: WenWeiJing
 * @Date: 2022/2/25
 */
@Service
@RequiredArgsConstructor
public class IEpcLoginService {


    private final EpcConfig  epcConfig;


    private final ISysRoleService iSysRoleService;

    private final SysRoleMapper sysRoleMapper;

    private final UserManager userManager;

    private final CompanyMapper companyMapper;

    /**
     * 获取系统访问路径
     * @return
     */
    public AjaxResult getSysUrl(Integer type){

        String loginUrl = epcConfig.getServerUrl()+epcConfig.getLoginUrl();
        if(type!=null && type==2){
            loginUrl = epcConfig.getServerUrl()+epcConfig.getH5loginUrl();
        }

        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        if(loginUserCompanyId==null){

            Long userId = SecurityUtils.getLoginUser().getUserId();
            List<Long> longs = iSysRoleService.selectRoleListByUserId(userId);
            List<SysRole> sysRoles = sysRoleMapper.selectBatchIds(longs);
            for (SysRole sysRole:sysRoles) {
                if(    sysRole.getRoleType().equals(SysRoleTypeEnum.PARK_MANAGER.getCode())
                    || sysRole.getRoleType().equals(SysRoleTypeEnum.PARK_STAFF.getCode())
                    || sysRole.getRoleType().equals(SysRoleTypeEnum.SYS_MANGER.getCode()) ){
                    return AjaxResult.success("ok",loginUrl+"?code="+epcConfig.getHbjCode());
                }
            }

            return AjaxResult.error("无权限访问环保系统");

        }else{
            Company company = companyMapper.selectById(loginUserCompanyId);
            if(company==null){
                return AjaxResult.error("当前用户所属企业不存在");
            }
            if(StringUtils.isBlank(company.getCompanyCreditCode())){
                return AjaxResult.error("当前企业无信用代码",null);
            }

            Long temptime = System.currentTimeMillis() / 1000;

            Map<String,Object> paramMap = new HashMap<>();
            paramMap.put("dsKeys",epcConfig.getDsKeys());
            paramMap.put("temptime",temptime);
            paramMap.put("organization_code",company.getCompanyCreditCode());
            String url = epcConfig.getServerUrl()+epcConfig.getCheckLoginUrl();

            String post;
            try {
                post = HttpUtil.post(url, paramMap);
            }catch (Exception e){
                e.printStackTrace();
                return AjaxResult.error("调用环保码登录接口异常");
            }

            EpcLoginResult epcHttpResult = JsonUtils.parseObject(post, EpcLoginResult.class);
            if(epcHttpResult.getRet().equals(200)){

                Map map = (Map) epcHttpResult.getData();
                if(map.get("status").toString().equals("1")){
                    loginUrl=loginUrl+"?code="+company.getCompanyCreditCode();
                    return AjaxResult.success("ok",loginUrl);
                }else{
                    return AjaxResult.error("企业无环保系统对应账号");
                }

            }else{
                return AjaxResult.error(epcHttpResult.getMsg());
            }
        }



    }
}
