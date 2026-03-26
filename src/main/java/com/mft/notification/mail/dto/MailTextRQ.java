package com.mft.notification.mail.dto;

import jakarta.validation.constraints.Email;

public record MailTextRQ(

        Long userId,

        @Email
        String toEmail,

        String subject,

        String body

) {
}