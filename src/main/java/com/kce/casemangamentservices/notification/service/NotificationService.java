package com.kce.casemangamentservices.notification.service;

import java.util.List;

import com.kce.casemangamentservices.notification.model.Notification;

public interface NotificationService {

    // ✅ MUST exist because VerificationServiceImpl calls this
    Notification sendNotification(Notification notification);

    // Logged-in user's notifications
    List<Notification> myAll();

    // Logged-in user's unread notifications
    List<Notification> myUnread();

    // Mark read (only owner)
    Notification markRead(String id);
}
