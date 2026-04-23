package com.stu.helloserver;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注释掉拦截器 → 解决找不到 LoginInterceptor 报错
        // 你的项目现在不需要登录拦截，只需要跑分页接口

        // registry.addInterceptor(new LoginInterceptor())
        //         .addPathPatterns("/**")
        //         .excludePathPatterns("/api/user/register", "/api/user/login", "/error");
    }
}