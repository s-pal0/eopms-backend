package com.example.eopms.common.aop.performance;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Slf4j
@Component
public class PerformanceAspect {

    @Around("execution(* com.example.eopms..service..*(..))")
    public Object trackExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable{

        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        if (executionTime > 500) {
            log.warn("Slow method: {} executed in {} ms", joinPoint.getSignature(), executionTime);
        } else {
            log.warn("Method: {} executed in {} ms", joinPoint.getSignature(), executionTime);
        }

        return result;
    }
}