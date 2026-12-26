
package com.loganalytics.log_monitoring.controller;

import com.loganalytics.log_monitoring.model.LogEvent;
import com.loganalytics.log_monitoring.service.RequestHistoryService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class LogController {

    private final RequestHistoryService requestHistoryService;

    public LogController(RequestHistoryService requestHistoryService) {
        this.requestHistoryService = requestHistoryService;
    }

    @GetMapping
    public List<LogEvent> getAllLogs() {
        return requestHistoryService.getAllRequests();
    }
}
