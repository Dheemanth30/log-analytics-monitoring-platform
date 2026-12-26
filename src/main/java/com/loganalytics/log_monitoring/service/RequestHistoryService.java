package com.loganalytics.log_monitoring.service;

import com.loganalytics.log_monitoring.model.LogEvent;
import org.springframework.stereotype.Service;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

@Service
public class RequestHistoryService {

    private final Deque<LogEvent> requestHistory = new ArrayDeque<>();

    public synchronized void addRequest(LogEvent event) {
        requestHistory.addFirst(event);

        // Keep only the latest 500 requests
        if (requestHistory.size() > 500) {
            requestHistory.removeLast();
        }
    }

    public synchronized List<LogEvent> getAllRequests() {
        return new ArrayList<>(requestHistory);
    }
}