package com.vsbec.itvault.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/telemetry")
public class TelemetryController {

    private static final Logger log = LoggerFactory.getLogger(TelemetryController.class);

    @PostMapping("/client-error")
    public ResponseEntity<Map<String, Object>> reportClientError(@RequestBody(required = false) Map<String, Object> body) {
        log.warn("Client error telemetry received: {}", body != null ? body.get("message") : "unknown");
        return ResponseEntity.ok(Map.of("recorded", true));
    }
}
