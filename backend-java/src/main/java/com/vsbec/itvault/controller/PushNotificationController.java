package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.PushSubscription;
import com.vsbec.itvault.repository.PushSubscriptionRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/push")
public class PushNotificationController {

    private final String vapidPublicKey;
    private final PushSubscriptionRepository subscriptionRepository;

    public PushNotificationController(
            @Value("${VAPID_PUBLIC_KEY:}") String vapidPublicKey,
            PushSubscriptionRepository subscriptionRepository) {
        this.vapidPublicKey = vapidPublicKey;
        this.subscriptionRepository = subscriptionRepository;
    }

    @GetMapping("/public-key")
    public ResponseEntity<Map<String, Object>> publicKey() {
        return ResponseEntity.ok(Map.of("publicKey", vapidPublicKey));
    }

    @PostMapping("/subscribe")
    public ResponseEntity<Map<String, Object>> subscribe(@RequestBody Map<String, Object> body, Authentication auth) {
        String endpoint = String.valueOf(body.getOrDefault("endpoint", ""));
        if (endpoint.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "endpoint is required"));
        }
        PushSubscription sub = subscriptionRepository.findByEndpoint(endpoint)
                .orElseGet(PushSubscription::new);
        sub.setUserId((UUID) auth.getPrincipal());
        sub.setEndpoint(endpoint);
        Object keys = body.get("keys");
        if (keys instanceof Map<?, ?> keyMap) {
            sub.setP256dh(String.valueOf(keyMap.get("p256dh")));
            sub.setAuth(String.valueOf(keyMap.get("auth")));
        }
        subscriptionRepository.save(sub);
        return ResponseEntity.ok(Map.of("subscribed", true, "id", sub.getId()));
    }

    @PostMapping("/renew")
    public ResponseEntity<Map<String, Object>> renew(@RequestBody Map<String, Object> body, Authentication auth) {
        return subscribe(body, auth);
    }

    @PostMapping("/unsubscribe")
    @Transactional
    public ResponseEntity<Map<String, Object>> unsubscribe(@RequestBody(required = false) Map<String, Object> body) {
        if (body != null && body.get("endpoint") != null) {
            subscriptionRepository.deleteByEndpoint(String.valueOf(body.get("endpoint")));
        }
        return ResponseEntity.ok(Map.of("unsubscribed", true));
    }

    @PostMapping("/test")
    public ResponseEntity<Map<String, Object>> testPush() {
        return ResponseEntity.ok(Map.of(
                "sent", false,
                "configured", !vapidPublicKey.isBlank(),
                "subscriptions", subscriptionRepository.count()
        ));
    }
}
