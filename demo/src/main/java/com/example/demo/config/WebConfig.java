package com.example.demo.config;

import com.example.demo.interceptor.TaskInterceptor;
import com.example.demo.interceptor.TimingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final TimingInterceptor timingInterceptor;
    private final TaskInterceptor taskInterceptor;

    public WebConfig(TimingInterceptor timingInterceptor, TaskInterceptor taskInterceptor){
        this.timingInterceptor = timingInterceptor;
        this.taskInterceptor = taskInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry interceptorRegistry) {
        interceptorRegistry.addInterceptor(timingInterceptor).addPathPatterns("/students/**");
        interceptorRegistry.addInterceptor(taskInterceptor)
                .addPathPatterns("/students/**")
                .excludePathPatterns("/students/all");
    }
}
