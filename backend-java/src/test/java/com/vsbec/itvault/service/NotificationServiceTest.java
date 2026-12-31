package com.vsbec.itvault.service;

import com.vsbec.itvault.controller.EmailAndStreamController;
import com.vsbec.itvault.entity.Notification;
import com.vsbec.itvault.repository.NotificationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock private NotificationRepository notificationRepository;
    @Mock private EmailAndStreamController streamController;
    @InjectMocks private NotificationService service;

    @Test
    void createAndBroadcastSavesAndEmitsSseEvent() {
        UUID userId = UUID.randomUUID();
        Notification saved = new Notification();
        saved.setId(UUID.randomUUID());
        saved.setUserId(userId);
        saved.setTitle("Task Assigned");
        saved.setType("INFO");
        when(notificationRepository.save(any(Notification.class))).thenReturn(saved);

        Notification result = service.createAndBroadcast(userId, "Task Assigned", "Complete lab 1", "INFO");
        assertEquals("Task Assigned", result.getTitle());
        verify(streamController, times(1)).broadcastEvent(eq("notification"), any());
    }
}
