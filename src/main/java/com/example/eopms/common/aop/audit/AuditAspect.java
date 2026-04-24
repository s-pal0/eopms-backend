package com.example.eopms.common.aop.audit;

import com.example.eopms.domain.entity.AuditLog;
import com.example.eopms.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class AuditAspect {

    private final AuditLogRepository auditLogRepository;

    @AfterReturning(
            value = "@annotation(auditAction)",
            returning = "result"
    )
    public void auditCrudOperation(
            JoinPoint joinPoint,
            Object result,
            AuditAction auditAction) {

        String actionName = auditAction.action();
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        LocalDateTime currentTime = LocalDateTime.now();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String userName = "Unknown";
        if(authentication != null && authentication.isAuthenticated()) {
            userName = authentication.getName();
        }

        log.info("AUDIT LOG -> User: {}, Action: {}, Method: {}, Result: {}, Time: {}",
                userName,
                actionName,
                methodName,
                result,
                currentTime);

        AuditLog auditLog = new AuditLog();
        auditLog.setUserName(userName);
        auditLog.setAction(actionName);
        auditLog.setMethod(methodName);
        auditLog.setActedAt(currentTime);
        auditLogRepository.save(auditLog);
    }
}
