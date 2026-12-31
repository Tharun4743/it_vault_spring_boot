package com.vsbec.itvault.service;

import com.vsbec.itvault.controller.EmailAndStreamController;
import com.vsbec.itvault.entity.Notification;
import com.vsbec.itvault.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final EmailAndStreamController streamController;

    public NotificationService(NotificationRepository notificationRepository,
                               EmailAndStreamController streamController) {
        this.notificationRepository = notificationRepository;
        this.streamController = streamController;
    }

    public Notification createAndBroadcast(UUID userId, String title, String message, String type) {
        Notification n = new Notification();
        n.setUserId(userId);
        n.setTitle(title);
        n.setMessage(message);
        n.setType(type == null ? "INFO" : type);
        n.setIsRead(false);
        n.setCreatedAt(Instant.now());
        Notification saved = notificationRepository.save(n);
        streamController.broadcastEvent("notification", Map.of(
                "id", saved.getId(),
                "user_id", userId,
                "title", title,
                "type", saved.getType()
        ));
        return saved;
    }
}
