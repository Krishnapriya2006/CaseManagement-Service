package com.kce.casemangamentservices.notification.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.kce.casemangamentservices.notification.model.Notification;
import com.kce.casemangamentservices.notification.repository.NotificationRepository;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository repo;

    public NotificationServiceImpl(NotificationRepository repo) {
        this.repo = repo;
    }

    private String loggedInEmail() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    // ✅ This method name must match VerificationServiceImpl usage
    @Override
    public Notification sendNotification(Notification notification) {
        notification.setRead(false);
        notification.setSentBy(loggedInEmail());
        notification.setCreatedAt(LocalDateTime.now());
        return repo.save(notification);
    }

    @Override
    public List<Notification> myAll() {
        return repo.findByEmailOrderByCreatedAtDesc(loggedInEmail());
    }

    @Override
    public List<Notification> myUnread() {
        return repo.findByEmailAndReadFalseOrderByCreatedAtDesc(loggedInEmail());
    }

    @Override
    public Notification markRead(String id) {
        Notification n = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        if (!n.getEmail().equalsIgnoreCase(loggedInEmail())) {
            throw new RuntimeException("You cannot modify this notification");
        }

        n.setRead(true);
        return repo.save(n);
    }
}
