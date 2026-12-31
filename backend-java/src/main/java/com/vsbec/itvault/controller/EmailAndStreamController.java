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
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/api")
public class EmailAndStreamController {

    private final String brevoApiKey;
    private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();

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
        emitters.add(emitter);
        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> emitters.remove(emitter));
        emitter.onError(e -> emitters.remove(emitter));
        try {
            emitter.send(SseEmitter.event()
                    .name("connected")
                    .data(Map.of("status", "connected", "timestamp", Instant.now().toString())));
        } catch (IOException ex) {
            emitters.remove(emitter);
            emitter.completeWithError(ex);
        }
        return emitter;
    }

    public void broadcastEvent(String eventName, Object data) {
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event().name(eventName).data(data));
            } catch (IOException ex) {
                emitters.remove(emitter);
            }
        }
    }
}
