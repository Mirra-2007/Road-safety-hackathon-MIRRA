package com.roadresq.notification;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
@Component @RequiredArgsConstructor
public class NotificationPublisher {
    private final SimpMessagingTemplate messagingTemplate;
    public void publish(Notification n) {
        try { messagingTemplate.convertAndSend("/topic/notifications", n); } catch (Exception ignored) { /* websocket optional at runtime */ }
    }
}
