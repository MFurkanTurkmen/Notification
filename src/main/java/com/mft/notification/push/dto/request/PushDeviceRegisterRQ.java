package com.mft.notification.push.dto.request;

import com.mft.notification.push.entity.enums.DevicePlatform;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PushDeviceRegisterRQ(

        @NotNull
        Long userId,

        @NotBlank
        @Size(max = 512)
        String deviceToken,

        @NotNull
        DevicePlatform platform,

        @Size(max = 200)
        String deviceId
) {
}
