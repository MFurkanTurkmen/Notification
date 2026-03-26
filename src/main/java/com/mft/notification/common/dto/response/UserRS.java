package com.mft.notification.common.dto.response;

public record UserRS (
        Long id,
        String fullName,
        String email,
        String phoneNumber,
        Boolean active
) {
}