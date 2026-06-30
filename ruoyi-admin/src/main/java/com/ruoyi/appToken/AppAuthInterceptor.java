package com.ruoyi.appToken;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.ServletUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.BusUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class AppAuthInterceptor implements HandlerInterceptor {

    @Autowired
    private AppTokenService appTokenService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Authorization");
        if (StringUtils.isBlank(token)) {
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            int code = HttpStatus.UNAUTHORIZED;
            String msg = StringUtils.format("app请求访问：{}，认证失败，无法访问系统资源", request.getRequestURI());
            ServletUtils.renderString(response, JSON.toJSONString(AjaxResult.error(code, msg)));
            return false;
        }
        BusUser user = appTokenService.getUserByToken(token);
        if (user == null) {
            int code = HttpStatus.UNAUTHORIZED;
            String msg = StringUtils.format("app请求访问：{}，认证失败，无法访问系统资源", request.getRequestURI());
            ServletUtils.renderString(response, JSON.toJSONString(AjaxResult.error(code, msg)));
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        // 可选：将用户信息存入 ThreadLocal 或 Request Attribute
       // AppUserContextHolder.setUser(user);
        // 👇 将用户信息存入 Request Attribute
        //request.setAttribute("appUser", user);
       // request.setAttribute("appUser", user);
        AppUserContextHolder.setUser(user);
        return true;
    }
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        AppUserContextHolder.clear(); // 关键！
    }
}