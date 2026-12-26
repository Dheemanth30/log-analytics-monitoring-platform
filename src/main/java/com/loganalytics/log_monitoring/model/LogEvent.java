package com.loganalytics.log_monitoring.model;

import java.time.LocalDateTime;

public class LogEvent {

    private LocalDateTime timestamp;
    private String method;
    private String endpoint;
    private int statusCode;
    private long responseTime;

    public LogEvent(LocalDateTime timestamp, String method,
            String endpoint, int statusCode, long responseTime) {

        this.timestamp = timestamp;
        this.method = method;
        this.endpoint = endpoint;
        this.statusCode = statusCode;
        this.responseTime = responseTime;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getMethod() {
        return method;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public long getResponseTime() {
        return responseTime;
    }
}