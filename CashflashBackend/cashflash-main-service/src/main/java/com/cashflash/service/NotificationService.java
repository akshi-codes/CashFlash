package com.cashflash.service;

import com.cashflash.enums.NotificationStatus;
import com.cashflash.model.Notification;
import com.cashflash.model.User;

import java.util.List;

// Defines notification read and delivery operations.
public interface NotificationService {

    List<Notification> getAllNotifications(Long userId);

    void markAllAsRead(Long userId );

    void notification(User user, String message, NotificationStatus status);
}
