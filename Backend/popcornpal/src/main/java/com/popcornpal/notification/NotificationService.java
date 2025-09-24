package com.popcornpal.notification;

public interface NotificationService {
    void sendNotification(String recipient, String subject, String message);
}
