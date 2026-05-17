package com.pshu.app.notification.domain.repository;

import com.pshu.app.notification.domain.model.Notification;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NotificationRepository extends MongoRepository<Notification, String> {
}