package com.mft.notification.push.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PushSendToUserRQ(

        @NotNull
        Long userId,

        @NotBlank
        @Size(max = 255)
        String title,

        @NotBlank
        String body,

        @Size(max = 512)
        String imageUrl
) {
}
