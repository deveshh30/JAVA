package com.example.demo.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class RequestIDFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws ServletException, IOException {
        String requestId = UUID.randomUUID().toString().substring(0,8);
        MDC.put("requestId" , requestId);
        res.setHeader("X-Request-ID" , requestId);


        try {
            chain.doFilter(req , res);
        }
        finally {
            MDC.clear();
        }
    }


}
