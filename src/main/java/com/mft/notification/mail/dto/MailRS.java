package com.mft.notification.mail.dto;

import java.time.LocalDateTime;

public record MailRS(
        Long id,
        Long userId,
        String toEmail,
        String subject,
        String body,
        String status,
        String errorMessage,
        LocalDateTime sentAt,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}