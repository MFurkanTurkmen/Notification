package com.mft.notification.mail.dto;

import jakarta.validation.constraints.Email;

import java.util.Map;

public record MailHtmlRQ(
        Long userId,

        @Email
        String toEmail,

        String subject,

        String templateName,

        Map<String, String> variables
) {
}
