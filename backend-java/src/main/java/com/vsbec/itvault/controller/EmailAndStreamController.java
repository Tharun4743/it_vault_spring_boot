package com.vsbec.itvault.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmailAndStreamController {

    private final String brevoApiKey;

    public EmailAndStreamController(@Value("${BREVO_API_KEY:}") String brevoApiKey) {
        this.brevoApiKey = brevoApiKey;
    }

    @GetMapping("/email-service/status")
    public ResponseEntity<Map<String, Object>> emailStatus() {
        boolean configured = brevoApiKey != null && !brevoApiKey.isBlank();
        return ResponseEntity.ok(Map.of(
                "configured", configured,
                "provider", "Brevo/SMTP"
        ));
    }

    @GetMapping(value = "/stream/events", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamEvents() {
        SseEmitter emitter = new SseEmitter(60_000L);
        try {
            emitter.send(SseEmitter.event()
                    .name("connected")
                    .data(Map.of("status", "connected", "timestamp", Instant.now().toString())));
        } catch (IOException ex) {
            emitter.completeWithError(ex);
        }
        return emitter;
    }
}
