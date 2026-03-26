package com.mft.notification.push.dto.response;

import java.time.LocalDateTime;

public record PushNotificationRS(
        Long id,
        Long userId,
        String title,
        String body,
        String imageUrl,
        String deviceToken,
        String status,
        String errorMessage,
        LocalDateTime sentAt,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
