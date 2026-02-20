package com.kce.casemangamentservices.notification.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.kce.casemangamentservices.notification.model.Notification;
import com.kce.casemangamentservices.notification.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/send")
    public Notification send(@RequestBody Notification notification) {
        return notificationService.sendNotification(notification);
    }

    @GetMapping("/my")
    public List<Notification> myAll() {
        return notificationService.myAll();
    }

    @GetMapping("/my/unread")
    public List<Notification> myUnread() {
        return notificationService.myUnread();
    }

    @PutMapping("/read/{id}")
    public Notification markRead(@PathVariable String id) {
        return notificationService.markRead(id);
    }
}
