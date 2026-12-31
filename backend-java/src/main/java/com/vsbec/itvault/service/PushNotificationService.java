package com.vsbec.itvault.service;

import com.vsbec.itvault.entity.PushSubscription;
import com.vsbec.itvault.repository.PushSubscriptionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.UUID;

@Service
public class PushNotificationService {

    private static final Logger log = LoggerFactory.getLogger(PushNotificationService.class);

    private final PushSubscriptionRepository subscriptionRepository;
    private final String vapidPublicKey;

    public PushNotificationService(
            PushSubscriptionRepository subscriptionRepository,
            @Value("${VAPID_PUBLIC_KEY:}") String vapidPublicKey) {
        this.subscriptionRepository = subscriptionRepository;
        this.vapidPublicKey = vapidPublicKey;
    }

    public boolean isConfigured() {
        return vapidPublicKey != null && !vapidPublicKey.isBlank();
    }

    public String getPublicKey() {
        return vapidPublicKey;
    }

    public PushSubscription saveSubscription(UUID userId, String endpoint, String p256dh, String auth) {
        PushSubscription sub = subscriptionRepository.findByEndpoint(endpoint)
                .orElseGet(PushSubscription::new);
        sub.setUserId(userId);
        sub.setEndpoint(endpoint);
        sub.setP256dh(p256dh);
        sub.setAuth(auth);
        return subscriptionRepository.save(sub);
    }

    @Transactional
    public void removeSubscription(String endpoint) {
        if (endpoint != null && !endpoint.isBlank()) {
            subscriptionRepository.deleteByEndpoint(endpoint);
        }
    }

    public Map<String, Object> getStatus() {
        long count = subscriptionRepository.count();
        log.debug("Web Push status: configured={}, subscriptions={}", isConfigured(), count);
        return Map.of("configured", isConfigured(), "subscriptions", count);
    }
}
