package com.kce.casemangamentservices.notification.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.kce.casemangamentservices.notification.model.Notification;

public interface NotificationRepository extends MongoRepository<Notification, String> {

    List<Notification> findByEmailOrderByCreatedAtDesc(String email);

    List<Notification> findByEmailAndReadFalseOrderByCreatedAtDesc(String email);
}
