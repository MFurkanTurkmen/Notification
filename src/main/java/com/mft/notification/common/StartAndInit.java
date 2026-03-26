package com.mft.notification.common;

import com.mft.notification.common.entity.User;
import com.mft.notification.common.repository.UserRepository;
import com.mft.notification.push.entity.PushDevice;
import com.mft.notification.push.entity.enums.DevicePlatform;
import com.mft.notification.push.repository.PushDeviceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class StartAndInit implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PushDeviceRepository pushDeviceRepository;

    @Override
    public void run(String... args) {

        if (userRepository.count() > 0) {
            log.info("Veriler zaten mevcut, seed işlemi atlanıyor.");
            return;
        }

        log.info("Test verileri oluşturuluyor...");

        // --- Kullanıcılar ---
        User furkan = userRepository.save(User.builder()
                .fullName("Furkan Türkmen")
                .email("furkan@test.com")
                .phoneNumber("+905551112233")
                .active(true)
                .build());

        User ayse = userRepository.save(User.builder()
                .fullName("Ayşe Yılmaz")
                .email("ayse@test.com")
                .phoneNumber("+905552223344")
                .active(true)
                .build());

        User mehmet = userRepository.save(User.builder()
                .fullName("Mehmet Kaya")
                .email("mehmet@test.com")
                .phoneNumber("+905553334455")
                .active(true)
                .build());

        // --- Cihazlar ---
        // Furkan - 2 cihaz (Android + iOS)
        pushDeviceRepository.save(PushDevice.builder()
                .user(furkan)
                .deviceToken("fkn_android_token_abc123xyz")
                .platform(DevicePlatform.ANDROID)
                .deviceId("furkan-samsung-s24")
                .active(true)
                .lastSeenAt(LocalDateTime.now())
                .build());

        pushDeviceRepository.save(PushDevice.builder()
                .user(furkan)
                .deviceToken("fkn_ios_token_def456uvw")
                .platform(DevicePlatform.IOS)
                .deviceId("furkan-iphone-15")
                .active(true)
                .lastSeenAt(LocalDateTime.now())
                .build());

        // Ayşe - 1 cihaz (Android)
        pushDeviceRepository.save(PushDevice.builder()
                .user(ayse)
                .deviceToken("ayse_android_token_ghi789rst")
                .platform(DevicePlatform.ANDROID)
                .deviceId("ayse-pixel-8")
                .active(true)
                .lastSeenAt(LocalDateTime.now())
                .build());

        // Mehmet - 1 cihaz (iOS)
        pushDeviceRepository.save(PushDevice.builder()
                .user(mehmet)
                .deviceToken("mehmet_ios_token_jkl012mno")
                .platform(DevicePlatform.IOS)
                .deviceId("mehmet-iphone-14")
                .active(true)
                .lastSeenAt(LocalDateTime.now())
                .build());

        log.info("Test verileri başarıyla oluşturuldu:");
        log.info("  → 3 kullanıcı (Furkan, Ayşe, Mehmet)");
        log.info("  → 4 cihaz (2 Android, 2 iOS)");
    }
}
