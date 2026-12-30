package com.example.demo.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(1)
public class LoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);
    @Override
    protected void doFilterInternal(HttpServletRequest req,
                                    @NonNull HttpServletResponse res,
                                    FilterChain chain)
            throws ServletException, IOException {
        long start = System.currentTimeMillis();
        log.info("--> {} {}", req.getMethod(), req.getRequestURI());

        chain.doFilter(req, res);

        log.info("<-- {} {} ({} ms)", res.getStatus(),
                req.getRequestURI(), System.currentTimeMillis() - start);
    }
}
