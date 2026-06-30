package com.ruoyi.appToken;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private AppAuthInterceptor appAuthInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(appAuthInterceptor)
                // 拦截所有以/app/开头的接口
                .addPathPatterns("/system/APPBususer/**")
                .addPathPatterns("/system/APPMqtt/**")
                // 排除登录接口（无需Token鉴权）
                .excludePathPatterns("/system/APPBususer/login");
    }
}