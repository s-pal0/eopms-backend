package com.example.eopms.common.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
public class CorrelationAspect {

    @Before("within(com.example.eopms..service..*)")
    public void attachCorrelationId() {
        String correlationId = MDC.get("correlationId");
        if(correlationId == null) {
            MDC.put("correlationId", UUID.randomUUID().toString());
        }
    }
}
