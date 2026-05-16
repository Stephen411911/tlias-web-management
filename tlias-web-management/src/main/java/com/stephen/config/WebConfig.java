package com.stephen.config;

import com.stephen.interceptor.DemoInterceptor;
import com.stephen.interceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


/*
 *在 Spring Boot 中，配置被分成了两类:
 * 配置类型	存放位置	                                    适合放什么	                        举例
 *  静态配置	application.yml 或 .properties	简单的键值对、环境参数、不涉及逻辑的死数据。	        数据库密码、端口号、JWT 的密钥、过期时间。
 *  逻辑配置	Java 配置类 (@Configuration)	    复杂的对象关联、需要调用方法、涉及代码逻辑的配置。	拦截器注册、跨域处理、自定义类型转换器。
 * */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    //自定义的拦截器对象
    @Autowired
    private DemoInterceptor demoInterceptor;

    //拦截器对象
    @Autowired
    private TokenInterceptor tokenInterceptor;


    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //注册自定义拦截器对象
        //registry.addInterceptor(demoInterceptor).addPathPatterns("/**");//设置拦截器拦截的请求路径（ /** 表示拦截所有请求）

        //注册自定义拦截器对象
        /*registry.addInterceptor(demoInterceptor)
                .addPathPatterns("/**")//设置拦截器拦截的请求路径（ /** 表示拦截所有请求,/*表一级路径 ）
                .excludePathPatterns("/login");//设置不拦截的请求路径*/

        //注册自定义拦截器对象
        registry.addInterceptor(tokenInterceptor).addPathPatterns("/**");
    }



}