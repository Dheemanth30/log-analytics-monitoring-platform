package com.loganalytics.log_monitoring.service;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class ApiMetricsService {

    private final MeterRegistry registry;

    public ApiMetricsService(MeterRegistry registry) {
        this.registry = registry;
    }

    public void recordRequest(
            String method,
            String endpoint,
            int statusCode,
            long responseTime) {

        String statusType;

        if (statusCode >= 200 && statusCode < 300) {
            statusType = "SUCCESS";
        } else if (statusCode >= 400 && statusCode < 500) {
            statusType = "CLIENT_ERROR";
        } else if (statusCode >= 500) {
            statusType = "SERVER_ERROR";
        } else {
            statusType = "OTHER";
        }

        registry.counter(
                "api.requests",
                "method", method,
                "endpoint", endpoint,
                "status", String.valueOf(statusCode),
                "statusType", statusType).increment();

        registry.timer(
                "api.response.time",
                "method", method,
                "endpoint", endpoint).record(responseTime, TimeUnit.MILLISECONDS);
    }
}