package com.cashflash.dto.internal;

import com.cashflash.enums.NotificationStatus;

import java.time.Instant;

public record NotificationWebSocket (
        Long notificationId,
        String message,
        NotificationStatus status,
        Instant createdAt
) {}
