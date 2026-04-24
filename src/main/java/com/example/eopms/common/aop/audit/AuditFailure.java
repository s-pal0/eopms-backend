package com.example.eopms.common.aop.audit;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class AuditFailure {
    @AfterThrowing(
            value = "@annotation(auditAction)",
            throwing = "ex"
    )
    public void auditFailure(
            JoinPoint joinPoint,
            AuditAction auditAction,
            Exception ex) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = "Unknown";

        if(authentication != null && authentication.isAuthenticated()) {
            userName = authentication.getName();
        }
        log.error("AUDIT FAILURE -> User: {}, Action: {}, Method: {}, Error: {} ",
                userName,
                auditAction.action(),
                joinPoint.getSignature().getName(),
                ex.getMessage());
    }
}
