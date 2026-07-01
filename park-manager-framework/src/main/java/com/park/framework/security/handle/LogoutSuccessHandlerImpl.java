package com.park.framework.security.handle;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;

import com.park.common.config.EncryptProperties;
import com.park.common.constant.Constants;
import com.park.common.core.domain.AjaxResult;
import com.park.common.core.domain.model.LoginUser;
import com.park.common.core.service.LogininforService;
import com.park.common.core.service.TokenService;
import com.park.common.utils.AESUtils;
import com.park.common.utils.JsonUtils;
import com.park.common.utils.MessageUtils;
import com.park.common.utils.ServletUtils;
import com.park.common.utils.StringUtils;

import cn.hutool.http.HttpStatus;

/**
 * 自定义退出处理类 返回成功
 *
 * @author park
 */
@Configuration
public class LogoutSuccessHandlerImpl implements LogoutSuccessHandler {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private LogininforService asyncService;

    @Autowired
    private EncryptProperties encryptProperties;

    /**
     * 退出处理
     */
    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
        throws IOException, ServletException {
        LoginUser loginUser = tokenService.getLoginUser(request);
        String message = MessageUtils.message("user.logout.success");
        if (StringUtils.isNotNull(loginUser)) {
            String userName = loginUser.getUsername();
            // 删除用户缓存记录
            tokenService.delLoginUser(loginUser.getToken());
            // 记录用户退出日志
            asyncService.recordLogininfor(userName, Constants.LOGOUT, message, request);
        }
        String result = JsonUtils.toJsonString(AjaxResult.error(HttpStatus.HTTP_OK, message));
        //加密
        try {
            result = AESUtils.encrypt(result.getBytes(), encryptProperties.getKey().getBytes());
        } catch (Exception e) {
            throw new ServletException("加密失败");
        }
        ServletUtils.renderString(response, result);
    }

}
