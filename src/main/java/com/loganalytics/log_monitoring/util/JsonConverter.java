package com.loganalytics.log_monitoring.util;

import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import com.loganalytics.log_monitoring.model.LogEvent;

@Component
public class JsonConverter {

    private final JsonMapper jsonMapper;

    public JsonConverter(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    public String convertToJson(LogEvent event) {
        return jsonMapper.writeValueAsString(event);
    }
}