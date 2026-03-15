package com.hoanglinh.spring_boot_template.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.UUID;

@Log4j2
@Component
public class LoggingInterceptor implements HandlerInterceptor {

    private static final String REQUEST_ID_HEADER = "X-Request-Id";
    private static final String START_TIME_ATTR = "startTime";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String requestId = request.getHeader(REQUEST_ID_HEADER);
        if (requestId == null || requestId.isEmpty()) {
            requestId = UUID.randomUUID().toString();
        }

        long startTime = System.currentTimeMillis();
        request.setAttribute(START_TIME_ATTR, startTime);
        request.setAttribute(REQUEST_ID_HEADER, requestId);

        log.info("Incoming Request: [{}] {} {} - Client IP: {}",
                requestId,
                request.getMethod(),
                request.getRequestURI(),
                request.getRemoteAddr());

        // ensure trace id is in response
        response.setHeader(REQUEST_ID_HEADER, requestId);

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
            ModelAndView modelAndView) {
        // executed after controller logic
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
            Exception ex) {
        String requestId = (String) request.getAttribute(REQUEST_ID_HEADER);
        long startTime = (Long) request.getAttribute(START_TIME_ATTR);
        long executeTime = System.currentTimeMillis() - startTime;

        log.info("Completed Request: [{}] {} {} - Status: {} - Time: {}ms",
                requestId,
                request.getMethod(),
                request.getRequestURI(),
                response.getStatus(),
                executeTime);

        if (ex != null) {
            log.error("Request [{}] resulted in exception: {}", requestId, ex.getMessage());
        }
    }
}
