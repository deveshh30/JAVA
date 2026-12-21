package com.example.demo.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class loggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        long startTime = System.currentTimeMillis();

        System.out.println( "REQUEST: " + request.getMethod() + " "
                + request.getRequestURI());

        try {
            filterChain.doFilter();
        }finally {
            long time = System.currentTimeMillis() - startTime;

            System.out.println("RESPONSE: " + response.getStatus()
                    + " (" + time + " ms)");
        }
    }
}
