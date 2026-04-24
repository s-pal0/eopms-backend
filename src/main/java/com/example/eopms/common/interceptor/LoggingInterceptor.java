package com.example.eopms.common.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class LoggingInterceptor implements HandlerInterceptor {

    private static final String START_TIME = "startTime";

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        Long startTime = System.currentTimeMillis();
        request.setAttribute(START_TIME, startTime);
        log.info("Incoming Request: {}  {}", request.getMethod(), request.getRequestURI());

        return true;
//        return HandlerInterceptor.super.preHandle(request, response, handler);
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) throws Exception {

        Long startTime = (Long) request.getAttribute(START_TIME);
        Long duration = System.currentTimeMillis() - startTime;

        log.info("Request Completed in: {} ms, URI: {}",
                duration,
                request.getRequestURI());
//        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}
