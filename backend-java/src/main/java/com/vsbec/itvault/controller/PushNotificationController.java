package com.vsbec.itvault.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/push")
public class PushNotificationController {

    private final String vapidPublicKey;

    public PushNotificationController(@Value("${VAPID_PUBLIC_KEY:}") String vapidPublicKey) {
        this.vapidPublicKey = vapidPublicKey;
    }

    @GetMapping("/public-key")
    public ResponseEntity<Map<String, Object>> publicKey() {
        return ResponseEntity.ok(Map.of("publicKey", vapidPublicKey));
    }

    @PostMapping("/subscribe")
    public ResponseEntity<Map<String, Object>> subscribe(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("subscribed", true));
    }

    @PostMapping("/renew")
    public ResponseEntity<Map<String, Object>> renew(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("renewed", true));
    }

    @PostMapping("/unsubscribe")
    public ResponseEntity<Map<String, Object>> unsubscribe(@RequestBody(required = false) Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("unsubscribed", true));
    }

    @PostMapping("/test")
    public ResponseEntity<Map<String, Object>> testPush() {
        return ResponseEntity.ok(Map.of("sent", false, "configured", !vapidPublicKey.isBlank()));
    }
}
