package com.example.demo.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspects {
    private static final Logger log = LoggerFactory.getLogger(LoggingAspects.class);

    @Before("execution (* com.example.demo.service.*.*(..))")
    public void logBefore(JoinPoint jp){
        log.info("AOP before: {}() args={}",
                jp.getSignature().getName(), Arrays.toString(jp.getArgs()));
    }

    @AfterReturning(pointcut = "execution(* com.example.demo.service.*.*(..))", returning = "result")
    public void logAfter(JoinPoint jp , Object result){
        log.info("AOP returned: {}() -> {}", jp.getSignature().getName(), result);
    }

    @AfterThrowing(pointcut = "execution(* com.example.demo.service.*.*(..))", throwing = "ex")
    public void logError(JoinPoint jp, Exception ex) {
        log.error("AOP error in {}(): {}", jp.getSignature().getName(), ex.getMessage());
    }

}
