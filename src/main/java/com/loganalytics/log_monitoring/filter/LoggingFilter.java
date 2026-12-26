package com.loganalytics.log_monitoring.filter;

import com.loganalytics.log_monitoring.model.LogEvent;
import com.loganalytics.log_monitoring.util.JsonConverter;
import com.loganalytics.log_monitoring.service.ApiMetricsService;
import com.loganalytics.log_monitoring.service.RequestHistoryService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
public class LoggingFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(LoggingFilter.class);

    private final JsonConverter jsonConverter;
    private final ApiMetricsService metricsService;
    private final RequestHistoryService requestHistoryService;

    public LoggingFilter(
            JsonConverter jsonConverter,
            ApiMetricsService metricsService,
            RequestHistoryService requestHistoryService) {

        this.jsonConverter = jsonConverter;
        this.metricsService = metricsService;
        this.requestHistoryService = requestHistoryService;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {

        String path = request.getRequestURI();

        return !path.startsWith("/api/") || path.equals("/api/logs");
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        long startTime = System.currentTimeMillis();

        try {
            filterChain.doFilter(request, response);

        } finally {

            long responseTime = System.currentTimeMillis() - startTime;

            LogEvent event = new LogEvent(
                    LocalDateTime.now(),
                    request.getMethod(),
                    request.getRequestURI(),
                    response.getStatus(),
                    responseTime);

            String jsonLog = jsonConverter.convertToJson(event);

            logger.info("API REQUEST: {}", jsonLog);

            requestHistoryService.addRequest(event);

            metricsService.recordRequest(
                    request.getMethod(),
                    request.getRequestURI(),
                    response.getStatus(),
                    responseTime);
        }
    }
}