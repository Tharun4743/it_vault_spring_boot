package com.vsbec.itvault.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class TelemetryService {

    private static final Logger log = LoggerFactory.getLogger(TelemetryService.class);

    public void captureClientError(Map<String, Object> payload) {
        if (payload == null) return;
        log.warn("Client error telemetry: message={} url={}",
                payload.get("message"), payload.get("url"));
    }
}
