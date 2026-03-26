package com.mft.notification.push.service;

import com.mft.notification.common.entity.User;
import com.mft.notification.common.repository.UserRepository;
import com.mft.notification.push.dto.request.PushSendToUserRQ;
import com.mft.notification.push.dto.response.PushNotificationRS;
import com.mft.notification.push.entity.PushDevice;
import com.mft.notification.push.entity.PushNotification;
import com.mft.notification.push.entity.enums.PushStatus;
import com.mft.notification.push.mapper.PushNotificationMapper;
import com.mft.notification.push.repository.PushNotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PushNotificationService {

    private final PushNotificationRepository pushNotificationRepository;
    private final UserRepository userRepository;
    private final PushDeviceService pushDeviceService;
    private final FirebasePushSenderService firebasePushSenderService;
    private final PushNotificationMapper pushNotificationMapper;

    /**
     * Bir kullanıcının tüm aktif cihazlarına bildirim gönderir.
     */
    @Transactional
    public List<PushNotificationRS> sendToUser(PushSendToUserRQ request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new RuntimeException("User not found: " + request.userId()));

        List<PushDevice> activeDevices = pushDeviceService.getActiveDevicesByUserId(request.userId());

        if (activeDevices.isEmpty()) {
            throw new RuntimeException("User has no active devices. UserId: " + request.userId());
        }

        List<PushNotificationRS> results = new ArrayList<>();

        for (PushDevice device : activeDevices) {
            PushNotification notification = PushNotification.builder()
                    .user(user)
                    .title(request.title())
                    .body(request.body())
                    .imageUrl(request.imageUrl())
                    .deviceToken(device.getDeviceToken())
                    .build();

            notification = pushNotificationRepository.save(notification);

            try {
                firebasePushSenderService.sendToDevice(
                        device.getDeviceToken(),
                        request.title(),
                        request.body(),
                        request.imageUrl()
                );

                notification.setStatus(PushStatus.SENT);
                notification.setSentAt(LocalDateTime.now());
                notification.setErrorMessage(null);

            } catch (Exception ex) {
                notification.setStatus(PushStatus.FAILED);
                notification.setErrorMessage(ex.getMessage());
                log.error("Push notification send failed for device {}: {}", device.getDeviceToken(), ex.getMessage());
            }

            notification = pushNotificationRepository.save(notification);
            results.add(pushNotificationMapper.toRS(notification));
        }

        return results;
    }

    /**
     * Bildirim detayını getirir.
     */
    @Transactional(readOnly = true)
    public PushNotificationRS getById(Long id) {
        PushNotification notification = pushNotificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Push notification not found: " + id));
        return pushNotificationMapper.toRS(notification);
    }

    /**
     * Kullanıcıya ait tüm bildirimleri getirir.
     */
    @Transactional(readOnly = true)
    public List<PushNotificationRS> getByUserId(Long userId) {
        return pushNotificationRepository.findAllByUserId(userId)
                .stream()
                .map(pushNotificationMapper::toRS)
                .toList();
    }
}
