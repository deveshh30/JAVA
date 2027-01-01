package com.example.demo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class TimingInterceptor implements HandlerInterceptor {
    private static final Logger log = LoggerFactory.getLogger(TimingInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest req,
                             HttpServletResponse res,
                             Object handler){
        req.setAttribute("startTime" , System.currentTimeMillis());

        if(handler instanceof HandlerMethod handlerMethod){
            log.info("Interceptor -> {}.{}()",
                    handlerMethod.getBeanType().getSimpleName(), handlerMethod.getMethod().getName());
        }return true;
    }


    public void afterCompletion() {
        afterCompletion(null, null, null, null);
    }

    @Override
    public void afterCompletion(HttpServletRequest req,
                                HttpServletResponse res,
                                Object handler , Exception exception) {

        long start = (long) req.getAttribute("start time");
        log.info("Interceptor <- took {} ms (status {})",
                System.currentTimeMillis() - start, res.getStatus());
    }

}
