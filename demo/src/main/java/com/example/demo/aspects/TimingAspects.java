package com.example.demo.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TimingAspects {
    private static final Logger log = LoggerFactory.getLogger(TimingAspects.class);

    @Around("execution(* com.example.demo.service.*.*(..))")
    public Object time(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        try {
            return proceedingJoinPoint.proceed();
        }finally {
            log.info("AOP timing: {}() took {} ms",
                    pjp.getSignature().getName(), System.currentTimeMillis() - start);
        }
    }

}

//* (first): any return type
//com.example.demo.service.*: any class in the service package
//        .*: any method
//        (..): any arguments