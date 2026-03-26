package com.mft.notification.push.dto.response;

import java.time.LocalDateTime;

public record PushDeviceRS(
        Long id,
        Long userId,
        String deviceToken,
        String platform,
        String deviceId,
        Boolean active,
        LocalDateTime lastSeenAt,
        LocalDateTime createdAt
) {
}
