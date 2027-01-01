package com.example.demo.interceptor;

import com.example.demo.Exception.ForbiddenException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.HttpRequestHandler;
import org.springframework.web.servlet.HandlerInterceptor;
@Component
public class RoleInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest req ,
                             HttpServletResponse res ,
                             Object handler) {
        if(req.getMethod().equals("DELETE")){
            String role = req.getHeader("X-ROLE");
            if (!"ADMIN".equals(role)) {
                throw new ForbiddenException("Only ADMIN can delete students");
            }
        }return true;
    }
}
